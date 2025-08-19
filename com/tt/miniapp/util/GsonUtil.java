package com.tt.miniapp.util;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import java.lang.reflect.Type;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;

/* loaded from: classes3.dex */
public final class GsonUtil {
    public static final GsonUtil INSTANCE = new GsonUtil();
    public static final Lazy gson$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(298));

    public final Gson getGson() {
        return (Gson) gson$delegate.getValue();
    }

    public final String toJson(Object obj) {
        return GsonProtectorUtils.toJson(getGson(), obj);
    }

    public final <T> T fromJson(String str, Type type) {
        return (T) GsonProtectorUtils.fromJson(getGson(), str, type);
    }

    public final <T> T fromJson(String str, Class<T> cls) {
        return (T) GsonProtectorUtils.fromJson(getGson(), str, (Class) cls);
    }
}
