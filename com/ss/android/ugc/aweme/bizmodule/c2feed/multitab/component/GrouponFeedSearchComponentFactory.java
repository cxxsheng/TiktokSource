package com.ss.android.ugc.aweme.bizmodule.c2feed.multitab.component;

import X.AbstractC982700bZR;
import X.C982690bZQ;
import X.C983200baF;
import X.InterfaceC984800bcp;
import Y.ASListenerS1S0110000_23;
import com.bytedance.locallife.aweme.groupon.bizmodule.search.NearbyC2Search;
import com.ss.android.ugc.aweme.bizmodule.c2feed.multitab.component.root.IGrouponFeedComponentFactory;
import com.ss.android.ugc.aweme.o.c2feed.core.C2Feed;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class GrouponFeedSearchComponentFactory implements IGrouponFeedComponentFactory {
    public static GrouponFeedSearchComponentFactory LIZJ() {
        return new GrouponFeedSearchComponentFactory();
    }

    @Override // com.ss.android.ugc.aweme.bizmodule.c2feed.multitab.component.root.IGrouponFeedComponentFactory
    public final String getId() {
        return "GrouponFeedSearchComponent";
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
        return new AbstractC982700bZR(feedContext) { // from class: X.0baD
            public final ASListenerS1S0110000_23 j;

            @Override // X.AbstractC982700bZR, X.InterfaceC984800bcp
            public final void LJJJJLL() {
                C2Feed c2Feed = this.a.LJIILJJIL;
                if (c2Feed != null) {
                    c2Feed.LIZIZ(this.j);
                }
            }

            @Override // X.AbstractC982700bZR, X.InterfaceC984800bcp
            public final void onDestroy() {
                C2Feed c2Feed = this.a.LJIILJJIL;
                if (c2Feed != null) {
                    c2Feed.LJJ(this.j);
                }
            }

            @Override // X.AbstractC982700bZR, X.InterfaceC984800bcp
            public final void LJJIJLIJ(boolean z) {
                NearbyC2Search.z = 1;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(feedContext);
                Intrinsics.checkNotNullParameter(feedContext, "feedContext");
                this.j = new ASListenerS1S0110000_23(this, 1);
            }
        };
    }
}
