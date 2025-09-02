package com.urlShortener.urlShortener.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import org.springframework.stereotype.Component;
@Component
@Entity
public class urls
{
    @Id
    private String shorturl;


    private String longurl;

    public String getLongurl() {
        return this.longurl;
    }
    public void setLongurl(String longurl) {
        this.longurl = longurl;
    }
    public void setShortUrl(String shorturl)
    {
        this.shorturl=shorturl;
    }
}
