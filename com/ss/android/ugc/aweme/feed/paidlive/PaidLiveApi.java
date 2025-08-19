package com.ss.android.ugc.aweme.feed.paidlive;

import X.C941030aUE;
import com.bytedance.android.livesdkapi.depend.model.live.pay.TicketBriefData;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes34.dex */
public interface PaidLiveApi {
    @GET("/webcast/room/ticket_brief_info/")
    Observable<C941030aUE<TicketBriefData>> getTicketBriefInfo(@Query("room_id") long j, @Query("ticket_id") long j2, @Query("ticket_scene") long j3);
}
