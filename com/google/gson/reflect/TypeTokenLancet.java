package com.google.gson.reflect;

import com.ss.android.ugc.aweme.experiment.GsonInnerOptAB;
import com.ss.android.ugc.aweme.lancet.miuiwidget.MiuiOptLancet;
import java.lang.reflect.Type;
import java.util.concurrent.ConcurrentHashMap;
import me.ele.lancet.base.Origin;

/* loaded from: classes21.dex */
public class TypeTokenLancet {
    public static final ConcurrentHashMap<Object, TypeToken> sTypeTokenCache = new ConcurrentHashMap<>(2048);

    public static <T> TypeToken<T> get(Class<T> cls) {
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            return (TypeToken) Origin.call();
        }
        if (!GsonInnerOptAB.LIZIZ()) {
            return (TypeToken) Origin.call();
        }
        ConcurrentHashMap<Object, TypeToken> concurrentHashMap = sTypeTokenCache;
        TypeToken<T> typeToken = concurrentHashMap.get(cls);
        if (typeToken == null) {
            TypeToken<T> typeToken2 = new TypeToken<>(cls);
            concurrentHashMap.put(cls, typeToken2);
            return typeToken2;
        }
        return typeToken;
    }

    public static TypeToken<?> get(Type type) {
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            return (TypeToken) Origin.call();
        }
        if (!GsonInnerOptAB.LIZIZ()) {
            return (TypeToken) Origin.call();
        }
        ConcurrentHashMap<Object, TypeToken> concurrentHashMap = sTypeTokenCache;
        TypeToken<?> typeToken = concurrentHashMap.get(type);
        if (typeToken == null) {
            TypeToken<?> typeToken2 = new TypeToken<>(type);
            concurrentHashMap.put(type, typeToken2);
            return typeToken2;
        }
        return typeToken;
    }
}
