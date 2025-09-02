package com.urlShortener.urlShortener.Service;


import com.urlShortener.urlShortener.Model.urlRepository;
import com.urlShortener.urlShortener.Model.urls;
import com.urlShortener.urlShortener.Util.LongToShort;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class urlService
{
    @Autowired
    urlRepository urlRepository;
    @Autowired
    urls urls;

    @Autowired
    RedisTemplate<String, String> redisTemplate;


    @Cacheable(value="urls",key="#shortUrl")
    public String getLongUrl(String shortUrl)
    {

        Optional<urls> longUrl=urlRepository.findById(shortUrl);
        if(longUrl.isPresent())
        {
            System.out.println(longUrl.get().getLongurl());
            return longUrl.get().getLongurl();
        }
        else return "No Matching Short URL Found";
    }

    // not used in my case
    // @CachePut(value="urls",key="#shorturl")
    public String addUrl(String longurl)
    {
         String shorturl= LongToShort.shorten(longurl);

        urls.setShortUrl(shorturl);
        urls.setLongurl(longurl);
        urlRepository.save(urls);

        // redisTemplate.setValueSerializer(new StringRedisSerializer());
        // the below method can be used instead of cacheput ,its like we are configuring data insertion instead of default behaviour, in our case we don't have any option but to use it FIND OUT BY URSELF!

        // I'm giving 5 seconds expiry time in cache ,we can set it to however we want
        redisTemplate.opsForValue().set("urls::"+shorturl, longurl);
        // change the below local host to desired domain after deploying ...
        return shorturl;
    }
}
