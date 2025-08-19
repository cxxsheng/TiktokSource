package com.bytedance.android.livesdk.skin;

import X.C1437930nPg;
import X.C941030aUE;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Header;
import io.reactivex.Observable;

/* loaded from: classes52.dex */
public interface SkinApi {
    @GET("/webcast/room/activity_skin/")
    Observable<C941030aUE<C1437930nPg>> fetchSkinList(@Header("x-tt-request-tag") String str);
}
