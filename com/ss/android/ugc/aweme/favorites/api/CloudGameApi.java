package com.ss.android.ugc.aweme.favorites.api;

import X.C1024820cfN;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.aweme.profile.model.CloudGameListCollectionResponse;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes17.dex */
public interface CloudGameApi {
    public static final C1024820cfN LIZ = C1024820cfN.LIZ;

    @GET("/aweme/v1/cloudgame/listcollection/")
    ListenableFuture<CloudGameListCollectionResponse> fetchCloudGameCollect(@Query("user_id") String str, @Query("sec_user_id") String str2, @Query("cursor") long j, @Query("count") int i);
}
