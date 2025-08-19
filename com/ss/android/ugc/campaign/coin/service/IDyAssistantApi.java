package com.ss.android.ugc.campaign.coin.service;

import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.retrofit2.http.QueryMap;
import com.ss.android.ugc.campaign.coin.task.AssistantGuideResponse;
import io.reactivex.Observable;
import java.util.Map;

/* loaded from: classes17.dex */
public interface IDyAssistantApi {
    @POST("/aweme/ughun/incentive/pendant_guide/")
    Observable<AssistantGuideResponse> pendantGuide(@Query("pendant_stop_round") int i, @QueryMap Map<String, String> map);
}
