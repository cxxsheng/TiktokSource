package com.ss.android.ugc.aweme.shortvideo.api;

import X.C421201df;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.scene.Scene;
import retrofit2.http.GET;

/* loaded from: classes2.dex */
public interface JxReeditAnchorApi$RealApi {
    @GET("/aweme/v1/select/post/settings/")
    Call<C421201df> getReeditAnchors(@Query("item_id") String str, @Query(Scene.SCENE_SERVICE) String str2);
}
