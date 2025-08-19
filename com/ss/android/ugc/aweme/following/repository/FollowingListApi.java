package com.ss.android.ugc.aweme.following.repository;

import X.C194800113b;
import com.ss.android.ugc.aweme.following.model.FollowingItemList;
import io.reactivex.Observable;
import java.util.Map;
import retrofit2.http.GET;
import retrofit2.http.QueryMap;

/* loaded from: classes33.dex */
public interface FollowingListApi {
    public static final C194800113b LIZ = C194800113b.LIZ;

    @GET("/aweme/v1/user/following/list/")
    Observable<FollowingItemList> queryFollowingList(@QueryMap Map<String, String> map);
}
