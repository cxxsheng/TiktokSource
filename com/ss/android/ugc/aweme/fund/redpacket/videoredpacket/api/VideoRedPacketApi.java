package com.ss.android.ugc.aweme.fund.redpacket.videoredpacket.api;

import Y.AConsumerS133S0100000_46;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketDetailResponse;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketInfoResponse;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketOpenResponse;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes42.dex */
public interface VideoRedPacketApi {
    public static final Companion LIZ = Companion.LIZ;

    @GET("/aweme/v1/assets/redpacket/detail")
    Observable<RedPacketDetailResponse> getRedPacketDetail(@Query("order_no") String str, @Query("max_time") long j, @Query("count") int i, @Query("redpacket_channel") int i2);

    @GET("/aweme/v1/assets/redpacket/info")
    Observable<RedPacketInfoResponse> getRedPacketInfo(@Query("order_no") String str, @Query("redpacket_channel") int i);

    @GET("/aweme/v1/assets/redpacket/info")
    Observable<RedPacketInfoResponse> getVideoRedPacketInfo(@Query("order_no") String str, @Query("redpacket_channel") int i, @Query("enter_source") String str2);

    @GET("/aweme/v1/assets/redpacket/open")
    Observable<RedPacketOpenResponse> openRedPacket(@Query("order_no") String str, @Query("caijing_sdk_version") String str2, @Query("redpacket_channel") int i);

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final String LIZIZ;
        public static final Lazy<VideoRedPacketApi> LIZJ;

        public static VideoRedPacketApi LIZJ() {
            VideoRedPacketApi value = LIZJ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return value;
        }

        static {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("https://");
            sb.append(AppContextManager.getApiHost().API_HOST_I_SNSSDK);
            sb.append("/aweme/v1/");
            LIZIZ = StringBuilderCache.release(sb);
            LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(287));
        }

        public static void LIZIZ(int i, String orderNumber, Function1 onSuccess, Function1 onError) {
            Intrinsics.checkNotNullParameter(orderNumber, "orderNumber");
            Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
            Intrinsics.checkNotNullParameter(onError, "onError");
            if (orderNumber.length() == 0) {
                onError.invoke(new IllegalArgumentException("RedPacketApi order number cannot be empty"));
            } else {
                Single.fromObservable(LIZJ().getRedPacketInfo(orderNumber, i)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS133S0100000_46(onSuccess, 69), new AConsumerS133S0100000_46(onError, 69));
            }
        }

        public static void LJ(int i, String orderNumber, Function1 onSuccess, Function1 onError) {
            Intrinsics.checkNotNullParameter(orderNumber, "orderNumber");
            Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
            Intrinsics.checkNotNullParameter(onError, "onError");
            if (orderNumber.length() == 0) {
                onError.invoke(new IllegalArgumentException("RedPacketApi order number cannot be empty"));
            } else {
                Single.fromObservable(LIZJ().openRedPacket(orderNumber, TTCJPayUtils.Companion.getInstance().getSDKVersion(), i)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS133S0100000_46(onSuccess, 69), new AConsumerS133S0100000_46(onError, 69));
            }
        }

        public static void LIZ(int i, long j, String orderNumber, Function1 onSuccess, Function1 onError) {
            Intrinsics.checkNotNullParameter(orderNumber, "orderNumber");
            Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
            Intrinsics.checkNotNullParameter(onError, "onError");
            if (orderNumber.length() != 0 && j >= 0) {
                Single.fromObservable(LIZJ().getRedPacketDetail(orderNumber, j, 20, i)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS133S0100000_46(onSuccess, 69), new AConsumerS133S0100000_46(onError, 69));
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("RedPacketApi request params invalid: orderNumber=");
            sb.append(orderNumber);
            sb.append(", cursor=");
            sb.append(j);
            onError.invoke(new IllegalArgumentException(StringBuilderCache.release(sb)));
        }

        public static void LIZLLL(Companion companion, String orderNumber, String enterSource, Function1 onSuccess, Function1 onError) {
            companion.getClass();
            Intrinsics.checkNotNullParameter(orderNumber, "orderNumber");
            Intrinsics.checkNotNullParameter(enterSource, "enterSource");
            Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
            Intrinsics.checkNotNullParameter(onError, "onError");
            if (orderNumber.length() == 0) {
                onError.invoke(new IllegalArgumentException("RedPacketApi order number cannot be empty"));
            } else {
                Single.fromObservable(LIZJ().getVideoRedPacketInfo(orderNumber, 1, enterSource)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS133S0100000_46(onSuccess, 69), new AConsumerS133S0100000_46(onError, 69));
            }
        }
    }
}
