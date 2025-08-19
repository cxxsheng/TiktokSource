package com.bytedance.android.livesdk.official.feed;

import X.C288390BBy;
import com.bytedance.android.live.base.model.feed.FeedExtra;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.retrofit2.http.GET;
import io.reactivex.Observable;

/* loaded from: classes52.dex */
public interface DLiveApi {
    @GET("webcast/d/recommend_live/")
    Observable<C288390BBy<Room, FeedExtra>> feed();
}
