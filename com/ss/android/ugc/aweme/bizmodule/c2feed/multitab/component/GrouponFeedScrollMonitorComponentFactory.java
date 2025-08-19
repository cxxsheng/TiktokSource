package com.ss.android.ugc.aweme.bizmodule.c2feed.multitab.component;

import X.AbstractC982700bZR;
import X.C982690bZQ;
import X.C983200baF;
import X.InterfaceC984800bcp;
import com.ss.android.ugc.aweme.bizmodule.c2feed.multitab.component.root.IGrouponFeedComponentFactory;
import com.ss.android.ugc.aweme.o.c2feed.core.C2Feed;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class GrouponFeedScrollMonitorComponentFactory implements IGrouponFeedComponentFactory {
    public static GrouponFeedScrollMonitorComponentFactory LIZJ() {
        return new GrouponFeedScrollMonitorComponentFactory();
    }

    @Override // com.ss.android.ugc.aweme.bizmodule.c2feed.multitab.component.root.IGrouponFeedComponentFactory
    public final String getId() {
        return "GrouponFeedScrollMonitorComponent";
    }

    @Override // com.ss.android.ugc.aweme.bizmodule.c2feed.multitab.component.root.IGrouponFeedComponentFactory
    public final int priority() {
        return C983200baF.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.bizmodule.c2feed.multitab.component.root.IGrouponFeedComponentFactory
    public final boolean LIZIZ(C982690bZQ feedContext) {
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        return true;
    }

    @Override // com.ss.android.ugc.aweme.bizmodule.c2feed.multitab.component.root.IGrouponFeedComponentFactory
    public final InterfaceC984800bcp LIZ(final C982690bZQ feedContext) {
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        return new AbstractC982700bZR(feedContext) { // from class: X.0bXu
            public C981710bXq j;

            @Override // X.AbstractC982700bZR, X.InterfaceC984800bcp
            public final void onDestroy() {
                C981710bXq c981710bXq = this.j;
                if (c981710bXq != null) {
                    c981710bXq.a.LJJ(c981710bXq);
                }
            }

            @Override // X.AbstractC982700bZR, X.InterfaceC984800bcp
            public final void LJJJJLL() {
                C981710bXq c981710bXq;
                C2Feed c2Feed = this.a.LJIILJJIL;
                if (c2Feed != null) {
                    c981710bXq = new C981710bXq(this.f, c2Feed);
                } else {
                    c981710bXq = null;
                }
                this.j = c981710bXq;
                if (c981710bXq != null) {
                    c981710bXq.LLJJIJIL();
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(feedContext);
                Intrinsics.checkNotNullParameter(feedContext, "feedContext");
            }
        };
    }
}
