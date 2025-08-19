package com.ss.android.ugc.aweme.visionsearch.model.repo;

import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import com.ss.android.ugc.aweme.visionsearch.model.data.VisionSearchRsp;

/* loaded from: classes46.dex */
public interface VisionSearchApi {
    @FormUrlEncoded
    @POST("/webcast/game/feed/list")
    Call<VisionSearchRsp> doVisionSearchRequest(@Field("video_id") String str, @Field("count") int i, @Field("offset") int i2);
}
