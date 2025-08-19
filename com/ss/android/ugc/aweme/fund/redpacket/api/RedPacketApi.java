package com.ss.android.ugc.aweme.fund.redpacket.api;

import X.C1AYD;
import X.C2185491AYm;
import Y.AConsumerS133S0100000_46;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketComponentInfoResponse;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketCoverManageRequest;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketCoverManageResponse;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketCoverUploadConfig;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketDetailResponse;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketInfoResponse;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketOpenResponse;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketPreConsultResponse;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketQueryLotteryResultResponse;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketShareResponse;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.AFLambdaS405S0000000_46;
import kotlin.jvm.internal.ALambdaS504S0200000_31;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* loaded from: classes42.dex */
public interface RedPacketApi {
    public static final Companion LIZ = Companion.LIZ;

    @GET("/aweme/v1/commit/follow/user/")
    Observable<C2185491AYm> commitFollowUser(@Query("sec_user_id") String str, @Query("type") int i, @Query("from") int i2, @Query("from_pre") int i3, @Query("from_action") int i4, @Query("channel_id") int i5);

    @GET("/aweme/v1/assets/redpacket/promotion/get_components_info")
    Observable<RedPacketComponentInfoResponse> getComponentsInfo(@Query("order_no") String str, @Query("redpacket_channel") int i);

    @GET("/aweme/v1/assets/redpacket/cover/manage/")
    Observable<RedPacketCoverManageResponse> getRedPacketCoverManage(@Query("cover_id") String str, @Query("opt_type") int i);

    @GET("/aweme/v1/assets/redpacket/cover/upload/config")
    Observable<RedPacketCoverUploadConfig> getRedPacketCoverUploadConfig();

    @GET("/aweme/v1/im/redpacket/detail/")
    Observable<RedPacketDetailResponse> getRedPacketDetail(@Query("order_no") String str, @Query("max_time") long j, @Query("count") int i);

    @GET("/aweme/v1/im/redpacket/info/")
    Observable<RedPacketInfoResponse> getRedPacketInfo(@Query("order_no") String str);

    @FormUrlEncoded
    @POST("/aweme/v1/assets/redpacket/share")
    Observable<RedPacketShareResponse> getRedPacketShareIm(@Field("order_no") String str, @Field("item_id") String str2, @Field("share_channel") int i, @Field("opt_type") int i2, @Field("redpacket_channel") int i3);

    @FormUrlEncoded
    @POST("/aweme/v1/assets/redpacket/share")
    Observable<RedPacketShareResponse> getRedPacketShareIm(@Field("order_no") String str, @Field("item_id") String str2, @Field("image_index") String str3, @Field("share_channel") int i, @Field("opt_type") int i2, @Field("redpacket_channel") int i3);

    @FormUrlEncoded
    @POST("/aweme/v1/assets/redpacket/share")
    Observable<BaseResponse> logShare(@Field("order_no") String str, @Field("share_channel") int i, @Field("opt_type") int i2, @Field("redpacket_channel") int i3);

    @GET("/aweme/v1/im/redpacket/open/")
    Observable<RedPacketOpenResponse> openRedPacket(@Query("order_no") String str, @Query("open_command") String str2, @Query("rp_msg_id") long j, @Query("deduction_libra_val") int i, @Query("reward_libra_val") int i2, @Query("caijing_sdk_version") String str3);

    @GET("/aweme/v1/assets/promotion/pre_consult")
    Observable<RedPacketPreConsultResponse> promotionPreConsult(@Query("order_no") String str, @Query("redpacket_channel") int i);

    @GET("/aweme/v1/assets/redpacket/promotion/query_lottery_result")
    Observable<RedPacketQueryLotteryResultResponse> queryLotteryResult(@Query("ori_rp_order_no") String str, @Query("bind_card_biz_no") String str2, @Query("activity_id") String str3, @Query("promotion_biz_code") String str4, @Query("group_no") String str5);

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<RedPacketApi> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(285));

        public static RedPacketApi LIZ() {
            RedPacketApi value = LIZIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return value;
        }

        public static void LJ(String orderNo) {
            Intrinsics.checkNotNullParameter(orderNo, "orderNo");
            Single.fromObservable(LIZ().logShare(orderNo, 2, 2, 2)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS133S0100000_46((Function1) AFLambdaS405S0000000_46.get$arr$(157), 68), new AConsumerS133S0100000_46((Function1) AFLambdaS383S0000000_25.get$arr$(358), 68));
        }

        public static void LIZIZ(RedPacketCoverManageRequest request, Function1 onSuccess, Function1 onError) {
            Intrinsics.checkNotNullParameter(request, "request");
            Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
            Intrinsics.checkNotNullParameter(onError, "onError");
            if (request.LIZ.length() > 0) {
                Single.fromObservable(LIZ().getRedPacketCoverManage(request.LIZ, request.LIZIZ)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS133S0100000_46(onSuccess, 68), new AConsumerS133S0100000_46(onError, 68));
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("RedPacketApi request params invalid, request=");
            sb.append(request);
            onError.invoke(new IllegalArgumentException(StringBuilderCache.release(sb)));
        }

        public static void LJFF(C1AYD request, Function1 onSuccess, Function1 onError) {
            Intrinsics.checkNotNullParameter(request, "request");
            Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
            Intrinsics.checkNotNullParameter(onError, "onError");
            if (request.LIZ.length() > 0) {
                Single.fromObservable(LIZ().openRedPacket(request.LIZ, request.LIZJ, request.LIZLLL, request.LJ, request.LJFF, request.LIZIZ)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS133S0100000_46(onSuccess, 68), new AConsumerS133S0100000_46(onError, 68));
            } else {
                onError.invoke(new IllegalArgumentException("RedPacketApi order number cannot be empty"));
            }
        }

        public static void LIZJ(String orderNumber, long j, Function1 onSuccess, Function1 onError) {
            Intrinsics.checkNotNullParameter(orderNumber, "orderNumber");
            Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
            Intrinsics.checkNotNullParameter(onError, "onError");
            if (orderNumber.length() != 0 && j >= 0) {
                Single.fromObservable(LIZ().getRedPacketDetail(orderNumber, j, 20)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS133S0100000_46(onSuccess, 68), new AConsumerS133S0100000_46(onError, 68));
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("RedPacketApi request params invalid: orderNumber=");
            sb.append(orderNumber);
            sb.append(", cursor=");
            sb.append(j);
            onError.invoke(new IllegalArgumentException(StringBuilderCache.release(sb)));
        }

        public static void LIZLLL(String str, String str2, SharePackage sharePackage, Function1 function1) {
            String str3 = str;
            ALambdaS504S0200000_31 aLambdaS504S0200000_31 = new ALambdaS504S0200000_31(sharePackage, (SharePackage) function1, (Function1<? super SharePackage, Unit>) 67);
            RedPacketApi redPacketApiLIZ = LIZ();
            String str4 = "";
            if (str3 == null) {
                str3 = "";
            }
            if (str2 != null) {
                str4 = str2;
            }
            Single.fromObservable(redPacketApiLIZ.getRedPacketShareIm(str3, str4, 3, 1, 1)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS133S0100000_46((Function1) aLambdaS504S0200000_31, 68), new AConsumerS133S0100000_46((Function1) AFLambdaS383S0000000_25.get$arr$(357), 68));
        }
    }
}
