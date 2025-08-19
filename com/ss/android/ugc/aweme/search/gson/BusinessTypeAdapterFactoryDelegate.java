package com.ss.android.ugc.aweme.search.gson;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.reflect.TypeToken;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class BusinessTypeAdapterFactoryDelegate implements TypeAdapterFactory {
    public static final BusinessTypeAdapterFactoryDelegate INSTANCE = new BusinessTypeAdapterFactoryDelegate();
    public static final ConcurrentHashMap<String, TypeAdapterFactory> factoryList = new ConcurrentHashMap<>();

    public final void addFactory(String key, Function0<? extends TypeAdapterFactory> typeAdapterFactory) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(typeAdapterFactory, "typeAdapterFactory");
        ConcurrentHashMap<String, TypeAdapterFactory> concurrentHashMap = factoryList;
        if (concurrentHashMap.contains(key)) {
            return;
        }
        concurrentHashMap.put(key, typeAdapterFactory.invoke());
    }

    @Override // com.google.gson.TypeAdapterFactory
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> typeToken) {
        Collection<TypeAdapterFactory> collectionValues = factoryList.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            TypeAdapter<T> typeAdapterCreate = ((TypeAdapterFactory) it.next()).create(gson, typeToken);
            if (typeAdapterCreate != null) {
                return typeAdapterCreate;
            }
        }
        return null;
    }
}
