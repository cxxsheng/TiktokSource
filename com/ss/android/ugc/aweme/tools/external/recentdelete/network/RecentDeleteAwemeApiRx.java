package com.ss.android.ugc.aweme.tools.external.recentdelete.network;

import X.C504350JjS;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes54.dex */
public interface RecentDeleteAwemeApiRx {
    public static final C504350JjS LIZ = C504350JjS.LIZ;

    @GET("/aweme/v1/aweme/delete/recycle/action/")
    Observable<RecentDeleteActionResponse> queryDeleteRecycleAction(@Query("aweme_id_list") String str, @Query("action") int i);

    @GET("/aweme/v1/aweme/delete/recycle/view/")
    Observable<RecentDeleteAwemeList> queryDeleteRecycleView(@Query("cursor") String str, @Query("count") int i);
}
