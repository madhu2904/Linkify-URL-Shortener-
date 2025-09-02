package com.urlShortener.urlShortener.Util;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class LongToShort
        //implements CommandLineRunner
{

    private static int counter=10000;
    private static String base62="ABCDEFGHIJKLMNOPQRSTUVWXYZ1234567890abcdefghijklmnopqrstuvwxyz";

    public static String shorten(String longurl)
    {
        StringBuilder url=new StringBuilder();
        int temp=counter;
        while(temp!=0)
        {
            url.append(base62.charAt(temp%62));
            temp/=62;
        }
        url.append(longurl.charAt(0));
        while(url.length()!=7)
        {
            url.append('a');
        }
        counter++;
        return url.toString();

    }
}
