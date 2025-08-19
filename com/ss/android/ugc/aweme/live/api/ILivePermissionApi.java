package com.ss.android.ugc.aweme.live.api;

import X.C2322311FoY;
import bolts.Task;
import com.bytedance.retrofit2.http.GET;
import io.reactivex.Observable;

/* loaded from: classes47.dex */
public interface ILivePermissionApi {
    @GET("/webcast/room/podcast/")
    Observable<C2322311FoY> getLivePodCast();

    @GET("/webcast/room/podcast/")
    Task<C2322311FoY> getLivePodCastByTask();

    @GET("/aweme/v1/live/podcast/")
    Observable<Object> getOldLivePodCast();
}
