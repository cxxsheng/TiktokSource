package com.ss.android.ugc.aweme.modules.topBar.cast;

import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes22.dex */
public interface RVCastApi$XSGApi {
    @GET("/video/tv/cast/is_only_cast_on_xsg/v0/")
    Observable<String> getOfficialDeviceOnly(@Query("scene_id") int i, @Query("item_id") long j, @Query("item_type") int i2);

    @GET("/video/tv/cast/ui_config_info/v0/")
    Observable<String> getUiConfig(@Query("mobile_scene_id") int i);
}
