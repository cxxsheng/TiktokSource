package com.ss.android.ugc.aweme.innerpush.manager.intercept.model;

import com.ss.android.ugc.aweme.innerpush.api.handler.IInnerPushHandler;
import com.ss.android.ugc.aweme.innerpush.api.model.CheckResult;
import com.ss.android.ugc.aweme.innerpush.api.request.InnerPushRequest;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public abstract class AbsCommonInterceptor implements ICommonInterceptor {
    public abstract CheckResult check(InnerPushRequest innerPushRequest, IInnerPushHandler iInnerPushHandler);

    @Override // com.ss.android.ugc.aweme.innerpush.manager.intercept.model.ICommonInterceptor
    public CheckResult launch(CommonLaunchEngine launchEngine, int i, InnerPushRequest innerPushRequest, IInnerPushHandler handler) {
        Intrinsics.checkNotNullParameter(launchEngine, "launchEngine");
        Intrinsics.checkNotNullParameter(innerPushRequest, "innerPushRequest");
        Intrinsics.checkNotNullParameter(handler, "handler");
        CheckResult checkResultCheck = check(innerPushRequest, handler);
        if (checkResultCheck.getPass()) {
            return launchEngine.next(i + 1, innerPushRequest, handler);
        }
        return checkResultCheck;
    }
}
