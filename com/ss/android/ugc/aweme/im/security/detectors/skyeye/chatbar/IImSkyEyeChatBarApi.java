package com.ss.android.ugc.aweme.im.security.detectors.skyeye.chatbar;

import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.InterventionConfigModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;

/* loaded from: classes38.dex */
public interface IImSkyEyeChatBarApi {
    public static final Companion LIZ = Companion.LIZ;

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<IImSkyEyeChatBarApi> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(168));
    }

    @FormUrlEncoded
    @POST("/aweme/v3/floater/config/")
    Observable<InterventionConfigModel> getInterventionConfig(@Field("biz_id") long j, @Field("conv_type") long j2, @Field("conv_short_id") long j3, @Field("opposite_user_id") String str, @Field("dialog_code") String str2, @Field("extra_data") String str3);

    @FormUrlEncoded
    @POST("/aweme/v3/floater/status/")
    Observable<BaseResponse> uploadInterventionResult(@Field("biz_scene") String str, @Field("session_id") long j, @Field("opposite_user_id") String str2, @Field("status") int i, @Field(MiPushMessage.KEY_CONTENT) String str3, @Field("toast_info") String str4);
}
