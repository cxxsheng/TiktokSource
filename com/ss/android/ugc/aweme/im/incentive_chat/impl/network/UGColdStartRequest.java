package com.ss.android.ugc.aweme.im.incentive_chat.impl.network;

import X.C1844500xzR;
import X.C1844510xzS;
import X.C412790G0k;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Header;
import com.bytedance.retrofit2.http.POST;
import com.google.gson.JsonObject;
import io.reactivex.Observable;

/* loaded from: classes31.dex */
public interface UGColdStartRequest {
    @GET("/aweme/ug/general/cold_start")
    Observable<C1844510xzS<C1844500xzR>> getUGColdStartInfo(@Header("x-tt-request-tag") String str);

    @GET("/aweme/ug/general/cold_start")
    Observable<JsonObject> getUGColdStartJsonInfo(@Header("x-tt-request-tag") String str);

    @POST("/aweme/ug/general/incentive_chat/group/candidates_group/report")
    Observable<C1844510xzS<Object>> uploadSelectGroup(@Body C412790G0k c412790G0k);
}
