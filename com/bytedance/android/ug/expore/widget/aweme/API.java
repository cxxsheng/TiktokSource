package com.bytedance.android.ug.expore.widget.aweme;

import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;

/* loaded from: classes19.dex */
public interface API {
    @FormUrlEncoded
    @POST("/aweme/v2/widget/refresh/")
    Observable<AwemeWidgetResponse> requestSceneStrategyConfig(@Field("business_id") String str, @Field("widget_size") String str2, @Field(MiPushMessage.KEY_EXTRA) String str3);
}
