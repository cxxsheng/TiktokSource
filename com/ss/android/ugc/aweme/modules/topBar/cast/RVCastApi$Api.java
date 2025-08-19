package com.ss.android.ugc.aweme.modules.topBar.cast;

import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes36.dex */
public interface RVCastApi$Api {
    @GET("/aweme/v1/cast/screen/black/infos/")
    Observable<String> getCastEnable(@Query("ids") String str);

    @GET("/aweme/v1/long/video/screencast/uisetting")
    Observable<String> getLongVideoCastUiConfig(@Query("album_id") String str, @Query("episode_id") String str2, @Query("episode_aweme_id") String str3, @Query("album_type") int i, @Query("album_label") int i2);

    @GET("/aweme/v1/cast/screen/infos/")
    Observable<String> getVideoInfoList(@Query("vids") String str, @Query("item_ids") String str2, @Query("lvideo_item_map") String str3);
}
