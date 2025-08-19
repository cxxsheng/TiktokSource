package com.ss.android.ugc.aweme.im.streak.fake.net;

import X.C1014200cOF;
import com.bytedance.retrofit2.http.POST;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;
import retrofit2.http.Body;

/* loaded from: classes38.dex */
public interface StreakFakeNetApi {
    public static final Companion LIZ = Companion.LIZ;

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<StreakFakeNetApi> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(192));
    }

    @POST("/aweme/v1/im_communication/flame_fake_result/report/")
    Observable<BaseResponse> fakeFlameReport(@Body FakeFlameReportBody fakeFlameReportBody);

    @POST("/aweme/v1/im_communication/fake_flame_info/")
    Observable<FakeFlameInfoResponse> getFakeFlameInfo(@Body C1014200cOF c1014200cOF);
}
