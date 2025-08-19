package com.ss.android.ugc.aweme.im.group.impl.business.setting;

import X.C1108900eqz;
import X.C368390EPq;
import X.C373830EeQ;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.model.GroupIndicatorsResponse;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.model.GroupUpdateResponse;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.model.GroupOperateResponse;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.model.GroupUpgradeInfoResponse;
import com.ss.android.ugc.aweme.im.sdk.model.AIDoubleTopicResponse;
import com.ss.android.ugc.aweme.im.sdk.model.AIDoubleTopicUpdateResponse;
import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.http.Body;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* loaded from: classes31.dex */
public interface ImGroupSettingApi {
    public static final Companion LIZ = Companion.LIZ;

    @POST("/aweme/v1/im/chatai/chat_topic/info/")
    Observable<AIDoubleTopicResponse> getAIDoubleTopicResponse(@Body C368390EPq c368390EPq);

    @POST("/aweme/v1/im/group_v2/get_group_indicators")
    Observable<GroupIndicatorsResponse> getGroupIndicatorsInfo(@Body C1108900eqz c1108900eqz);

    @GET("/aweme/v1/im/group/upgrade_info/")
    Observable<GroupUpgradeInfoResponse> getGroupUpgradeInfoResponse(@Query("group_id") Long l, @Query("biz_ext") String str);

    @GET("/aweme/v1/im/group_v2/operation/scan")
    Observable<GroupOperateResponse> getOperateInfo(@Query("group_id") Long l, @Query("cursor") Long l2);

    @FormUrlEncoded
    @POST("/aweme/v1/im/group/update/")
    Observable<GroupUpdateResponse> sendGroupUpdateRequest(@Field("group_id") Long l, @Field("type") int i, @Field("update_value") String str);

    @POST("/aweme/v1/im/chatai/chat_topic/update/")
    Observable<AIDoubleTopicUpdateResponse> updateAIDoubleTopic(@Body C373830EeQ c373830EeQ);

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<ImGroupSettingApi> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(363));

        public static ImGroupSettingApi LIZ() {
            ImGroupSettingApi value = LIZIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return value;
        }
    }
}
