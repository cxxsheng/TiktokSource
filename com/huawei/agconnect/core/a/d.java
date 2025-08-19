package com.huawei.agconnect.core.a;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.huawei.agconnect.AGConnectInstance;
import com.huawei.agconnect.core.Service;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes46.dex */
public final class d {
    public static Map<Class<?>, Service> a = new HashMap();
    public static Map<Class<?>, Object> b = new HashMap();
    public Map<Class<?>, Service> c = new HashMap();
    public Map<Class<?>, Object> d = new HashMap();

    public d(List<Service> list, Context context) {
        a(list, context);
    }

    private Object a(AGConnectInstance aGConnectInstance, Service service) {
        if (service.getInstance() != null) {
            return service.getInstance();
        }
        Class<?> type = service.getType();
        if (type == null) {
            return null;
        }
        try {
            Constructor constructorA = a(type, Context.class, AGConnectInstance.class);
            if (constructorA != null) {
                return constructorA.newInstance(aGConnectInstance.getContext(), aGConnectInstance);
            }
            Constructor constructorA2 = a(type, Context.class);
            return constructorA2 != null ? constructorA2.newInstance(aGConnectInstance.getContext()) : type.newInstance();
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            return null;
        }
    }

    public static Constructor a(Class cls, Class... clsArr) throws SecurityException {
        boolean z = false;
        for (Constructor<?> constructor : cls.getDeclaredConstructors()) {
            Class<?>[] parameterTypes = constructor.getParameterTypes();
            if (parameterTypes.length == clsArr.length) {
                for (int i = 0; i < clsArr.length; i++) {
                    z = parameterTypes[i] == clsArr[i];
                }
                if (z) {
                    return constructor;
                }
            }
        }
        return null;
    }

    private void a(String str, Exception exc) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cause message:");
        sb.append(exc.getCause() != null ? exc.getCause().getMessage() : "");
        StringBuilderCache.release(sb);
    }

    public <T> T a(AGConnectInstance aGConnectInstance, Class<?> cls) {
        T t2;
        Service service = this.c.get(cls);
        if (service == null) {
            if (a.get(cls) != null) {
                return (T) b.get(cls);
            }
            return null;
        }
        if (service.isSingleton() && (t2 = (T) this.d.get(cls)) != null) {
            return t2;
        }
        T t3 = (T) a(aGConnectInstance, service);
        if (t3 != null && service.isSingleton()) {
            this.d.put(cls, t3);
        }
        return t3;
    }

    public void a(List<Service> list, Context context) {
        Map<Class<?>, Service> map;
        String str;
        if (list == null) {
            return;
        }
        for (Service service : list) {
            if (service.isSharedInstance()) {
                if (!a.containsKey(service.getInterface())) {
                    map = a;
                }
                if (!service.isAutoCreated() && service.getType() != null && !b.containsKey(service.getInterface())) {
                    try {
                        Constructor constructorA = a(service.getType(), Context.class);
                        b.put(service.getInterface(), constructorA != null ? constructorA.newInstance(context) : service.getType().newInstance());
                    } catch (IllegalAccessException e) {
                        e = e;
                        str = "AccessException";
                        a(str, e);
                    } catch (InstantiationException e2) {
                        e = e2;
                        str = "InstantiationException";
                        a(str, e);
                    } catch (InvocationTargetException e3) {
                        e = e3;
                        str = "TargetException";
                        a(str, e);
                    }
                }
            } else {
                map = this.c;
            }
            map.put(service.getInterface(), service);
            if (!service.isAutoCreated()) {
            }
        }
    }
}
