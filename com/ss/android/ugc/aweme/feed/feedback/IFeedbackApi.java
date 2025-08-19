package com.ss.android.ugc.aweme.feed.feedback;

import X.C912660ZkT;
import X.C941030aUE;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.scene.Scene;
import io.reactivex.Observable;

/* loaded from: classes16.dex */
public interface IFeedbackApi {
    public static final C912660ZkT LIZ = C912660ZkT.LIZ;

    @POST("/webcast/distribution/feedback_show/")
    Observable<C941030aUE<Object>> feedbackCardShow(@Query("feedback_id") long j, @Query("room_id") long j2, @Query("flow_type") int i, @Query("feedback_type") int i2, @Query("room_type") String str, @Query("feedback_position") int i3, @Query("bind_room_invalid") boolean z, @Query(Scene.SCENE_SERVICE) int i4);
}
