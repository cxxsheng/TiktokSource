package com.ss.android.ugc.aweme.following.repository;

import X.C194803113e;
import com.ss.android.ugc.aweme.following.model.FollowerItemList;
import io.reactivex.Observable;
import java.util.Map;
import retrofit2.http.GET;
import retrofit2.http.QueryMap;

/* loaded from: classes33.dex */
public interface FollowerListApi {
    public static final C194803113e LIZ = C194803113e.LIZ;

    @GET("/aweme/v1/user/follower/list/")
    Observable<FollowerItemList> queryFollowerList(@QueryMap Map<String, String> map);
}
