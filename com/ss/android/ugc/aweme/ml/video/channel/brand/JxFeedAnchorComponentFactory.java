package com.ss.android.ugc.aweme.ml.video.channel.brand;

import X.C20027913Hu;
import X.InterfaceC1659530tB6;
import com.ss.android.ugc.aweme.experiment.DySelectAnchorAndLabelFrequencyControlExp;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory;
import com.ss.android.ugc.aweme.feed.plato.core.ComponentCreateType;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class JxFeedAnchorComponentFactory implements IBaseListFragmentComponentFactory {
    public static JxFeedAnchorComponentFactory LJJIIJ() {
        return new JxFeedAnchorComponentFactory();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final ComponentCreateType createType() {
        return IBaseListFragmentComponentFactory.DefaultImpls.createType(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.extension.IFeedExt
    public final String getId() {
        String name = JxFeedAnchorComponent.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return name;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final IFeedComponent LIZIZ(InterfaceC1659530tB6 context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new JxFeedAnchorComponent(context);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final boolean LIZ(FeedParam feedParam) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        C20027913Hu c20027913Hu = DySelectAnchorAndLabelFrequencyControlExp.LIZ;
        if (DySelectAnchorAndLabelFrequencyControlExp.LIZIZ().LIZJ() && Intrinsics.areEqual(feedParam.getEventType(), "homepage_hot")) {
            return true;
        }
        return false;
    }
}
