package com.ss.android.ugc.aweme.im.sdk.notification.bean.guide;

import X.C15KC;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.POST;
import com.ss.android.ugc.awemepushapi.PushGuideResponse;
import io.reactivex.Observable;
import retrofit2.http.FormUrlEncoded;

/* loaded from: classes38.dex */
public interface PushPermissionApi {
    public static final C15KC LIZ = C15KC.LIZ;

    @FormUrlEncoded
    @POST("/cloudpush/pull/psort/v2/")
    Observable<PushGuideResponse> getPushPermissionDialogGuideData(@Field("push_type") String str, @Field("permission_scene") String str2, @Field("permission_type") String str3, @Field("trigger_extra") String str4);
}
