package com.ss.android.ugc.aweme.xtab.newtab.api;

import X.C928810aAW;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Header;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.QueryMap;
import com.ss.android.ugc.aweme.xtab.newtab.response.FeedFollowUpVisitResponse;
import com.ss.android.ugc.aweme.xtab.newtab.response.LiveTabFeedChannelResponse;
import java.util.Map;
import retrofit2.http.Query;

/* loaded from: classes16.dex */
public interface LiveTabFeedChannelApi {
    public static final C928810aAW LIZ = C928810aAW.LIZ;

    @POST("/webcast/feed/live_tab/")
    Call<LiveTabFeedChannelResponse> getFullScreenFeed(@Query("max_time") long j, @Query("is_draw") int i, @Query("draw_room_id") long j2, @Query("draw_room_owner_id") long j3, @Query("enter_source") String str, @Query("need_map") int i2, @Query("source_key") String str2, @Query("action_type") String str3, @Query("show_type") int i3, @Query("similar_anchor_id") long j4, @Query("similar_room_id") long j5, @Query("content_category") int i4, @Query("is_landscape") boolean z, @Query("tab_id") int i5, @QueryMap Map<String, String> map, @Body Map<String, String> map2, @Header("W-Ab-Cut-key") String str4, @Query("load_tab_preview") boolean z2);

    @GET("/webcast/feed/follow_up_visit/")
    Call<FeedFollowUpVisitResponse> getRevisitStartLiveInfo();
}
