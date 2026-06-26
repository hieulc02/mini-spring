package com.hieulc.minispring;

import com.hieulc.minispring.annotation.Autowired;
import com.hieulc.minispring.annotation.Component;
import com.hieulc.minispring.annotation.Repository;

import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class Container {

    private final Map<Class<?>, Object> beanContext = new HashMap<>();

    public Container(String packageBase) throws Exception{
        Set<Class<?>> scannedClasses = ComponentScanner.scan(packageBase);

        for(Class<?> clazz : scannedClasses){
            if (clazz.isAnnotationPresent(Component.class) || clazz.isAnnotationPresent(Repository.class)){
                Object instance = clazz.getDeclaredConstructor().newInstance();
                beanContext.put(clazz, instance);
                System.out.println("[CONTAINER] Created bean for " + clazz.getSimpleName());
            }
        }

        for (Object beanInstance : beanContext.values()){
            Class<?> beanClass = beanInstance.getClass();

            for(Field field : beanClass.getDeclaredFields()){
                if(field.isAnnotationPresent(Autowired.class)){
                    Class<?> dependencyType = field.getType();
                    Object dependencyInstance = beanContext.get(dependencyType);{

                        if(dependencyInstance != null){
                            field.setAccessible(true);
                            field.set(beanInstance, dependencyInstance);
                            System.out.println("[CONTAINER] Injected " + dependencyInstance.getClass() + " into " + beanClass.getSimpleName());
                        }
                    }
                }
            }
        }
    }

    public <T> T getBean(Class<T> clazz){
        return clazz.cast(beanContext.get(clazz));
    }
}
