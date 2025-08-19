package com.ss.android.ugc.aweme.bizmodule.c2feed.multitab.component;

import X.C982690bZQ;
import X.C983200baF;
import X.C984550bcQ;
import X.InterfaceC984800bcp;
import com.bytedance.locallife.aweme.groupon.container.impl.model.FeedTab;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2MultiTabOptExperiment;
import com.ss.android.ugc.aweme.bizmodule.c2feed.multitab.component.root.IGrouponFeedComponentFactory;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class GrouponFeedPrerenderComponentFactory implements IGrouponFeedComponentFactory {
    public static GrouponFeedPrerenderComponentFactory LIZJ() {
        return new GrouponFeedPrerenderComponentFactory();
    }

    @Override // com.ss.android.ugc.aweme.bizmodule.c2feed.multitab.component.root.IGrouponFeedComponentFactory
    public final String getId() {
        return "GrouponFeedPrerenderComponent";
    }

    @Override // com.ss.android.ugc.aweme.bizmodule.c2feed.multitab.component.root.IGrouponFeedComponentFactory
    public final int priority() {
        return C983200baF.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.bizmodule.c2feed.multitab.component.root.IGrouponFeedComponentFactory
    public final InterfaceC984800bcp LIZ(C982690bZQ feedContext) {
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        return new C984550bcQ(feedContext);
    }

    @Override // com.ss.android.ugc.aweme.bizmodule.c2feed.multitab.component.root.IGrouponFeedComponentFactory
    public final boolean LIZIZ(C982690bZQ feedContext) {
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        if (!NearbyC2MultiTabOptExperiment.LIZJ().LJI() && feedContext.LIZIZ.LIZ != FeedTab.RECOMMEND.getTabId()) {
            return false;
        }
        return true;
    }
}
