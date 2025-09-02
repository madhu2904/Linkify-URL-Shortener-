package com.urlShortener.urlShortener.Model;

import org.springframework.data.jpa.repository.JpaRepository;

public interface urlRepository extends JpaRepository<urls,String>
{

}
