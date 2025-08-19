package com.ss.android.ugc.aweme.im.security.detectors.skyeye.global;

import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;

/* loaded from: classes38.dex */
public interface IImSkyEyeGlobalApi {
    public static final Companion LIZ = Companion.LIZ;

    @FormUrlEncoded
    @POST("/aweme/v3/globaltoast/config/")
    Observable<SkyEyeInterventionModel> fetchDialogConfig(@Field(Scene.SCENE_SERVICE) String str, @Field("toast_code") String str2, @Field("biz_id") long j, @Field(MiPushMessage.KEY_EXTRA) String str3);

    @FormUrlEncoded
    @POST("/aweme/v3/globalfloater/config/")
    Observable<SkyEyeInterventionModel> fetchFloaterConfig(@Field(Scene.SCENE_SERVICE) String str, @Field("toast_code") String str2, @Field("biz_id") long j, @Field(MiPushMessage.KEY_EXTRA) String str3, @Field("shown_count") int i);

    @FormUrlEncoded
    @POST("/aweme/v3/globaltoast/status/")
    Observable<BaseResponse> uploadDialogResult(@Field(Scene.SCENE_SERVICE) String str, @Field("toast_code") String str2, @Field("biz_id") long j, @Field(MiPushMessage.KEY_EXTRA) String str3, @Field("status") int i, @Field(MiPushMessage.KEY_CONTENT) String str4);

    @FormUrlEncoded
    @POST("/aweme/v3/globalfloater/status/")
    Observable<BaseResponse> uploadFloaterResult(@Field(Scene.SCENE_SERVICE) String str, @Field("toast_code") String str2, @Field("biz_id") long j, @Field(MiPushMessage.KEY_EXTRA) String str3, @Field("status") int i, @Field(MiPushMessage.KEY_CONTENT) String str4);

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<IImSkyEyeGlobalApi> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(170));

        public static IImSkyEyeGlobalApi LIZ() {
            return LIZIZ.getValue();
        }
    }
}
