package com.ss.android.ugc.aweme.interaction.browserecord.model;

import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.interaction.api.browserecord.model.BrowseListResponse;
import io.reactivex.Observable;

/* loaded from: classes21.dex */
public interface BrowseRecordApi {
    @GET("/aweme/v1/familiar/video/visitor/list/")
    Observable<BrowseListResponse> getBrowseListResponse(@Query("aweme_id") String str, @Query("count") int i, @Query("address_book_access") int i2, @Query("max_cursor") long j, @Query("min_cursor") long j2, @Query("insert_uids") String str2, @Query(Scene.SCENE_SERVICE) int i3, @Query("client_visitor_cnt") long j3, @Query("play_count") long j4, @Query("priority_follower") boolean z, @Query("cached_visitors") String str3, @Query("need_cold_start_count") boolean z2, @Query("ignore_common_agreement") boolean z3, @Query("cf_item_type") Integer num, @Query("need_favorite") Integer num2, @Query("favorite_time") Long l, @Query("after_settings_change") Boolean bool);
}
