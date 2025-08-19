package com.ss.android.ugc.aweme.shortvideo.ui.common.utils;

import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes.dex */
public interface BeautyMeSyncApi {
    @POST("/aweme/v1/creation/post/ulike/")
    Observable<BeautyMeSyncResponse> syncTo(@Query("aweme_id") String str, @Query("ulike_open_id") String str2);
}
