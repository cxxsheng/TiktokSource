package com.ss.android.ugc.aweme.choosepopup;

import X.C1336020klJ;
import X.C433260Gs5;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Single;

/* loaded from: classes22.dex */
public interface CapcutApi {
    public static final C1336020klJ LIZ = C1336020klJ.LIZ;

    @GET("https://safe.usergrowth.com.cn/safe")
    Single<C433260Gs5> getVideoCutComplianceInfoObservable(@Query("ChannelName") String str);
}
