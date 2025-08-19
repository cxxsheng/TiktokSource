package com.ss.android.ugc.aweme.face2face.v2;

import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.QueryMap;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import java.util.Map;
import kotlin.coroutines.Continuation;

/* loaded from: classes45.dex */
public interface FavoriteListApi {
    @GET("/aweme/v1/aweme/favorite/")
    Object fetchFavoriteList(@QueryMap Map<String, String> map, Continuation<? super FeedItemList> continuation);
}
