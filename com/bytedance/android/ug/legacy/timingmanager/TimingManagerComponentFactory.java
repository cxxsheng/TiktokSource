package com.bytedance.android.ug.legacy.timingmanager;

import X.C15G8;
import X.InterfaceC1659530tB6;
import com.bytedance.android.ug.legacy.api.timingmanager.TimingManagerEnableExperiment;
import com.bytedance.android.ug.legacy.api.timingmanager.TimingManagerSubSwitchExperiment;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory;
import com.ss.android.ugc.aweme.feed.plato.core.ComponentCreateType;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class TimingManagerComponentFactory implements IBaseListFragmentComponentFactory {
    public static TimingManagerComponentFactory LJJIIJ() {
        return new TimingManagerComponentFactory();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.extension.IFeedExt
    public final String getId() {
        return ".TimingManagerComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final ComponentCreateType createType() {
        return IBaseListFragmentComponentFactory.DefaultImpls.createType(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final IFeedComponent LIZIZ(InterfaceC1659530tB6 context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new TimingManagerComponent(context);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final boolean LIZ(FeedParam feedParam) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        if (TimingManagerEnableExperiment.LIZ() && ((C15G8) TimingManagerSubSwitchExperiment.LIZIZ.getValue()).LIZJ()) {
            return true;
        }
        return false;
    }
}
