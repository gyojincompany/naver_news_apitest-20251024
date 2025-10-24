package com.gyojincompany.news.repository;

import com.gyojincompany.news.entity.News;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NewsRepository extends JpaRepository<News, Long > {
}
