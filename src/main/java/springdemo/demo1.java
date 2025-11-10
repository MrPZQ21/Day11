package springdemo;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class demo1 {
    public static void main(String[] args) {
        String conf = "applicationContext.xml";
        ApplicationContext factory = new ClassPathXmlApplicationContext(conf);
        MyBean myBean = (MyBean) factory.getBean("myBean");
        System.out.println(myBean);
        myBean.hello();
        MyBean myBean2 =factory.getBean("myBean", MyBean.class);
        System.out.println(myBean2);
        myBean2.hello();
    }
}
