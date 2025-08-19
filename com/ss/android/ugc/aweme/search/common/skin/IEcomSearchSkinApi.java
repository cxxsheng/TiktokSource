package com.ss.android.ugc.aweme.search.common.skin;

import com.bytedance.retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes20.dex */
public interface IEcomSearchSkinApi {
    @GET("/ecom/search/suggest_query/")
    Call<String> getSearchCardData(@Query("business_id") String str, @Query("from_group_id") String str2, @Query("cluster") String str3);

    @GET("/aweme/v2/ecom/search/mid_page/search_ui_style")
    Call<String> requestSkin(@Query("page_type") String str, @Query("search_channel") String str2, @Query("enter_from") String str3, @Query("enter_from_second") String str4);
}
