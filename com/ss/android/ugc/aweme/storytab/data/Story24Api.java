package com.ss.android.ugc.aweme.storytab.data;

import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.MaxLength;
import com.bytedance.retrofit2.http.QueryMap;
import java.util.Map;
import kotlin.coroutines.Continuation;

/* loaded from: classes17.dex */
public interface Story24Api {
    @GET("/aweme/v1/story/feed/")
    Object getFeeds(@MaxLength int i, @QueryMap Map<String, String> map, Continuation<? super Story24FeedListResp> continuation);
}
