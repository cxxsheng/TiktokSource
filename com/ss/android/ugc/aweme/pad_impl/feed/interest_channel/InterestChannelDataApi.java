package com.ss.android.ugc.aweme.pad_impl.feed.interest_channel;

import X.C02M4;
import com.bytedance.retrofit2.http.GET;
import kotlin.coroutines.Continuation;
import retrofit2.http.Query;

/* loaded from: classes.dex */
public interface InterestChannelDataApi {
    public static final C02M4 LIZ = C02M4.LIZ;

    @GET("/aweme/v2/pad/interest/feed/")
    Object getAwemeList(@Query("tag_id") int i, @Query("count") int i2, Continuation<? super PadInterestFeedResponse> continuation);

    @GET("/aweme/v1/pad/interest/tag/")
    Object getTags(Continuation<? super PadInterestTagResponse> continuation);
}
