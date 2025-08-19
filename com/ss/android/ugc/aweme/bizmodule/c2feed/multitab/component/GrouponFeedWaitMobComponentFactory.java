package com.ss.android.ugc.aweme.bizmodule.c2feed.multitab.component;

import X.AbstractC982700bZR;
import X.C982690bZQ;
import X.C983200baF;
import X.InterfaceC984800bcp;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.bizmodule.c2feed.multitab.component.root.IGrouponFeedComponentFactory;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class GrouponFeedWaitMobComponentFactory implements IGrouponFeedComponentFactory {
    public static GrouponFeedWaitMobComponentFactory LIZJ() {
        return new GrouponFeedWaitMobComponentFactory();
    }

    @Override // com.ss.android.ugc.aweme.bizmodule.c2feed.multitab.component.root.IGrouponFeedComponentFactory
    public final String getId() {
        return "GrouponFeedWaitMobComponent";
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
        return new AbstractC982700bZR(feedContext) { // from class: X.0bcm
            @Override // X.AbstractC982700bZR, X.InterfaceC984800bcp
            public final void onResume() {
                C985950beg c985950beg;
                C985910bec c985910bec = this.a.LJIJ;
                if (c985910bec != null && (c985950beg = c985910bec.LJIIJJI) != null) {
                    c985950beg.Yk1();
                }
            }

            @Override // X.AbstractC982700bZR, X.InterfaceC984800bcp
            public final void LJJJJLL() {
                C985950beg c985950beg;
                C982690bZQ c982690bZQ = this.a;
                C985910bec c985910bec = c982690bZQ.LJIJ;
                if (c985910bec != null) {
                    Fragment fragment = c982690bZQ.LIZ;
                    Intrinsics.checkNotNullParameter(fragment, "fragment");
                    if (fragment.getActivity() != null) {
                        c985950beg = (C985950beg) ViewModelProviders.of(fragment).get("nearby_c2_feed_waiting_mob", C985950beg.class);
                    } else {
                        c985950beg = null;
                    }
                    c985910bec.LJIIJJI = c985950beg;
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
