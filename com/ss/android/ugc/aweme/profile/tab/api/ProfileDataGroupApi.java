package com.ss.android.ugc.aweme.profile.tab.api;

import X.C367701Oe;
import com.bytedance.retrofit2.http.Header;
import kotlin.coroutines.Continuation;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes2.dex */
public interface ProfileDataGroupApi {
    @GET("/aweme/v1/profile/data/group/")
    Object getProfileGroupData(@Header("x-tt-request-tag") String str, @Query("biz_ids") String str2, @Query("user_id") String str3, Continuation<? super C367701Oe> continuation);
}
