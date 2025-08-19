package com.bytedance.android.livesdk.vscore_impl.component.multicamera.linkedroom.util;

import X.C262810ABo;
import X.C941030aUE;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes34.dex */
public interface VSCameraApi {
    @GET("/webcast/show/episode/camera_infos/")
    Observable<C941030aUE<C262810ABo>> getCameraInfo(@Query("episode_id") long j, @Query("room_id") long j2);
}
