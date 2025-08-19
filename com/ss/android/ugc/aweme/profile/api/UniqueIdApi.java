package com.ss.android.ugc.aweme.profile.api;

import X.C19400810oV;
import com.ss.android.ugc.aweme.profile.guide.UniqueIdPage;
import io.reactivex.Single;
import retrofit2.http.GET;

/* loaded from: classes33.dex */
public interface UniqueIdApi {
    public static final C19400810oV LIZ = C19400810oV.LIZ;

    @GET("/aweme/v1/uniqueid/recommend/")
    Single<UniqueIdPage> getRecommendUniqueId();
}
