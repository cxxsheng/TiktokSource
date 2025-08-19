package com.ss.android.ugc.aweme.bizmodule.c2feed.multitab.component;

import X.C978970bTQ;
import X.C982690bZQ;
import X.C983200baF;
import X.InterfaceC984800bcp;
import com.ss.android.ugc.aweme.bizmodule.c2feed.multitab.component.root.IGrouponFeedComponentFactory;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class GrouponFeedPartlyRefreshComponentFactory implements IGrouponFeedComponentFactory {
    public static GrouponFeedPartlyRefreshComponentFactory LIZJ() {
        return new GrouponFeedPartlyRefreshComponentFactory();
    }

    @Override // com.ss.android.ugc.aweme.bizmodule.c2feed.multitab.component.root.IGrouponFeedComponentFactory
    public final String getId() {
        return "com.ss.android.ugc.aweme.bizmodule.c2feed.multitab.component.GrouponFeedPartlyRefreshComponent";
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
    public final InterfaceC984800bcp LIZ(C982690bZQ feedContext) {
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        return new C978970bTQ(feedContext);
    }
}
