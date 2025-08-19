package com.ss.android.ugc.aweme.hotspot.today;

import com.bytedance.scene.Scene;
import kotlin.coroutines.Continuation;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes.dex */
public interface HotSpotMustSeeApi {
    @GET("/aweme/v1/hotspot/feed/selected/")
    Object getMustSeeDataInternal(@Query("count") int i, @Query("offset") int i2, @Query(Scene.SCENE_SERVICE) String str, @Query("sentence_id") String str2, Continuation<? super HotSpotMustSeeStruct> continuation);
}
