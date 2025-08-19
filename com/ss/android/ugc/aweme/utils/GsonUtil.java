package com.ss.android.ugc.aweme.utils;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes.dex */
public final class GsonUtil {
    public static Gson sInstance;

    public static Gson getGson() {
        if (sInstance == null) {
            sInstance = new Gson();
        }
        return sInstance;
    }

    public static String toJson(Object obj) {
        return GsonProtectorUtils.toJson(getGson(), obj);
    }

    public static JsonElement toJsonElement(Object obj) {
        return GsonProtectorUtils.toJsonTree(getGson(), obj);
    }

    public static <T> T fromJson(String str, Type type) {
        return (T) GsonProtectorUtils.fromJson(getGson(), str, type);
    }

    public static <T> T fromJson(String str, Class<T> cls) {
        return (T) GsonProtectorUtils.fromJson(getGson(), str, (Class) cls);
    }

    public static <T> List<T> toList(String str, Class<T[]> cls) {
        Object[] objArr = (Object[]) GsonProtectorUtils.fromJson(getGson(), str, (Class) cls);
        if (objArr == null) {
            return new ArrayList();
        }
        return new ArrayList(Arrays.asList(objArr));
    }
}
