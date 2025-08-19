package com.ss.android.ugc.aweme.im.sdk.incentivechat.widget;

import X.C2321671FnW;
import com.bytedance.retrofit2.http.GET;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import retrofit2.http.Query;

/* loaded from: classes47.dex */
public interface RequestApi {
    public static final Companion LIZ = Companion.LIZ;

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<RequestApi> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(354));
    }

    @GET("/aweme/v1/im/mango/bonus/banner_info/")
    Observable<BannerInfoResponseBody> getBannerInfo(@Query("conv_short_id") long j, @Query("conv_type") Integer num, @Query("enter_from") String str, @Query("activity_name") String str2, @Query("source") int i);

    public static final class BannerInfoResponseBody extends BaseResponse {

        @SerializedName("detail_banner")
        public final C2321671FnW a;

        public final C2321671FnW LJJLIIIJLJLI() {
            return this.a;
        }

        public BannerInfoResponseBody() {
            this(null);
        }

        public BannerInfoResponseBody(C2321671FnW c2321671FnW) {
            this.a = c2321671FnW;
        }
    }
}
