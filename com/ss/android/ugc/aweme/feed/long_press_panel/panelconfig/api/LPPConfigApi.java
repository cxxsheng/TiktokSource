package com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.api;

import X.C1091400eOl;
import com.bytedance.scene.Scene;
import kotlin.coroutines.Continuation;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes18.dex */
public interface LPPConfigApi {
    public static final C1091400eOl LIZ = C1091400eOl.LIZ;

    @GET("/aweme/v2/play_control/aweme/long_press_panel/")
    Object getLPPConfig(@Query(Scene.SCENE_SERVICE) String str, @Query("data_hash") String str2, Continuation<? super LPPConfigResponse> continuation);

    @GET("/aweme/v2/play_control/aweme/long_press_panel/v2/")
    Object getLPPConfigV2(@Query(Scene.SCENE_SERVICE) String str, @Query("data_hash") String str2, Continuation<? super LPPConfigResponse> continuation);
}
