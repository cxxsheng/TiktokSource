package com.google.gson;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.experiment.GsonInnerOptAB;
import com.ss.android.ugc.aweme.lancet.miuiwidget.MiuiOptLancet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import me.ele.lancet.base.Origin;
import me.ele.lancet.base.This;

/* loaded from: classes21.dex */
public class GsonPackageLancet {
    public static boolean isOpenGsonAdapterOpt;

    static {
        int i = GsonInnerOptAB.LIZ;
        isOpenGsonAdapterOpt = ((Boolean) GsonInnerOptAB.LJII.getValue()).booleanValue();
    }

    public <T> TypeAdapter<T> getAdapter(TypeToken<T> typeToken) {
        boolean z;
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            return (TypeAdapter) Origin.call();
        }
        if (!isOpenGsonAdapterOpt) {
            return (TypeAdapter) Origin.call();
        }
        if (typeToken != null) {
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) This.getField("typeTokenCache");
            TypeAdapter<T> typeAdapter = (TypeAdapter) concurrentHashMap.get(typeToken);
            if (typeAdapter != null) {
                return typeAdapter;
            }
            ThreadLocal threadLocal = (ThreadLocal) This.getField("calls");
            Map map = (Map) threadLocal.get();
            if (map == null) {
                map = new HashMap();
                threadLocal.set(map);
                z = true;
            } else {
                z = false;
            }
            TypeAdapter<T> typeAdapter2 = (TypeAdapter) map.get(typeToken);
            if (typeAdapter2 != null) {
                return typeAdapter2;
            }
            try {
                Gson.FutureTypeAdapter futureTypeAdapter = new Gson.FutureTypeAdapter();
                map.put(typeToken, futureTypeAdapter);
                Iterator it = ((List) This.getField("factories")).iterator();
                while (it.hasNext()) {
                    TypeAdapter<T> typeAdapterCreate = ((TypeAdapterFactory) it.next()).create((Gson) This.get(), typeToken);
                    if (typeAdapterCreate != null) {
                        TypeAdapter<T> typeAdapter3 = (TypeAdapter) concurrentHashMap.putIfAbsent(typeToken, typeAdapterCreate);
                        if (typeAdapter3 != null) {
                            typeAdapterCreate = typeAdapter3;
                        }
                        futureTypeAdapter.setDelegate(typeAdapterCreate);
                        return typeAdapterCreate;
                    }
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("GSON (2.8.5) cannot handle ");
                sb.append(typeToken);
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            } finally {
                map.remove(typeToken);
                if (z) {
                    threadLocal.remove();
                }
            }
        }
        throw new NullPointerException("type must not be null");
    }
}
