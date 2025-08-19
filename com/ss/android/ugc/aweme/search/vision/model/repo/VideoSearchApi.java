package com.ss.android.ugc.aweme.search.vision.model.repo;

import X.C1197550h9y;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import java.util.Map;
import retrofit2.http.FieldMap;
import retrofit2.http.HeaderMap;

/* loaded from: classes20.dex */
public interface VideoSearchApi {
    @FormUrlEncoded
    @POST("/aweme/v1/ecom/search/goods/video/")
    Call<C1197550h9y> videoSearchNormal(@FieldMap Map<String, Object> map, @HeaderMap Map<String, String> map2);
}
