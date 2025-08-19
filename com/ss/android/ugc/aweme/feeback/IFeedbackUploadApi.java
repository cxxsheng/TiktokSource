package com.ss.android.ugc.aweme.feeback;

import X.C1260100imr;
import com.bytedance.retrofit2.http.Headers;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import retrofit2.http.Body;

/* loaded from: classes21.dex */
public interface IFeedbackUploadApi {
    public static final Companion LIZ = Companion.LIZ;

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<IFeedbackUploadApi> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(805));
    }

    @Headers({"Content-Type:application/json; charset=utf-8"})
    @POST("/alog/status/update")
    Observable<UploadResultResponse> reportUploadResult(@Body C1260100imr c1260100imr);
}
