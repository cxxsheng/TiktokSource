package com.ss.android.ugc.aweme.following.repository;

import X.C411080FxP;
import com.ss.android.ugc.aweme.following.model.FollowWidgetUpdateResponse;
import io.reactivex.Observable;
import java.util.Map;
import retrofit2.http.GET;
import retrofit2.http.QueryMap;

/* loaded from: classes2.dex */
public interface FollowWidgetUpdateApi {
    public static final C411080FxP LIZ = C411080FxP.LIZ;

    @GET("/aweme/v1/user/following/widget/update/info/")
    Observable<FollowWidgetUpdateResponse> getFollowWidgetUpdate(@QueryMap Map<String, String> map);
}
