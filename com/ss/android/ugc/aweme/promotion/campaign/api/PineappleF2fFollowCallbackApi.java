package com.ss.android.ugc.aweme.promotion.campaign.api;

import com.bytedance.retrofit2.http.FieldMap;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import java.util.Map;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public interface PineappleF2fFollowCallbackApi {
    @FormUrlEncoded
    @POST("/aweme/v3/f2f/follow_callback/")
    Object followCallbackRewards(@FieldMap Map<String, String> map, Continuation<? super F2fFollowCallbackResp> continuation);
}
