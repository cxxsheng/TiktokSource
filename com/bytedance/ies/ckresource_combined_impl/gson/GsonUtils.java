package com.bytedance.ies.ckresource_combined_impl.gson;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final class GsonUtils {
    public static final GsonUtils LIZIZ = new GsonUtils();
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((GsonUtils$INSTANCE$2) new Function0<Gson>() { // from class: com.bytedance.ies.ckresource_combined_impl.gson.GsonUtils$INSTANCE$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Gson invoke() {
            GsonBuilder gsonBuilder = new GsonBuilder();
            gsonBuilder.registerTypeAdapter(new TypeToken<Map<String, ? extends Object>>() { // from class: X.01Sn
            }.getType(), new MapTypeAdapter());
            return gsonBuilder.create();
        }
    });

    public final Gson getINSTANCE() {
        return (Gson) LIZ.getValue();
    }
}
