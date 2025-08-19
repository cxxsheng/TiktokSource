package com.ss.android.ugc.aweme.live.avatarPreview;

import X.C916140Zq5;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.ss.android.ugc.aweme.live.response.Response;
import io.reactivex.Observable;

/* loaded from: classes51.dex */
public interface FacePositionApi {
    @GET("/webcast/distribution/face_position/")
    Observable<Response<C916140Zq5>> facePosition(@Query("room_id") long j, @Query("anchor_id") String str, @Query("stream_id") long j2);
}
