package com.ss.android.ugc.aweme.privacy.story.data;

import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public interface IntimacyApi {
    @GET("/aweme/v1/user_status/dont_share_and_relation_list/")
    Object getDontShareAndRelationList(@Query("aweme_id") String str, Continuation<? super DontShareAndRelationListModel> continuation);
}
