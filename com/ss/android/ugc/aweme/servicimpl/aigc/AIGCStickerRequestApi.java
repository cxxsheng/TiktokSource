package com.ss.android.ugc.aweme.servicimpl.aigc;

import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.aigc.model.AIGCStickerResponse;
import io.reactivex.Observable;

/* loaded from: classes40.dex */
public final class AIGCStickerRequestApi {
    public static final /* synthetic */ int LIZ = 0;

    /* renamed from: com.ss.android.ugc.aweme.servicimpl.aigc.AIGCStickerRequestApi$AIGCStickerRequestApi, reason: collision with other inner class name */
    public interface InterfaceC0367AIGCStickerRequestApi {
        @GET("/aweme/v1/generate/query/")
        Observable<AIGCStickerResponse> queryCompileResult(@Query("request_id") String str, @Query(Scene.SCENE_SERVICE) int i);
    }
}
