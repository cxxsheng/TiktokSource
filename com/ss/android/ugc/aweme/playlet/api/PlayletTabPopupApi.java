package com.ss.android.ugc.aweme.playlet.api;

import X.C412270FzK;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.playlet.model.PlayletTabPopupResponse;
import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes2.dex */
public interface PlayletTabPopupApi {
    public static final C412270FzK LIZ = C412270FzK.LIZ;

    @GET("/aweme/v1/series/popup/")
    Observable<PlayletTabPopupResponse> getPlayletPopupData(@Query(Scene.SCENE_SERVICE) String str, @Query("from_channel") String str2);
}
