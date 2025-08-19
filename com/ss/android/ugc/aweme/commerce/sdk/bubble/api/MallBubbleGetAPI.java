package com.ss.android.ugc.aweme.commerce.sdk.bubble.api;

import X.C1FB1;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.ss.android.ugc.aweme.commerce.service.mallmessage.model.MallMessageInfo;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import java.util.Map;

/* loaded from: classes47.dex */
public interface MallBubbleGetAPI {
    public static final C1FB1 LIZ = C1FB1.LIZ;

    @GET("/aweme/v2/commerce/bubble/get")
    Observable<MallMessageInfo> mallBubbleGet(@Query("msg_type") Integer num, @Query("msg_sub_type") Integer num2, @Query("now_tag_type") Integer num3, @Query("now_tag_text") String str, @Query(MiPushMessage.KEY_EXTRA) Map<String, String> map);
}
