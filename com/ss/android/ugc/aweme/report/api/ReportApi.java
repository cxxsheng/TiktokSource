package com.ss.android.ugc.aweme.report.api;

import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.aweme.report.model.Report;

/* loaded from: classes2.dex */
public interface ReportApi {
    @GET("/aweme/v2/community/discipline/vote/")
    ListenableFuture<Report> voteForCommunityDiscipline(@Query("item_id") String str, @Query("vote_type") int i);
}
