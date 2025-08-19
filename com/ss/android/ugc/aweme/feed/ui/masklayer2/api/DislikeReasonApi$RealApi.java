package com.ss.android.ugc.aweme.feed.ui.masklayer2.api;

import com.bytedance.retrofit2.Call;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.Map;
import retrofit2.http.FieldMap;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;

/* loaded from: classes2.dex */
public interface DislikeReasonApi$RealApi {
    @FormUrlEncoded
    @POST("/aweme/v1/commit/dislike/item/")
    Call<BaseResponse> disLikeReason(@FieldMap Map<String, String> map);
}
