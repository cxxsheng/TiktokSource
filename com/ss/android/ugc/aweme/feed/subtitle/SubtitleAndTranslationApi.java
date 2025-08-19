package com.ss.android.ugc.aweme.feed.subtitle;

import X.C1671070tTi;
import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* loaded from: classes28.dex */
public interface SubtitleAndTranslationApi {
    public static final C1671070tTi LIZ = C1671070tTi.LIZ;

    @GET("/aweme/v2/play_control/cla/subtitles/")
    Observable<SubtitleAndTranslationResponse> realTimeTranslate(@Query("aweme_id") String str, @Query("target_language_id") int i);

    @POST("/aweme/v2/play_control/cla/language/setup/")
    Observable<SubtitleAndTranslationResponse> switchLanguage(@Query("target_language_id") int i);
}
