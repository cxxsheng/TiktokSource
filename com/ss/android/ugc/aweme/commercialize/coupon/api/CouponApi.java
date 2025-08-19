package com.ss.android.ugc.aweme.commercialize.coupon.api;

import X.C0BI8;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.commercialize.coupon.model.CouponInfoResponse;
import com.ss.android.ugc.aweme.commercialize.coupon.model.CouponListResponse;
import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes2.dex */
public final class CouponApi {
    public static final MutableLiveData<Boolean> LIZ = new MutableLiveData<>();
    public static final RealApi LIZIZ = (RealApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(Api.LIZIZ).build().create(RealApi.class);

    public interface RealApi {
        @GET("/aweme/v2/coupon/detail/")
        ListenableFuture<CouponInfoResponse> getCouponDetail(@Query("coupon_id") int i, @Query("code_id") String str);

        @GET("/webcast/wallet_api/get_coupon_list/ ")
        Observable<C0BI8<CouponListResponse>> getCouponList(@Query("page") int i, @Query("size") int i2, @Query("status") int i3, @Query("order") int i4);
    }

    public static CouponInfoResponse LIZ(int i, String str) {
        return LIZIZ.getCouponDetail(i, str).get();
    }

    public static Observable LIZIZ(int i, int i2) {
        return ((RealApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder("https://webcast.amemv.com").build().create(RealApi.class)).getCouponList(i, 10, i2, 2);
    }
}
