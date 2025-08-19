package com.ss.android.ugc.aweme.bizmodule.c2feed.multitab.component;

import X.AbstractC982700bZR;
import X.C982690bZQ;
import X.C983200baF;
import X.C985230bdW;
import X.InterfaceC984800bcp;
import com.ss.android.ugc.aweme.bizmodule.c2feed.multitab.component.root.IGrouponFeedComponentFactory;
import com.ss.android.ugc.aweme.o.c2feed.core.C2Adapter;
import com.ss.android.ugc.aweme.o.c2feed.core.C2Feed;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class GrouponFeedMemoryManagerComponentFactory implements IGrouponFeedComponentFactory {
    public static GrouponFeedMemoryManagerComponentFactory LIZJ() {
        return new GrouponFeedMemoryManagerComponentFactory();
    }

    @Override // com.ss.android.ugc.aweme.bizmodule.c2feed.multitab.component.root.IGrouponFeedComponentFactory
    public final String getId() {
        return "com.ss.android.ugc.aweme.bizmodule.c2feed.multitab.component.GrouponFeedMemoryManagerComponent";
    }

    @Override // com.ss.android.ugc.aweme.bizmodule.c2feed.multitab.component.root.IGrouponFeedComponentFactory
    public final int priority() {
        return C983200baF.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.bizmodule.c2feed.multitab.component.root.IGrouponFeedComponentFactory
    public final InterfaceC984800bcp LIZ(final C982690bZQ feedContext) {
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        return new AbstractC982700bZR(feedContext) { // from class: X.0bcU
            public C985240bdX j;

            @Override // X.AbstractC982700bZR, X.InterfaceC984800bcp
            public final void LJJJJLL() {
                C985240bdX c985240bdX;
                InterfaceC985130bdM interfaceC985130bdM = (InterfaceC985130bdM) this.a.LJIILIIL.uD().LIZ(InterfaceC985130bdM.class);
                if (interfaceC985130bdM != null && (c985240bdX = this.j) != null) {
                    c985240bdX.LJII = interfaceC985130bdM;
                    C985270bda c985270bda = c985240bdX.LJI;
                    if (c985270bda != null) {
                        c985270bda.LJIIIIZZ = interfaceC985130bdM;
                    }
                }
            }

            @Override // X.AbstractC982700bZR, X.InterfaceC984800bcp
            public final void onDestroy() {
                C2Adapter c2Adapter;
                this.a.LJIILIIL.uD().LIZJ(InterfaceC983900bbN.class);
                this.a.LJIILIIL.uD().LIZJ(InterfaceC985470bdu.class);
                C985240bdX c985240bdX = this.j;
                if (c985240bdX != null) {
                    c985240bdX.LJII = null;
                    c985240bdX.LJFF.clear();
                    C985270bda c985270bda = c985240bdX.LJI;
                    if (c985270bda != null) {
                        C2Feed c2Feed = c985270bda.LIZIZ;
                        if (c2Feed != null && (c2Adapter = c2Feed.n) != null) {
                            c2Adapter.LLLLLLL(c985270bda);
                        }
                        c985270bda.LJI = null;
                    }
                }
                this.j = null;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(feedContext);
                Intrinsics.checkNotNullParameter(feedContext, "feedContext");
                if (C985230bdW.LIZJ(feedContext.LIZJ.getPageType(), true)) {
                    C985240bdX c985240bdX = new C985240bdX(feedContext.LIZIZ.LIZ, this.f, this.a.LJIILJJIL);
                    feedContext.LJIILIIL.uD().LIZIZ(InterfaceC983900bbN.class, c985240bdX);
                    this.j = c985240bdX;
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.bizmodule.c2feed.multitab.component.root.IGrouponFeedComponentFactory
    public final boolean LIZIZ(C982690bZQ feedContext) {
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        return C985230bdW.LIZJ(feedContext.LIZJ.getPageType(), true);
    }
}
