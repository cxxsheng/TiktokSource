package com.ss.android.ugc.aweme.shortvideo.recommend.contentunderstand;

import X.AnonymousClass0299;
import X.C534320Kqh;
import io.reactivex.Observable;
import retrofit2.http.Body;
import retrofit2.http.POST;

/* loaded from: classes5.dex */
public interface ContentUnderstandingApiRx {
    public static final C534320Kqh LIZ = C534320Kqh.LIZ;

    @POST("/aweme/v1/recommend/content/understanding/")
    Observable<ContentUnderstandingResponse> getContentUnderstanding(@Body AnonymousClass0299 anonymousClass0299);
}
