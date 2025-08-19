package com.ss.android.ugc.aweme.record;

import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.scene.Scene;
import io.reactivex.Observable;

/* loaded from: classes.dex */
public interface PublishPopupApi {
    @GET("/aweme/v1/publish/popup/")
    Observable<PublishPopupResponse> getPopupResponse(@Query(Scene.SCENE_SERVICE) String str);
}
