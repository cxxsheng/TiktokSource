package com.ss.android.ugc.aweme.profile.widget.api;

import X.C1113620eyb;
import com.bytedance.retrofit2.http.Query;
import com.ss.android.ugc.aweme.profile.widget.model.ProfileCollectWidgetResponse;
import io.reactivex.Observable;
import retrofit2.http.GET;

/* loaded from: classes19.dex */
public interface ProfileCollectWidgetApi {
    public static final C1113620eyb LIZ = C1113620eyb.LIZ;

    @GET("/aweme/v1/profile_widget/detail/")
    Observable<ProfileCollectWidgetResponse> getCollectWidgetData(@Query("widget_id") int i);
}
