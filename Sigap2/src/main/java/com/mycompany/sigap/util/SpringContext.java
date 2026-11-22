package com.mycompany.sigap.util;

import com.mycompany.sigap.service.SigapService;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/** Memuat container Spring satu kali, lalu menyediakan bean service ke View. */
public class SpringContext {
    private static final ClassPathXmlApplicationContext CONTEXT =
            new ClassPathXmlApplicationContext("applicationContext.xml");

    public static SigapService getService() {
        return CONTEXT.getBean("sigapService", SigapService.class);
    }
}
