package com.ss.android.ugc.aweme.feed.api;

import X.C20168613p3;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.ss.android.ugc.aweme.feed.quick.uimodule.ordershow.model.FeedOrderShowSchemaResponse;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;

/* loaded from: classes36.dex */
public interface FeedOrderShowCardApi {
    public static final C20168613p3 LIZ = C20168613p3.LIZ;

    @GET("/comment/v2/publish_schema")
    Observable<FeedOrderShowSchemaResponse> getCommentPublishSchema(@Query(MiPushMessage.KEY_CONTENT) String str, @Query("order_id") String str2, @Query("video_list") String str3, @Query("photos") String str4);
}
