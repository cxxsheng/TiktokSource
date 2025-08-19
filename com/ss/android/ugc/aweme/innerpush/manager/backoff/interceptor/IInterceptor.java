package com.ss.android.ugc.aweme.innerpush.manager.backoff.interceptor;

import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushExitCheckInfo;
import com.ss.android.ugc.aweme.innerpush.api.request.InnerPushRequest;
import com.ss.android.ugc.aweme.innerpush.manager.backoff.model.LaunchEngine;

/* loaded from: classes44.dex */
public interface IInterceptor {
    InnerPushExitCheckInfo exitInfo(InnerPushRequest innerPushRequest);

    void injectRequest(InnerPushRequest innerPushRequest);

    void launch(LaunchEngine launchEngine, int i);
}
