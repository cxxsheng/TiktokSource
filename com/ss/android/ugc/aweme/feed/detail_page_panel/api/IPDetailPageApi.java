package com.ss.android.ugc.aweme.feed.detail_page_panel.api;

import X.C19922912qW;
import com.google.gson.JsonObject;
import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes36.dex */
public interface IPDetailPageApi {
    public static final C19922912qW LIZ = C19922912qW.LIZ;

    @GET("/aweme/v1/medium/get/united/anchor/info/")
    Observable<JsonObject> getCardFeed(@Query("cid") String str, @Query("aweme_id") String str2, @Query("united_source") boolean z, @Query("insert_id") String str3, @Query("previous_page_v2") String str4, @Query("ysz_structure_page_preview_mode_v2") String str5, @Query("is_lite_request") boolean z2);
}
