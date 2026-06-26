package com.hieulc.minispring;

import com.hieulc.minispring.annotation.Autowired;

public class MainApplication {

    public static void main(String[] args) {

        String packageBase = MainApplication.class.getPackageName();
        try {
            Container container = new Container(packageBase);

            MyService myService = container.getBean(MyService.class);
            myService.printService();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }

}
