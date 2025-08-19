package com.ss.android.ugc.aweme.shortvideo.publish;

import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.scene.Scene;
import io.reactivex.Observable;

/* loaded from: classes11.dex */
public interface PublishDeclareApi {
    @GET("/aweme/v3/user_declaration/suggestion/")
    Observable<PublishDeclareModel> getSetting(@Query(Scene.SCENE_SERVICE) String str);
}
