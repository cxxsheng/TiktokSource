package com.ss.android.ugc.aweme.c2recommend.component.feed;

import X.InterfaceC1659530tB6;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2PreviewEntrancePlayerExp;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory;
import com.ss.android.ugc.aweme.feed.plato.core.ComponentCreateType;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class C2PreviewEntrancePlayerControllerComponentFactory implements IBaseListFragmentComponentFactory {
    public static C2PreviewEntrancePlayerControllerComponentFactory LJJIIJ() {
        return new C2PreviewEntrancePlayerControllerComponentFactory();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.extension.IFeedExt
    public final String getId() {
        return "com.ss.android.ugc.aweme.c2recommend.component.feed.C2PreviewEntrancePlayerControllerComponentFactory";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final ComponentCreateType createType() {
        return IBaseListFragmentComponentFactory.DefaultImpls.createType(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final IFeedComponent LIZIZ(InterfaceC1659530tB6 context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new C2PreviewEntrancePlayerControllerComponent(context);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final boolean LIZ(FeedParam feedParam) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        if (((Number) C2PreviewEntrancePlayerExp.LIZ.getValue()).intValue() > 0 && Intrinsics.areEqual(feedParam.getEventType(), "homepage_hot")) {
            return true;
        }
        return false;
    }
}
