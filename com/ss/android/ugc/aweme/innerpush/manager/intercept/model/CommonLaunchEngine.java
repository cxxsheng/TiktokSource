package com.ss.android.ugc.aweme.innerpush.manager.intercept.model;

import com.ss.android.ugc.aweme.innerpush.api.handler.IInnerPushHandler;
import com.ss.android.ugc.aweme.innerpush.api.model.CheckResult;
import com.ss.android.ugc.aweme.innerpush.api.request.InnerPushRequest;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class CommonLaunchEngine {
    public final List<ICommonInterceptor> interceptors;

    /* JADX WARN: Multi-variable type inference failed */
    public CommonLaunchEngine(List<? extends ICommonInterceptor> interceptors) {
        Intrinsics.checkNotNullParameter(interceptors, "interceptors");
        this.interceptors = interceptors;
    }

    public final CheckResult next(int i, InnerPushRequest innerPushRequest, IInnerPushHandler handler) {
        Intrinsics.checkNotNullParameter(innerPushRequest, "innerPushRequest");
        Intrinsics.checkNotNullParameter(handler, "handler");
        if (i < this.interceptors.size() && i >= 0) {
            return this.interceptors.get(i).launch(this, i, innerPushRequest, handler);
        }
        return new CheckResult(true, "");
    }
}
