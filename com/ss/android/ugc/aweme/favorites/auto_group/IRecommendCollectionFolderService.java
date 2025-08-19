package com.ss.android.ugc.aweme.favorites.auto_group;

import com.ss.android.ugc.aweme.collection.collectfolder.RecommendCollectionFolderResponse;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes13.dex */
public interface IRecommendCollectionFolderService {
    @GET("/aweme/v1/collects/recommend/")
    Observable<RecommendCollectionFolderResponse> getRecommendCollectionFolder(@Query("user_id") String str, @Query("source") int i, @Query(MiPushMessage.KEY_EXTRA) String str2);
}
