package com.bytedance.android.livesdk.verify;

import X.C941030aUE;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.scene.Scene;
import io.reactivex.Observable;

/* loaded from: classes52.dex */
public interface TicketSubmitApi {
    @POST("/webcast/passport/ticket/submit/")
    Observable<C941030aUE<Object>> submitTicket(@Query(Scene.SCENE_SERVICE) long j, @Query("ticket") String str);
}
