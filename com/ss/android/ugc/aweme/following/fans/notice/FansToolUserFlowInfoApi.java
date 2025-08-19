package com.ss.android.ugc.aweme.following.fans.notice;

import X.C1301960jsN;
import X.C345701Fs;
import io.reactivex.Observable;
import retrofit2.http.GET;

/* loaded from: classes22.dex */
public interface FansToolUserFlowInfoApi {
    public static final C1301960jsN LIZ = C1301960jsN.LIZ;

    @GET("/aweme/v1/fans/tool/user/flow/info/")
    Observable<C345701Fs> fetch();
}
