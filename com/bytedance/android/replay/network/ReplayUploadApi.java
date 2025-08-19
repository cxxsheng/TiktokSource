package com.bytedance.android.replay.network;

import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import okhttp3.MultipartBody;
import retrofit2.http.Body;
import retrofit2.http.POST;

/* loaded from: classes14.dex */
public interface ReplayUploadApi {
    public static final Companion LIZ = Companion.LIZIZ;

    public static final class Companion {
        public static final /* synthetic */ Companion LIZIZ = new Companion();
        public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS325S0000000_27.get$arr$(4));
    }

    @POST("/replay/upload_new/")
    Observable<BaseResponse> uploadReplay(@Body MultipartBody multipartBody);
}
