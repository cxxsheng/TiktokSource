package com.ss.android.ugc.aweme.search.vision.model.repo;

import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.http.POST;
import retrofit2.http.Multipart;
import retrofit2.http.Part;

/* loaded from: classes20.dex */
public interface PreloadAckApi {
    @POST("/aweme/v2/ecom/search/data/report/")
    @Multipart
    Call<Object> photoACK(@Part("search_type") String str, @Part("search_id") String str2, @Part("enter_from") String str3, @Part("search_channel") String str4, @Part("report_type") String str5, @Part("data") String str6);
}
