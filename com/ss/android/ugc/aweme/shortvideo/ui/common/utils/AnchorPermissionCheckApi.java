package com.ss.android.ugc.aweme.shortvideo.ui.common.utils;

import X.C1HPS;
import io.reactivex.Single;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes11.dex */
public interface AnchorPermissionCheckApi {
    @GET("/aweme/v1/anchor/publish/check/")
    Single<C1HPS> checkAnchorPermission(@Query("anchor_type") int i, @Query("anchor_id") String str, @Query("from_scene") String str2, @Query("item_type") int i2, @Query("biz_data") String str3, @Query("open_platform_key") String str4, @Query("upload_origin") String str5, @Query("commerce_intention") Integer num);
}
