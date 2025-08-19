package com.ss.android.ugc.aweme.feed.pause_mode.framework.feed;

import X.C787702vg;
import X.InterfaceC1659530tB6;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.pause_mode.framework.feed.ab.FeedPauseModeAB;
import com.ss.android.ugc.aweme.feed.pause_mode.framework.feed.ab.FeedPauseModeEnablePageAB;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory;
import com.ss.android.ugc.aweme.feed.plato.core.ComponentCreateType;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FeedPauseModeComponentFactory implements IBaseListFragmentComponentFactory {
    public static FeedPauseModeComponentFactory LJJIIJ() {
        return new FeedPauseModeComponentFactory();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final ComponentCreateType createType() {
        return IBaseListFragmentComponentFactory.DefaultImpls.createType(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.extension.IFeedExt
    public final String getId() {
        return C787702vg.LIZ(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final IFeedComponent LIZIZ(InterfaceC1659530tB6 context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new FeedPauseModeComponent(context);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final boolean LIZ(FeedParam feedParam) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        if (FeedPauseModeAB.LIZ()) {
            String[] strArr = FeedPauseModeEnablePageAB.LIZ;
            if (ArraysKt___ArraysKt.contains((String[]) FeedPauseModeEnablePageAB.LIZIZ.getValue(), feedParam.getEventType())) {
                return true;
            }
            return false;
        }
        return false;
    }
}
