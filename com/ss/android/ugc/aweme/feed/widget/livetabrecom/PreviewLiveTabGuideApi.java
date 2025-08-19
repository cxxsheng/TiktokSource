package com.ss.android.ugc.aweme.feed.widget.livetabrecom;

import X.C925020a4P;
import com.bytedance.android.livesdkapi.depend.model.live.PreviewExitGuideData;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.live.response.Response;
import io.reactivex.Observable;

/* loaded from: classes16.dex */
public interface PreviewLiveTabGuideApi {
    public static final C925020a4P LIZ = C925020a4P.LIZ;

    @POST("/webcast/preview/live_tab_guide/")
    Observable<Response<PreviewExitGuideData>> fetchLiveTabGuide(@Query("room_id") long j, @Query("anchor_id") String str, @Query("is_follow") boolean z, @Query(Scene.SCENE_SERVICE) String str2);
}
