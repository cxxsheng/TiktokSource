package com.ss.android.ugc.aweme.privacy;

import X.C1316360kFb;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes22.dex */
public interface CloseFriendsCountApi {
    public static final C1316360kFb LIZ = C1316360kFb.LIZ;

    @GET("/aweme/v1/cf/count/")
    Observable<CloseFriendsCountModel> getCloseFriendsCount(@Query("aweme_id") String str);
}
