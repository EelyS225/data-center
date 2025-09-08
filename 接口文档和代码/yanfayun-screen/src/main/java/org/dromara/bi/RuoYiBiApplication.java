package org.dromara.bi;



import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


/**
 * @author Lida
 */
@SpringBootApplication
public class RuoYiBiApplication {
    private static Logger logger = LoggerFactory.getLogger(RuoYiBiApplication.class);
    public static void main(String[] args) {
        SpringApplication.run(RuoYiBiApplication.class, args);
        if (logger.isDebugEnabled()) {
            logger.error("(♥◠‿◠)ﾉﾞ  启动成功   ლ(´ڡ`ლ)ﾞ  \n");
        }
    }

}