package com.ss.android.ugc.flow.impl.auth;

import X.C1184304dS;
import X.C383501Ug;
import X.C422501ds;
import kotlin.coroutines.Continuation;
import retrofit2.http.Body;
import retrofit2.http.POST;

/* loaded from: classes45.dex */
public interface FlowAuthApi {
    @POST("/alice/user/act_heartbeat")
    Object accessTokenHeartBeat(Continuation<? super C383501Ug<Object>> continuation);

    @POST("/alice/user/auth_success_report")
    Object authSuccessReport(@Body C422501ds c422501ds, Continuation<? super C383501Ug<Object>> continuation);

    @POST("/alice/user/aweme_silent_auth")
    Object flowSilentAuth(@Body SilentAuthRequest silentAuthRequest, Continuation<? super C383501Ug<SilentAuthData>> continuation);

    @POST("/alice/user/ban_appeal")
    Object userBanAppeal(@Body C1184304dS c1184304dS, Continuation<? super C383501Ug<Object>> continuation);
}
