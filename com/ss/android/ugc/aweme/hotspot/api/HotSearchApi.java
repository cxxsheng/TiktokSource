package com.ss.android.ugc.aweme.hotspot.api;

import X.C1320410kM8;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.retrofit2.http.QueryMap;
import com.bytedance.retrofit2.http.Url;
import com.ss.android.ugc.aweme.discover.model.HotSearchListResponse;
import com.ss.android.ugc.aweme.discover.model.SearchTimeLineResponse;
import com.ss.android.ugc.aweme.hotspot.hotsearch.model.HotSearchStruct;
import io.reactivex.Observable;
import java.util.Map;

/* loaded from: classes22.dex */
public interface HotSearchApi {
    public static final C1320410kM8 LIZ = C1320410kM8.LIZ;

    @GET
    Observable<HotSearchStruct> getHotSearchApi(@Url String str, @QueryMap Map<String, String> map);

    @GET("/aweme/v1/hot/search/list/")
    Observable<HotSearchListResponse> getHotSearchList(@Query("detail_list") Integer num, @Query("source") Integer num2, @Query("current_word") String str, @Query("words_in_panel") String str2, @Query("trend_entry_word") String str3, @Query("board_type") int i, @Query("board_sub_type") String str4, @Query("need_board_tab") boolean z, @Query("hotlist_param") String str5, @Query("sentence_id") String str6, @Query("is_pinned_top") int i2);

    @GET
    Observable<String> getHotSearchStringApi(@Url String str, @QueryMap Map<String, String> map);

    @GET("/aweme/v1/hotspot/timeline/")
    Observable<SearchTimeLineResponse> getSearchTimeLineList(@Query("id") long j, @Query("count") int i, @Query("offset") int i2);
}
