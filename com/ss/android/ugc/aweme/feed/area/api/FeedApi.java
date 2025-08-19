package com.ss.android.ugc.aweme.feed.area.api;

import X.C288390BBy;
import X.C925300a4r;
import com.bytedance.android.live.base.model.feed.FeedExtra;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.http.Header;
import com.bytedance.retrofit2.http.Url;
import io.reactivex.Observable;
import java.util.Map;
import retrofit2.http.GET;
import retrofit2.http.Query;
import retrofit2.http.QueryMap;

/* loaded from: classes16.dex */
public interface FeedApi {
    public static final C925300a4r LIZ = C925300a4r.LIZ;

    @GET("/webcast/feed/")
    Observable<C288390BBy<FeedItem, FeedExtra>> feed(@Query("need_map") long j, @Query("source_key") String str, @Query("action_type") String str2, @Query("relevant_category") int i, @Query("related_gid") long j2, @Query("enter_source") String str3);

    @GET
    Observable<C288390BBy<FeedItem, FeedExtra>> feed(@Url String str, @Query("max_time") long j, @Query("need_map") int i, @Query("enter_source") String str2, @Query("action_type") String str3, @Query("is_draw") int i2);

    @GET("/webcast/feed/")
    Call<C288390BBy<FeedItem, FeedExtra>> feedDonation(@Query("need_map") long j, @Query("source_key") String str, @Query("enter_source") String str2, @Query("content_type") int i);

    @GET("/webcast/feed/")
    Observable<C288390BBy<FeedItem, FeedExtra>> skyLightFeed(@Query("need_map") long j, @Query("source_key") String str, @Query("action_type") String str2, @Query("enter_source") String str3, @Query("is_draw") int i);

    @GET("/webcast/feed/")
    Observable<C288390BBy<FeedItem, FeedExtra>> xTabFeed(@Query("max_time") long j, @Query("is_draw") int i, @Query("draw_room_id") long j2, @Query("draw_room_owner_id") String str, @Query("enter_source") String str2, @Query("need_map") int i2, @Query("source_key") String str3, @Query("action_type") String str4, @Query("show_type") int i3, @Query("similar_anchor_id") long j3, @Query("similar_room_id") long j4, @Query("content_category") int i4, @Query("is_landscape") boolean z, @Query("tab_id") int i5, @QueryMap Map<String, String> map, @Header("W-Ab-Cut-key") String str5);
}
