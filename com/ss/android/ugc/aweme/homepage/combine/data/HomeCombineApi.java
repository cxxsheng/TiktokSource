package com.ss.android.ugc.aweme.homepage.combine.data;

import X.C0AAJ;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.Header;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.scene.Scene;
import java.util.Map;
import kotlinx.coroutines.Deferred;

/* loaded from: classes2.dex */
public final class HomeCombineApi {
    public static final /* synthetic */ int LIZ = 0;

    public interface Api {
        @POST("/aweme/homepage/combine/")
        Deferred<String> postHomeCombineData(@Header("x-tt-request-tag") String str, @Query(Scene.SCENE_SERVICE) String str2, @Body Map<String, C0AAJ> map);
    }
}
