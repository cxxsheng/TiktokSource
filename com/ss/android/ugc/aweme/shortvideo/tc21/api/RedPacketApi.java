package com.ss.android.ugc.aweme.shortvideo.tc21.api;

import X.C0GUT;
import X.C0TIK;
import X.C2039207s3;
import X.C20786516Fo;
import X.C2268221DjV;
import X.C389101Wk;
import X.C416290GDw;
import Y.AConsumerS97S0100000_9;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.ss.android.ugc.aweme.shortvideo.tc21.def.RedPacketType;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.Query;

/* loaded from: classes2.dex */
public interface RedPacketApi {
    public static final Companion LIZ = Companion.LIZ;

    @POST("/aweme/v1/social/rp/drop/")
    Observable<Object> dropRedPacket(@Query("aid") int i, @Query("out_order_no") String str, @Query("rp_type") int i2, @Query("rp_order_no") String str2, @Query("biz_content") String str3, @Query("risk_info") String str4, @Query("rp_wallet_type") int i3);

    @GET("/aweme/v1/social/rp/resource_status/")
    Observable<C389101Wk> queryCouponStatus(@Query("resource_id") String str, @Query("out_order_no") String str2, @Query("rp_wallet_type") int i);

    @GET("/aweme/v1/social/rp/detail/")
    Observable<C2039207s3> queryRpDetail(@Query("aid") int i, @Query("rp_order_no") String str, @Query("rp_type") int i2, @Query("is_hide_recv_list") boolean z, @Query("rp_wallet_type") int i3);

    @GET("/aweme/v1/social/rp/detail/")
    Observable<C2039207s3> queryRpDetail(@Query("rp_order_no") String str, @Query("rp_type") int i, @Query("is_hide_recv_list") boolean z, @Query("rp_wallet_type") int i2);

    @FormUrlEncoded
    @POST("/aweme/v1/social/rp/send/")
    Observable<C416290GDw> sendRedPacket(@Field("mp_id") String str, @Field("user_name") String str2, @Field("aid") int i, @Field("out_order_no") String str3, @Field("rp_amount") long j, @Field("rp_num") int i2, @Field("expiration_time") long j2, @Field("currency") String str4, @Field("subject") String str5, @Field("rp_type") int i3, @Field("trade_type") int i4, @Field("biz_content") String str6, @Field("attach") String str7, @Field("risk_info") String str8, @Field("resource_id") String str9, @Field("user_limit") int i5, @Field("rp_biz_kind") int i6, @Field("rp_wallet_type") int i7);

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<RedPacketApi> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(582));
        public static final Lazy<RedPacketApi> LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(581));

        public static void LIZ(String str, int i, boolean z, Function1 onSuccess, Function1 onError) {
            Observable<C2039207s3> observableQueryRpDetail;
            Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
            Intrinsics.checkNotNullParameter(onError, "onError");
            if (str != null && str.length() != 0) {
                if (z) {
                    observableQueryRpDetail = LIZJ.getValue().queryRpDetail(((C20786516Fo) C2268221DjV.LIZ().getApplicationService()).LIZ(), str, 2, true, 0);
                } else {
                    observableQueryRpDetail = LIZIZ.getValue().queryRpDetail(str, i, true, 1);
                }
                Single.fromObservable(observableQueryRpDetail).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS97S0100000_9(onSuccess, 57), new AConsumerS97S0100000_9(onError, 57));
                return;
            }
            onError.invoke(new Throwable("params invalid"));
        }

        public static void LIZIZ(boolean z, String str, String couponId, C0GUT request, RedPacketType rpType, Function1 onSuccess, Function1 onError) {
            RedPacketApi value;
            String nickname;
            int i;
            Intrinsics.checkNotNullParameter(couponId, "couponId");
            Intrinsics.checkNotNullParameter(request, "request");
            Intrinsics.checkNotNullParameter(rpType, "rpType");
            Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
            Intrinsics.checkNotNullParameter(onError, "onError");
            if (z) {
                value = LIZJ.getValue();
            } else {
                value = LIZIZ.getValue();
            }
            C0TIK currentUser = C2268221DjV.LIZ().getAccountService().getCurrentUser();
            if (currentUser == null || (nickname = currentUser.getNickname()) == null) {
                nickname = "";
            }
            int iLIZ = ((C20786516Fo) C2268221DjV.LIZ().getApplicationService()).LIZ();
            String str2 = request.LIZJ;
            int i2 = request.LIZIZ;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("resource_id", couponId);
            jSONObject.put("resource_type", ProfileManager.VERSION);
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            String str3 = request.LJI;
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject());
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, "toString(...)");
            if (z) {
                i = 1;
            } else {
                i = 2;
            }
            Single.fromObservable(value.sendRedPacket(str, nickname, iLIZ, str2, 0L, i2, 0L, "CNY", "", 2, 2, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, str3, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, couponId, i, rpType.getValue(), !z ? 1 : 0)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS97S0100000_9(onSuccess, 57), new AConsumerS97S0100000_9(onError, 57));
        }
    }
}
