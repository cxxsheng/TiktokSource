package com.ss.android.ugc.aweme.teen.search.api;

import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.ss.android.ugc.aweme.teen.search.general.model.TeenSearchGeneralResponse;
import com.ss.android.ugc.aweme.teen.search.general.model.TeenSearchSugWordResponse;
import com.ss.android.ugc.aweme.teen.search.model.TeenSearchAlbumResponse;
import com.ss.android.ugc.aweme.teen.search.model.TeenSearchGuessWordResponseExperimentalGroup;
import com.ss.android.ugc.aweme.teen.search.model.TeenSearchMix;
import com.ss.android.ugc.aweme.teen.search.model.TeenSearchUserResponse;
import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TeenSearchApi {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(632));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(633));
    public static final String LIZJ = "douyin_search";

    public interface ITeenSearchApi {
        @GET("/aweme/v1/minor/ky_teen/search/suggest_words/")
        Observable<TeenSearchGuessWordResponseExperimentalGroup> requestGuessWordWithItemIds(@Query("item_ids") String str);

        @GET("/aweme/v1/minor/album/search/")
        Observable<TeenSearchAlbumResponse> requestSearchAlbumList(@Query("query") String str, @Query("offset") int i, @Query("count") int i2, @Query("search_id") String str2, @Query("is_first_refresh") int i3);

        @GET("/aweme/v1/minor/search/general/")
        Observable<TeenSearchGeneralResponse> requestSearchGeneralList(@Query("keyword") String str, @Query("cursor") int i, @Query("count") int i2, @Query("search_id") String str2, @Query("search_video_type") Integer num, @Query("search_type") Integer num2, @Query("search_duration") Double d, @Query("is_first_refresh") int i3);

        @GET("/aweme/v1/minor/ky_teen/search/sug/")
        Observable<TeenSearchSugWordResponse> requestSearchSugWordList(@Query("keyword") String str);

        @GET("/aweme/v1/minor/ky_teen/search/author_list/")
        Observable<TeenSearchUserResponse> requestSearchUserList(@Query("keyword") String str, @Query("offset") int i, @Query("count") int i2, @Query("search_id") String str2, @Query("search_source") String str3, @Query("query_correct_type") int i3, @Query("search_channel") String str4, @Query("search_scene") String str5, @Query("is_first_refresh") int i4);

        @GET("/aweme/v1/minor/ky_teen/search/item_list/")
        Observable<TeenSearchMix> requestSearchVideoList(@Query("keyword") String str, @Query("offset") long j, @Query("count") int i, @Query("source") String str2, @Query("from_user") String str3, @Query("search_source") String str4, @Query("is_pull_refresh") int i2, @Query("hot_search") int i3, @Query("search_id") String str5, @Query("query_correct_type") int i4, @Query("is_filter_search") int i5, @Query("sort_type") int i6, @Query("publish_time") int i7, @Query("enter_from") String str6, @Query("backtrace") String str7, @Query("user_avatar_shrink") String str8, @Query("video_cover_shrink") String str9, @Query("is_first_refresh") int i8);
    }

    public static ITeenSearchApi LIZ() {
        Object value = LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ITeenSearchApi) value;
    }
}
