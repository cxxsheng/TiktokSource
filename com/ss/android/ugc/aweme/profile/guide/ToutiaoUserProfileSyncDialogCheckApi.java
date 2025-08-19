package com.ss.android.ugc.aweme.profile.guide;

import X.C1019100cW9;
import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes17.dex */
public interface ToutiaoUserProfileSyncDialogCheckApi {
    public static final C1019100cW9 LIZ = C1019100cW9.LIZ;

    @GET("/user/check/show_tips/sync_profile/")
    Observable<String> needToShowSyncDialog(@Query("dst_account_group_id") int i);
}
