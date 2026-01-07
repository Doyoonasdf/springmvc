package hello.springmvc.basic.request;


import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpMethod;
import org.springframework.util.MultiValueMap;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Locale;

@Slf4j
@RestController
public class RequestHeaderController {

    @RequestMapping("/headers")
    public String headers(HttpServletRequest request,
                          HttpServletResponse response,
                          HttpMethod httpMethod,
                          Locale locale,
                          @RequestHeader MultiValueMap<String, String> headerMap,
                          @RequestHeader("host") String host,
                          @CookieValue(value="myCookie", required=false) String cookie) {


        log.info("request={}", request);
        // request=org.apache.catalina.connector.RequestFacade@17c6c8c6
        log.info("response={}", response);
        //response=org.springframework.web.context.request.async.StandardServletAsyncWebRequest$LifecycleHttpServletResponse@5a968db6
        log.info("httpMethod={}", httpMethod);
        // httpMethod=GET
        log.info("locale={}", locale);
        //locale=ko_KR
        log.info("headerMap={}", headerMap);
        //headerMap={Host=[localhost:8080], Connection=[keep-alive],
        // sec-ch-ua=["Google Chrome";v="143", "Chromium";v="143",
        // "Not A(Brand";v="24"], sec-ch-ua-mobile=[?0], sec-ch-ua-platform=["Windows"],
        // Upgrade-Insecure-Requests=[1],
        // User-Agent=[Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/143.0.0.0 Safari/537.36],
        // Accept=[text/html,application/xhtml+xml,
        // application/xml;q=0.9,image/avif,image/webp,image/apng,*/*;q=0.8,application/signed-exchange;v=b3;q=0.7],
        // Sec-Fetch-Site=[none], Sec-Fetch-Mode=[navigate], Sec-Fetch-User=[?1], Sec-Fetch-Dest=[document],
        // Accept-Encoding=[gzip, deflate, br, zstd], Accept-Language=[ko-KR,ko;q=0.9,en-US;q=0.8,en;q=0.7],
        // Cookie=[_ga=GA1.1.1420609027.1759928542; _ga_BF2LF8VBML=GS2.1.s1764255434$o5$g0$t1764255434$j60$l0$h0]}
        log.info("host={}", host);
        //host=localhost:8080
        log.info("cookie={}", cookie);
        //cookie=null
        return "ok";

    }
}
