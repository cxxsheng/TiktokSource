package com.ss.android.ugc.aweme.feed.widget.bottomsearch.broadcastanchor;

import X.C917040ZrX;
import com.bytedance.android.livesdkapi.depend.model.live.PreviewLiveAnchorPointData;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.ss.android.ugc.aweme.live.response.Response;
import io.reactivex.Observable;

/* loaded from: classes16.dex */
public interface PreviewLiveAnchorPointApi {
    public static final C917040ZrX LIZ = C917040ZrX.LIZ;

    @GET("/webcast/anchor/feed_live_idea/info/")
    Observable<Response<PreviewLiveAnchorPointData>> fetchAnchorPointCardData(@Query("room_id") long j);
}
