package com.ss.android.ugc.aweme.bizmodule.c2feed.multitab.component;

import X.C982690bZQ;
import X.C982850bZg;
import X.C983200baF;
import X.InterfaceC984800bcp;
import com.ss.android.ugc.aweme.bizmodule.c2feed.multitab.component.root.IGrouponFeedComponentFactory;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class GrouponFeedInsertOrDeleteCardComponentFactory implements IGrouponFeedComponentFactory {
    public static GrouponFeedInsertOrDeleteCardComponentFactory LIZJ() {
        return new GrouponFeedInsertOrDeleteCardComponentFactory();
    }

    @Override // com.ss.android.ugc.aweme.bizmodule.c2feed.multitab.component.root.IGrouponFeedComponentFactory
    public final String getId() {
        return "GrouponFeedInsertOrDeleteCardComponent";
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
        return new C982850bZg(feedContext);
    }
}
