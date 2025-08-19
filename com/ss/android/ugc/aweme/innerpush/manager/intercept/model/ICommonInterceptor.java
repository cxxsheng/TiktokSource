package com.ss.android.ugc.aweme.innerpush.manager.intercept.model;

import com.ss.android.ugc.aweme.innerpush.api.handler.IInnerPushHandler;
import com.ss.android.ugc.aweme.innerpush.api.model.CheckResult;
import com.ss.android.ugc.aweme.innerpush.api.request.InnerPushRequest;

/* loaded from: classes44.dex */
public interface ICommonInterceptor {
    CheckResult launch(CommonLaunchEngine commonLaunchEngine, int i, InnerPushRequest innerPushRequest, IInnerPushHandler iInnerPushHandler);
}
