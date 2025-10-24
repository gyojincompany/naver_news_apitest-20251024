package com.gyojincompany.news.controller;

import com.gyojincompany.news.NewsService;
import com.gyojincompany.news.entity.News;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/news")
public class NewsController {

    @Autowired
    private NewsService newsService;

    //네이버에서 api 호출하여 뉴스 가져오기->db저장
    @PostMapping("/fetch")
    public String fetchNews(@RequestParam("query") String query) {
        System.out.println(query);
        newsService.apiNaverNews(query);

        return "네이버에서 뉴스 가져오기 완료!";
    }

    //db에 저장된 모든 뉴스 조회
    @GetMapping
    public List<News> getAllNews() {
        return newsService.getAllNews();
    }
}
