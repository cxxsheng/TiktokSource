package com.ss.android.ugc.aweme.im.sdk.chat.fanscoupon.api;

import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* loaded from: classes31.dex */
public interface FansGroupCouponApi {
    public static final Companion LIZ = Companion.LIZ;

    @FormUrlEncoded
    @POST("/aweme/v1/im/group/coupon/apply/")
    Observable<CouponStatusResponse> applyCoupon(@Field("group_id") long j, @Field("coupon_message") String str, @Field("coupon_apply_type") int i);

    @FormUrlEncoded
    @POST("im/group/coupon/status/")
    Observable<MultiCouponStatusResponse> getCouponStatus(@Field("group_id") long j, @Field("coupon_messages") String str);

    @GET("im/group/coupon/send")
    Observable<CouponFrequencyResponse> getFrequency(@Query("group_id") long j, @Query("source") int i);

    @GET("im/group/coupon/list/")
    Observable<CouponListResponse> getGroupCouponList(@Query("group_id") long j, @Query("read_index") long j2, @Query("cursor") long j3, @Query("limit") long j4);

    @GET("im/join_group_gift/get")
    Observable<JoinGroupGiftInfoResponse> getJoinGroupGift(@Query("user_id") long j, @Query("only_need_status") boolean z, @Query("only_available") boolean z2);

    @FormUrlEncoded
    @POST("im/join_group_gift/update")
    Observable<SetJoinGroupGiftResponse> updateJoinGroupGift(@Field("user_id") long j, @Field("update_type") int i, @Field("coupon_meta_id") String str);

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<FansGroupCouponApi> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(512));

        public static FansGroupCouponApi LIZ() {
            FansGroupCouponApi value = LIZIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return value;
        }
    }
}
