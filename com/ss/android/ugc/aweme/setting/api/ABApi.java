package com.ss.android.ugc.aweme.setting.api;

import bolts.Task;
import com.bytedance.retrofit2.http.GET;
import com.google.gson.JsonObject;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

/* loaded from: classes21.dex */
public interface ABApi {
    public static final Companion LIZ = Companion.LIZ;

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<ABApi> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1370));
    }

    @GET("/aweme/v1/abtest/param/")
    Task<JsonObject> querySettings();
}
