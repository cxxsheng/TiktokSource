package com.ss.android.ugc.aweme.following.repository;

import X.C411070FxO;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.scene.Scene;
import io.reactivex.Observable;
import retrofit2.http.Query;

/* loaded from: classes2.dex */
public interface FollowWidgetEventReportApi {
    public static final C411070FxO LIZ = C411070FxO.LIZ;

    @POST("/yumme/v2/diversion/event/report/")
    Observable<Object> postFollowWidgetEvent(@Query(Scene.SCENE_SERVICE) String str, @Query("event_name") String str2, @Query("count") int i);
}
