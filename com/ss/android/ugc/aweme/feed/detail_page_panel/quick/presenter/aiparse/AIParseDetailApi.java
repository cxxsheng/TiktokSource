package com.ss.android.ugc.aweme.feed.detail_page_panel.quick.presenter.aiparse;

import X.C1225120hsR;
import io.reactivex.Observable;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* loaded from: classes20.dex */
public interface AIParseDetailApi {
    public static final C1225120hsR LIZ = C1225120hsR.LIZ;

    @POST("/aweme/v1/search/general_abstract/panel_detail")
    Observable<AIParseDetailResponse> getPanelDetail(@Query("aweme_id") String str, @Query("author_id") String str2, @Query("video_duration") int i, @Query("vlm_config") String str3);
}
