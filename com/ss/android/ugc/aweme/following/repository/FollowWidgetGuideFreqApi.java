package com.ss.android.ugc.aweme.following.repository;

import X.C19471710zw;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.profile.presenter.FollowWidgetGuideFreqResponse;
import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes33.dex */
public interface FollowWidgetGuideFreqApi {
    public static final C19471710zw LIZ = C19471710zw.LIZ;

    @GET("/yumme/v2/diversion/check/freq_control/")
    Observable<FollowWidgetGuideFreqResponse> getFollowWidgetGuideFreq(@Query(Scene.SCENE_SERVICE) String str);
}
