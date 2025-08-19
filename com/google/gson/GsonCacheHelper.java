package com.google.gson;

import android.util.LruCache;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes20.dex */
public class GsonCacheHelper {
    public static final TypeToken<?> NULL_KEY_SURROGATE = TypeToken.get(Object.class);

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> TypeAdapter<T> getAdapter(TypeToken<T> typeToken, Gson gson, Object obj, List<TypeAdapterFactory> list, LruCache<TypeToken<?>, TypeAdapter<?>> lruCache) {
        Object obj2;
        boolean z;
        if (typeToken == null) {
            obj2 = NULL_KEY_SURROGATE;
        } else {
            obj2 = typeToken;
        }
        TypeAdapter<T> typeAdapter = (TypeAdapter) lruCache.get(obj2);
        if (typeAdapter != null) {
            return typeAdapter;
        }
        ThreadLocal threadLocal = (ThreadLocal) obj;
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
            Iterator<TypeAdapterFactory> it = list.iterator();
            while (it.hasNext()) {
                TypeAdapter<T> typeAdapterCreate = it.next().create(gson, typeToken);
                if (typeAdapterCreate != null) {
                    futureTypeAdapter.setDelegate(typeAdapterCreate);
                    lruCache.put(typeToken, typeAdapterCreate);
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
}
