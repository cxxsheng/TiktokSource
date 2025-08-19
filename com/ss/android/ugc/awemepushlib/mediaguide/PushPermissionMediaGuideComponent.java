package com.ss.android.ugc.awemepushlib.mediaguide;

import X.C0HDD;
import X.C15L3;
import X.C1690660tzJ;
import X.InterfaceC1659530tB6;
import Y.AConsumerS129S0100000_42;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class PushPermissionMediaGuideComponent extends AbsFeedComponent {
    public Disposable j;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "PushPermissionMediaGuideComponent";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PushPermissionMediaGuideComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handlePauseP(C1690660tzJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.handlePauseP(params);
        if (this.j == null && C15L3.LIZ() && !C0HDD.LIZJ(this.a.getContextP())) {
            CrashlyticsWrapper.log(4, "PushPermissionMediaGuide", "registerObserver");
            this.j = AppMonitor.INSTANCE.getAppEnterBackgroundOb().subscribe(new AConsumerS129S0100000_42((Function1) new ALambdaS926S0100000_42(this, 554), 107));
        }
    }
}
