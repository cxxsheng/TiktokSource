package com.ss.android.ugc.aweme.live.share;

import X.C925510a5C;
import com.ss.android.ugc.aweme.live.model.LiveShareTicketResponse;
import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes16.dex */
public interface LiveShareTicketApi {
    public static final C925510a5C LIZ = C925510a5C.LIZ;

    @GET("/api/webcast/ticket/generate/")
    Observable<LiveShareTicketResponse> getTicketParams(@Query("stage_id") long j, @Query("appointment_id") long j2);
}
