package com.ss.android.ugc.aweme.playlet.commonfeed;

import X.InterfaceC1659530tB6;
import com.ss.android.ugc.aweme.exp.PlayletContinueInsertAdStrategyExp;
import com.ss.android.ugc.aweme.exp.PlayletFeedInsertAdExp;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory;
import com.ss.android.ugc.aweme.feed.plato.core.ComponentCreateType;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FeedPlayletInsertAdComponentFactory implements IBaseListFragmentComponentFactory {
    public static final List<String> a = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"homepage_hot", "homepage_playlet_stream", "playlet_center_page_stream"});

    public static FeedPlayletInsertAdComponentFactory LJJIIJ() {
        return new FeedPlayletInsertAdComponentFactory();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.extension.IFeedExt
    public final String getId() {
        return "com.ss.android.ugc.aweme.playlet.commonfeed.FeedPlayletInsertAdComponentFactory";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final ComponentCreateType createType() {
        return IBaseListFragmentComponentFactory.DefaultImpls.createType(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final IFeedComponent LIZIZ(InterfaceC1659530tB6 context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new PlayletFeedInsertAdComponent(context);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final boolean LIZ(FeedParam feedParam) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        if ((PlayletFeedInsertAdExp.LIZ() || PlayletContinueInsertAdStrategyExp.LIZ()) && a.contains(feedParam.getEventType())) {
            return true;
        }
        return false;
    }
}
