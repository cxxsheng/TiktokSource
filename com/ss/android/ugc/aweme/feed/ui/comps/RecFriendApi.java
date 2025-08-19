package com.ss.android.ugc.aweme.feed.ui.comps;

import com.bytedance.retrofit2.http.Query;
import com.ss.android.ugc.aweme.profile.model.NewUserCount;
import io.reactivex.Observable;
import retrofit2.http.GET;

/* loaded from: classes13.dex */
public interface RecFriendApi {
    @GET("/aweme/v2/new/recommend/user/count/")
    Observable<NewUserCount> getCount(@Query("source") int i);
}
