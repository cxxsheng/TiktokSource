package com.ss.android.ugc.aweme.ml.feature.portrait.nearline;

import com.bytedance.retrofit2.http.Header;
import com.google.gson.JsonObject;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;
import retrofit2.http.Body;
import retrofit2.http.POST;

/* loaded from: classes54.dex */
public interface SolariaNearLineApi {
    public static final Companion LIZ = Companion.LIZ;

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<SolariaNearLineApi> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(306));
    }

    @POST("/aweme/v1/efficiency_nearline_info/")
    Object requestNearLine(@Header("x-tt-request-tag") String str, @Body SolariaNearLineRequestBody solariaNearLineRequestBody, Continuation<? super JsonObject> continuation);
}
