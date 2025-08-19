package com.ss.android.ugc.aweme.fund.transfer.api;

import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.fund.transfer.model.GroupSplitBillInfoResponse;
import com.ss.android.ugc.aweme.fund.transfer.model.TransferDetailResponse;
import com.ss.android.ugc.aweme.fund.transfer.model.TransferInfoResponse;
import com.ss.android.ugc.aweme.fund.transfer.model.TransferOpenResponse;
import com.ss.android.ugc.aweme.fund.transfer.model.TransferPayStatusResponse;
import com.ss.android.ugc.aweme.fund.transfer.model.TransferRemindResponse;
import com.ss.android.ugc.aweme.fund.transfer.model.TransferSendResponse;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes42.dex */
public interface TransferApi {
    public static final Companion LIZ = Companion.LIZ;

    @GET("/aweme/v1/assets/split/bill/info")
    Observable<GroupSplitBillInfoResponse> getGroupSplitBillInfo(@Query("split_bill_order_no") String str);

    @GET("/aweme/v1/assets/transfer/detail/")
    Observable<TransferDetailResponse> getTransferDetail(@Query("order_no") String str);

    @GET("/aweme/v1/assets/transfer/pay_status/")
    Observable<TransferPayStatusResponse> getTransferPayStatus(@Query("order_no") String str, @Query("retry_times") int i, @Query("conversation_short_id") long j, @Query("client_msg_id") String str2);

    @GET("/aweme/v1/assets/redpacket/im/notify/")
    Observable<TransferRemindResponse> remindReceiveTransfer(@Query("order_no") String str, @Query("merchant_id") String str2, @Query(Constants.APP_ID) String str3, @Query("enter_source") String str4);

    @GET("/aweme/v1/assets/transfer/open/")
    Observable<TransferOpenResponse> transferOpen(@Query("order_no") String str, @Query("verification_info") String str2, @Query("action_type") int i, @Query("client_msg_id") String str3, @Query("caijing_sdk_version") String str4);

    @GET("/aweme/v1/assets/transfer/pre_consult/")
    Observable<TransferInfoResponse> transferPreConsult(@Query("recv_uid") long j, @Query("conv_short_id") long j2);

    @GET("/aweme/v1/assets/transfer/create/")
    Observable<TransferSendResponse> transferSend(@Query("recv_uid") long j, @Query("conv_short_id") long j2, @Query("amount") long j3, @Query(MiPushMessage.KEY_TITLE) String str, @Query("client_msg_id") String str2, @Query("transfer_order_no") String str3, @Query("verification_info") String str4, @Query("caijing_sdk_version") String str5, @Query("tea_source") String str6);

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final String LIZIZ;
        public static final Lazy<TransferApi> LIZJ;

        public static TransferApi LIZ() {
            TransferApi value = LIZJ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return value;
        }

        static {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("https://");
            sb.append(AppContextManager.getApiHost().API_HOST_I_SNSSDK);
            sb.append("/aweme/v1/");
            LIZIZ = StringBuilderCache.release(sb);
            LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(302));
        }
    }
}
