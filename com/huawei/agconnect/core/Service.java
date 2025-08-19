package com.huawei.agconnect.core;

import com.huawei.agconnect.annotation.AutoCreated;
import com.huawei.agconnect.annotation.SharedInstance;
import com.huawei.agconnect.annotation.Singleton;
import java.lang.reflect.Modifier;

/* loaded from: classes46.dex */
public class Service {
    public final Class<?> a;
    public final Class<?> b;
    public final Object c;
    public boolean d;
    public boolean e;
    public boolean f;

    public static class Builder {
        public Class<?> a;
        public Class<?> b;
        public Object c;
        public boolean d;
        public boolean e;
        public boolean f;

        public Service build() {
            Class<?> cls = this.a;
            if (cls == null) {
                throw new IllegalArgumentException("the interface parameter cannot be NULL");
            }
            Class<?> cls2 = this.b;
            if (cls2 == null) {
                Object obj = this.c;
                if (obj == null) {
                    throw new IllegalArgumentException("the clazz or object parameter must set one");
                }
                Service service = new Service(cls, obj);
                service.d = this.d;
                return service;
            }
            if (cls2.isInterface() || !Modifier.isPublic(this.b.getModifiers())) {
                throw new IllegalArgumentException("the clazz parameter cant be interface type or not public");
            }
            Service service2 = new Service((Class) this.a, (Class) this.b);
            service2.d = this.d;
            service2.e = this.e;
            service2.f = this.f;
            return service2;
        }

        public Builder isAutoCreated(boolean z) {
            this.f = z;
            return this;
        }

        public Builder isSharedInstance(boolean z) {
            this.e = z;
            return this;
        }

        public Builder isSingleton(boolean z) {
            this.d = z;
            return this;
        }

        public Builder setClass(Class<?> cls) {
            this.b = cls;
            return this;
        }

        public Builder setInterface(Class<?> cls) {
            this.a = cls;
            return this;
        }

        public Builder setObject(Object obj) {
            this.c = obj;
            return this;
        }
    }

    public Service(Class<?> cls, Class<?> cls2) {
        this.a = cls;
        this.b = cls2;
    }

    public Service(Class<?> cls, Object obj) {
        this.a = cls;
        this.c = obj;
    }

    public static Builder builder(Class<?> cls) {
        Builder builder = new Builder();
        builder.setInterface(cls);
        builder.setClass(cls);
        builder.isSingleton(cls.isAnnotationPresent(Singleton.class));
        builder.isSharedInstance(cls.isAnnotationPresent(SharedInstance.class));
        builder.isAutoCreated(cls.isAnnotationPresent(AutoCreated.class));
        return builder;
    }

    public static Builder builder(Class<?> cls, Class<?> cls2) {
        Builder builder = new Builder();
        builder.setInterface(cls);
        builder.setClass(cls2);
        builder.isSingleton(cls2.isAnnotationPresent(Singleton.class));
        builder.isSharedInstance(cls2.isAnnotationPresent(SharedInstance.class));
        builder.isAutoCreated(cls2.isAnnotationPresent(AutoCreated.class));
        return builder;
    }

    public static Builder builder(Class<?> cls, Object obj) {
        Builder builder = new Builder();
        builder.setInterface(cls);
        builder.setObject(obj);
        builder.isSingleton(true);
        builder.isSharedInstance(cls.isAnnotationPresent(SharedInstance.class));
        builder.isAutoCreated(cls.isAnnotationPresent(AutoCreated.class));
        return builder;
    }

    public Object getInstance() {
        return this.c;
    }

    public Class<?> getInterface() {
        return this.a;
    }

    public Class<?> getType() {
        return this.b;
    }

    public boolean isAutoCreated() {
        return this.f;
    }

    public boolean isSharedInstance() {
        return this.e;
    }

    public boolean isSingleton() {
        return this.d;
    }
}
