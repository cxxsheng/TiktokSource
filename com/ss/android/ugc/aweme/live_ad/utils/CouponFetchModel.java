package com.ss.android.ugc.aweme.live_ad.utils;

import X.C18EV;
import X.C18EY;
import X.C18FX;
import Y.AConsumerS131S0100000_44;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS928S0100000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class CouponFetchModel {
    public static final Api LIZ;

    public interface Api {
        @FormUrlEncoded
        @POST("/reward/api/reward/coupon")
        Observable<C18EV> queryCouponResult(@Field("token") String str, @Field("req_id") String str2, @Field("biz_tag") String str3, @Field("anchor_id") String str4);

        @FormUrlEncoded
        @POST("/reward/api/reward/coupon")
        Observable<C18EV> queryCouponResult(@Field("token") String str, @Field("reqid") String str2, @Field("cid") String str3, @Field("room_id") String str4, @Field("biz_tag") String str5);
    }

    static {
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create("https://aweme.snssdk.com").create(Api.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        LIZ = (Api) objCreate;
    }

    public static void LIZIZ(String str, String str2, String bizTag, String str3, C18FX callback) {
        Intrinsics.checkNotNullParameter(bizTag, "bizTag");
        Intrinsics.checkNotNullParameter(callback, "callback");
        LIZ.queryCouponResult(str, str2, bizTag, str3).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS131S0100000_44((Function1) new ALambdaS928S0100000_44(callback, 159), 62), new AConsumerS131S0100000_44((Function1) new ALambdaS928S0100000_44(callback, BalanceExecutionNormalLow.ID), 62));
    }

    public static void LIZ(String str, String str2, String str3, String str4, String bizTag, C18EY callback) {
        Intrinsics.checkNotNullParameter(bizTag, "bizTag");
        Intrinsics.checkNotNullParameter(callback, "callback");
        LIZ.queryCouponResult(str, str2, str3, str4, bizTag).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS131S0100000_44((Function1) new ALambdaS928S0100000_44(callback, 157), 62), new AConsumerS131S0100000_44((Function1) new ALambdaS928S0100000_44(callback, 158), 62));
    }
}
