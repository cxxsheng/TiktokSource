package com.tt.miniapphost.ad.splash;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.tt.miniapp.report.pagetimeline.PageTimeline;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class PageTimeLineReporter {
    public final BdpAppContext appContext;
    public long requestTimeMillis;
    public long showTimeMillis;

    public final BdpAppContext getAppContext() {
        return this.appContext;
    }

    public final void request() {
        this.requestTimeMillis = System.currentTimeMillis();
    }

    public final void show() {
        this.showTimeMillis = System.currentTimeMillis();
    }

    public PageTimeLineReporter(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.appContext = appContext;
    }

    public final void reportOrError(String str) {
        ((PageTimeline) this.appContext.getService(PageTimeline.class)).splashAdResult(this.requestTimeMillis, this.showTimeMillis, str);
    }
}
