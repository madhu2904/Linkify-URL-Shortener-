package com.urlShortener.urlShortener.Controller;

import com.urlShortener.urlShortener.Service.urlService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/")
public class urlController
{
    @Autowired
    urlService urlService;

    @PostMapping("/shorten")
    public String putUrl(@RequestParam String url)
    {
        //change the below local host to desired domain after deploying ...
        return urlService.addUrl(url);
    }
    @GetMapping("/{url}")
    public String getUrl(@PathVariable String url)
    {
        return urlService.getLongUrl(url);
    }

}
