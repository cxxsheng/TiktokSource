package com.ss.android.ugc.aweme.material.api;

import X.C1325090kTg;
import X.C409710FvC;
import X.C409730FvE;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.scene.Scene;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.aweme.material.model.MaterialListResponse;

/* loaded from: classes22.dex */
public interface IMaterialListApi {
    public static final C1325090kTg LIZ = C1325090kTg.LIZ;

    @GET("/aweme/v1/ulike/merged/material/list/")
    ListenableFuture<MaterialListResponse> getMaterialList(@Query("cut_same_sdk_version") String str, @Query("cursor") long j, @Query("count") int i, @Query("refresh") boolean z, @Query(Scene.SCENE_SERVICE) int i2, @Query("enter_from") int i3);

    @GET("/aweme/v1/ulike/merged/material/search/")
    ListenableFuture<C409730FvE> getMaterialSearchList(@Query("cut_same_sdk_version") String str, @Query("search_name") String str2, @Query(Scene.SCENE_SERVICE) int i);

    @GET("/aweme/v1/ulike/profile/template/list/")
    ListenableFuture<C409710FvC> getTemplateList(@Query("cut_same_sdk_version") String str, @Query("cursor") long j, @Query("count") int i, @Query("user_id") String str2, @Query("sec_user_id") String str3);
}
