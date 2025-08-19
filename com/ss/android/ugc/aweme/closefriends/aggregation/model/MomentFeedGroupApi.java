package com.ss.android.ugc.aweme.closefriends.aggregation.model;

import X.C410730Fwq;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes2.dex */
public interface MomentFeedGroupApi {
    public static final C410730Fwq LIZ = C410730Fwq.LIZ;

    @GET("/aweme/v1/cf/feed/group/")
    Observable<com.ss.android.ugc.aweme.closefriends.feed.service.MomentFeedResponse> getCfFeedGroup(@Query("to_uid") Long l, @Query("to_sec_uid") String str, @Query("direct") Integer num, @Query("aweme_id") Long l2, @Query("enter_from") Integer num2, @Query("item_id_list") String str2);
}
