package com.gyojincompany.news;

import com.gyojincompany.news.entity.News;
import com.gyojincompany.news.repository.NewsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Service
public class NewsService {

    @Autowired
    private NewsRepository newsRepository;

    private final RestTemplate restTemplate = new RestTemplate();

    @Value("${naver.client-id}")
    private String clientId; //네이버 인증키 clientId

    @Value("${naver.client-secret}")
    private String clientSectret; //네이버 인증키 client-secret

    public void apiNaverNews(String query) {
        //String query = "검색어";

        //네이버에 요청할 url 생성기
        String url = UriComponentsBuilder.fromHttpUrl("https://openapi.naver.com/v1/search/news.json")
                .queryParam("query", query)
                .queryParam("display", 10) //최대 10개까지만 받기
                .queryParam("sort", "date") //최신 뉴스 순서로 정렬
                .toUriString()
        ;

        System.out.println(url);

        HttpHeaders headers = new HttpHeaders(); //헤더 만들기
        headers.set("X-Naver-Client-Id", clientId); //클라이언트 id 헤더에 넣기
        headers.set("X-Naver-Client-Secret", clientSectret); //클라이언트 secret 헤더에 넣기

        //헤더를 HttpEntity로 변환
        HttpEntity<String> entity = new HttpEntity<>(headers);

        //네이버 api 호출하여 응답 받아내기
        ResponseEntity<Map> response = restTemplate.exchange(url, HttpMethod.GET, entity, Map.class);

        //네이버에서 가져온 뉴스들(10개가 들어있는 뉴스 리스트)
        List<Map<String, String>> items = (List<Map<String, String>>) response.getBody().get("items");

        for (Map<String, String> item : items) {
            String title = item.get("title"); //뉴스의 제목
            //String link = item.get("link"); //뉴스 네이버 링크
            LocalDateTime pdate = LocalDateTime.now(); //db 생성 시간
            String source = "NAVER_API_NEWS";

            News news = new News();
            news.setTitle(title);
            news.setLink("뉴스 원문 링크");
            news.setSource(source);
            news.setPdate(pdate);

            newsRepository.save(news);
        }

    }

    public List<News> getAllNews() {
        return newsRepository.findAll();
    }
}
