package com.ss.android.ugc.aweme.playlet.commonfeed;

import X.C787202vb;
import X.InterfaceC1659530tB6;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory;
import com.ss.android.ugc.aweme.feed.plato.core.ComponentCreateType;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class PlayletVideoAutoPlayComponentFactory implements IBaseListFragmentComponentFactory {
    public static final /* synthetic */ int a = 0;

    public static PlayletVideoAutoPlayComponentFactory LJJIIJ() {
        return new PlayletVideoAutoPlayComponentFactory();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.extension.IFeedExt
    public final String getId() {
        return "com.ss.android.ugc.aweme.playlet.commonfeed.PlayletVideoAutoPlayComponentFactory";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final ComponentCreateType createType() {
        return IBaseListFragmentComponentFactory.DefaultImpls.createType(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final boolean LIZ(FeedParam feedParam) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        return C787202vb.LIZ(feedParam.getEventType());
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final IFeedComponent LIZIZ(InterfaceC1659530tB6 context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Lazy lazy = RTSAutoPlayOptExp.LIZ;
        if (((Boolean) RTSAutoPlayOptExp.LIZ.getValue()).booleanValue()) {
            return new RTSPlayletVideoAutoPlayComponent(context);
        }
        return new PlayletVideoAutoPlayComponent(context);
    }
}
