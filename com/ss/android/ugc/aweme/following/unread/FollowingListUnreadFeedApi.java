package com.ss.android.ugc.aweme.following.unread;

import X.C1327090kWu;
import X.C438101gO;
import java.util.Map;
import kotlinx.coroutines.Deferred;
import retrofit2.http.GET;
import retrofit2.http.QueryMap;

/* loaded from: classes22.dex */
public interface FollowingListUnreadFeedApi {
    public static final C1327090kWu LIZ = C1327090kWu.LIZ;

    @GET("/aweme/v1/following/item/list/")
    Deferred<C438101gO> fetchAsync(@QueryMap Map<String, String> map);
}
