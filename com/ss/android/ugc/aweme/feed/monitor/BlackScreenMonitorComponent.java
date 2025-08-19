package com.ss.android.ugc.aweme.feed.monitor;

import X.InterfaceC1659530tB6;
import android.os.Handler;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class BlackScreenMonitorComponent extends AbsFeedComponent {
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "BlackScreenMonitorComponent";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BlackScreenMonitorComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        super.onPageSelected(i);
        QmiHandler.removeCallbacks2((Handler) BlackScreenDetector.LIZ.getValue(), BlackScreenDetector.LIZIZ);
    }
}
