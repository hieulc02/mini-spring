package com.hieulc.minispring;

import java.io.File;
import java.lang.reflect.Field;
import java.net.URL;
import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

public class ComponentScanner {
    public static Set<Class<?>> scan(String basePackage) throws Exception{
        Set<Class<?>> classes = new HashSet<>();

        String path = basePackage.replace('.', '/');

        ClassLoader classLoader = Thread.currentThread().getContextClassLoader();
        URL resource = classLoader.getResource(path);

        if(resource == null){
            throw new IllegalArgumentException("Invalid package" + basePackage);
        }

        File directory = new File(resource.getFile());

        findClasses(directory, basePackage, classes);

        return classes;
    }

    private static void findClasses(File directory, String packageName, Set<Class<?>> classes) throws Exception{
        File[] files = directory.listFiles();

        if(files == null) return;

        for(File file : files){
            if (file.isDirectory()){
                findClasses(file, packageName + '.' + file.getName(), classes);
            } else if (file.getName().endsWith(".class")){
                String className = packageName + "." + file.getName().substring(0, file.getName().length() - 6);
                classes.add(Class.forName(className));
            }
        }

    }
}
