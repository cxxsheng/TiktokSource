package com.ss.android.ugc.aweme.minigame_impl.merge.feed.component;

import X.C1677420tdx;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Header;
import io.reactivex.Observable;

/* loaded from: classes28.dex */
public interface MglFeedCardApi {
    public static final C1677420tdx LIZ = C1677420tdx.LIZ;

    @GET("/mgplatform/api/apps/feed/check_feed_target_user")
    Observable<MglFeedCardTargetUserResp> queryMglFeedCardTargetUser(@Header("Rpc-Persist-Lane-P-Aid") String str, @Header("Rpc-Persist-Lane-P-Did") String str2, @Header("x-tma-host-sessionid") String str3);
}
