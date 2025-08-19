package com.ss.android.ugc.aweme.homepage.tab.util;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import java.lang.reflect.Type;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class GsonUtil {
    public static final GsonUtil LIZ = new GsonUtil();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(454));

    public static String LIZIZ(Object data) {
        Intrinsics.checkNotNullParameter(data, "data");
        String json = GsonProtectorUtils.toJson((Gson) LIZIZ.getValue(), data);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    public static Object LIZ(String str, Type type) {
        return GsonProtectorUtils.fromJson((Gson) LIZIZ.getValue(), str, type);
    }
}
