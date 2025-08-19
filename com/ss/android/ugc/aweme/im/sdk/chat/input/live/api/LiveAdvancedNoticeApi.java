package com.ss.android.ugc.aweme.im.sdk.chat.input.live.api;

import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.im.sdk.chat.input.live.model.ImAdvancedNoticeAutoAlertSettingResponse;
import com.ss.android.ugc.aweme.im.sdk.chat.input.live.model.ImAdvancedNoticeSettingModel;
import com.ss.android.ugc.aweme.im.sdk.chat.input.live.model.ImAdvancedNoticeStatusResponse;
import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.http.FormUrlEncoded;

/* loaded from: classes38.dex */
public interface LiveAdvancedNoticeApi {
    public static final Companion LIZ = Companion.LIZ;

    @GET("/aweme/v1/im/group/webcast/announcement/summary")
    Observable<ImAdvancedNoticeSettingModel> getImAdvancedNoticeSetting(@Query("group_id") long j, @Query("version") int i);

    @GET("/aweme/v1/im/group/webcast/announcement/status/get")
    Observable<ImAdvancedNoticeStatusResponse> getImAdvancedNoticeStatus(@Query("group_id") long j, @Query("msg_id") long j2, @Query("conversation_short_id") long j3, @Query("appointment_id") long j4);

    @GET("/webcast/appointment/im/share")
    Observable<BaseResponse> sendLiveAppointment(@Query("appointment_id") long j, @Query("anchor_id") String str, @Query("is_send_msg") boolean z, @Query("conv_short_id") long j2, @Query("source") String str2);

    @FormUrlEncoded
    @POST(" /aweme/v1/im/group/webcast/announcement/subscribe")
    Observable<BaseResponse> subscribeLive(@Field("group_id") long j, @Field("status") int i, @Field("msg_id") long j2, @Field("conversation_short_id") long j3, @Field("appointment_id") long j4);

    @FormUrlEncoded
    @POST("/aweme/v1/im/group/webcast/announcement/remind/set")
    Observable<ImAdvancedNoticeAutoAlertSettingResponse> updateLiveAdvancedNoticeRemindSetting(@Field("group_id") long j, @Field("status") int i, @Field("appointment_id") long j2);

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<LiveAdvancedNoticeApi> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(156));
        public static final Lazy<LiveAdvancedNoticeApi> LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(158));
        public static final Lazy<Boolean> LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(157));

        public static LiveAdvancedNoticeApi LIZ() {
            LiveAdvancedNoticeApi value = LIZIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return value;
        }

        public static boolean LIZIZ() {
            return LIZLLL.getValue().booleanValue();
        }
    }
}
