package com.ss.android.ugc.aweme.profile.api;

import X.C1384370m1I;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.ss.android.ugc.aweme.profile.model.BannedToastModel;
import io.reactivex.Observable;

/* loaded from: classes24.dex */
public interface SecondaryBannedApi {
    public static final C1384370m1I LIZ = C1384370m1I.LIZ;

    @GET("https://rc.snssdk.com/punish/toast_info")
    Observable<BannedToastModel> getBannedToastInfo(@Query("uid") String str, @Query("sec_uid") String str2);
}
