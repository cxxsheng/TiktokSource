package com.ss.android.ugc.aweme.innerpush.manager.backoff.model;

import com.ss.android.ugc.aweme.innerpush.manager.backoff.interceptor.IInterceptor;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class LaunchEngine {
    public final InterceptStatus interceptStatus;
    public final List<IInterceptor> interceptorList;

    public final InterceptStatus getInterceptStatus() {
        return this.interceptStatus;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LaunchEngine(List<? extends IInterceptor> interceptorList) {
        Intrinsics.checkNotNullParameter(interceptorList, "interceptorList");
        this.interceptorList = interceptorList;
        this.interceptStatus = new InterceptStatus(false);
    }

    public final void next(int i) {
        if (i >= this.interceptorList.size()) {
            return;
        }
        this.interceptorList.get(i).launch(this, i);
    }
}
