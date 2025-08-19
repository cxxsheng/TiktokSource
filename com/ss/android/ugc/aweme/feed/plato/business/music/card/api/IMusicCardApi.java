package com.ss.android.ugc.aweme.feed.plato.business.music.card.api;

import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes13.dex */
public interface IMusicCardApi {
    @GET("/aweme/v1/music/music_card/info/")
    Observable<MusicCardDataResponse> musicCardData(@Query("aweme_id") String str);
}
