package com.ss.android.ecom.pigeon.imcloudproxy.impl.multi.imsdk_extend.gson;

import com.bytedance.im.core.internal.utils.EnumTypeAdapterFactory;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class GsonUtils {
    public static final GsonUtils INSTANCE = new GsonUtils();
    public static final int LIZ = 16;
    public static final Lazy<Gson>[] LIZIZ;

    public final Gson getGsonInstance() {
        return LIZIZ[(ThreadMethodProxy.currentThread().hashCode() & UserPublishActiveness.INVALID_VALUE) % LIZ].getValue();
    }

    static {
        Lazy<Gson>[] lazyArr = new Lazy[16];
        int i = 0;
        do {
            lazyArr[i] = LazyKt__LazyJVMKt.lazy((GsonUtils$gson3$1$1) new Function0<Gson>() { // from class: com.ss.android.ecom.pigeon.imcloudproxy.impl.multi.imsdk_extend.gson.GsonUtils$gson3$1$1
                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Gson invoke() {
                    GsonUtils.INSTANCE.getClass();
                    GsonBuilder gsonBuilder = new GsonBuilder();
                    gsonBuilder.registerTypeAdapterFactory(new EnumTypeAdapterFactory());
                    Class cls = Boolean.TYPE;
                    gsonBuilder.registerTypeAdapter(cls, new BooleanDefaultFalseAdapter());
                    gsonBuilder.registerTypeAdapter(cls, new BooleanDefaultFalseAdapter());
                    gsonBuilder.registerTypeAdapter(Integer.TYPE, new IntegerDefaultZeroAdater());
                    gsonBuilder.registerTypeAdapter(JSONObject.class, new JSONObjectAdapter());
                    Gson gsonCreate = gsonBuilder.create();
                    Intrinsics.checkNotNullExpressionValue(gsonCreate, "create(...)");
                    return gsonCreate;
                }
            });
            i++;
        } while (i < 16);
        LIZIZ = lazyArr;
    }
}
