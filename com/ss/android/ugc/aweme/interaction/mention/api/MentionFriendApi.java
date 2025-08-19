package com.ss.android.ugc.aweme.interaction.mention.api;

import X.C2244151Clm;
import Y.AFunctionS7S1100100_48;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.friends.model.SugFriendsResponse;
import com.ss.android.ugc.aweme.friends.model.SummonFriendItem;
import com.ss.android.ugc.aweme.friends.model.SummonFriendList;
import com.ss.android.ugc.aweme.services.RetrofitService;
import io.reactivex.Observable;
import java.util.List;

/* loaded from: classes44.dex */
public final class MentionFriendApi {
    public static final SugFriendsService LIZ = (SugFriendsService) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(CommonConstants.LIZIZ).create(SugFriendsService.class);

    public interface SugFriendsService {
        @GET("/api/suggest_words/?business_id=30074&search_scene=co_publish&pd=aweme_at_user&category_name=aweme_at_user&word_sources=aweme_at_user")
        Observable<SugFriendsResponse> searchSugFriendsForCocreate(@Query("query") String str, @Query("penetrate_params") String str2, @Query("count") long j);

        @GET("/api/suggest_words/?pd=aweme_at_user&category_name=aweme_at_user&word_sources=aweme_at_user")
        Observable<SugFriendsResponse> searchSugFriendsForComment(@Query("query") String str, @Query("penetrate_params") String str2, @Query("business_id") String str3, @Query("count") long j);

        @GET("/api/suggest_words/?business_id=30054&pd=aweme_publish_at_user&category_name=aweme_publish_at_user&word_sources=aweme_publish_at_user")
        Call<SugFriendsResponse> searchSugFriendsForPublish(@Query("query") String str, @Query("penetrate_params") String str2, @Query("count") long j);

        @GET("/api/suggest_words/?business_id=30054&pd=aweme_publish_at_user&category_name=aweme_publish_at_user&word_sources=aweme_publish_at_user")
        Observable<SugFriendsResponse> searchSugFriendsForPublishRx(@Query("query") String str, @Query("penetrate_params") String str2, @Query("count") long j);
    }

    public static Observable LIZ(String str, SummonFriendList summonFriendList, String str2) {
        List<SummonFriendItem> items;
        if (summonFriendList == null) {
            items = null;
        } else {
            items = summonFriendList.getItems();
        }
        return LIZ.searchSugFriendsForComment(str, C2244151Clm.LIZJ(items), str2, 20L).map(new AFunctionS7S1100100_48(summonFriendList, str, 1));
    }
}
