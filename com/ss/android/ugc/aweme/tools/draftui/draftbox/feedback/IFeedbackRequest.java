package com.ss.android.ugc.aweme.tools.draftui.draftbox.feedback;

import X.C01OT;
import kotlin.coroutines.Continuation;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes2.dex */
public interface IFeedbackRequest {
    @GET("/aweme/v1/draft_box/feedback/url/")
    Object getFeedbackUrl(@Query("draft_info") String str, Continuation<? super C01OT> continuation);
}
