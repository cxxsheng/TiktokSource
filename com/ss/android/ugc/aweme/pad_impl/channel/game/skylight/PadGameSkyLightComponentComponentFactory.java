package com.ss.android.ugc.aweme.pad_impl.channel.game.skylight;

import X.InterfaceC1659530tB6;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory;
import com.ss.android.ugc.aweme.feed.plato.core.ComponentCreateType;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent;
import com.ss.android.ugc.aweme.pad_impl.experiment.PadGameSkyLightComponentExperiment;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class PadGameSkyLightComponentComponentFactory implements IBaseListFragmentComponentFactory {
    public static PadGameSkyLightComponentComponentFactory LJJIIJ() {
        return new PadGameSkyLightComponentComponentFactory();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.extension.IFeedExt
    public final String getId() {
        return "com.ss.android.ugc.aweme.pad_impl.homepage.tabs.pad_game.component.PadGameSkyLightComponentComponentFactory";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final ComponentCreateType createType() {
        return IBaseListFragmentComponentFactory.DefaultImpls.createType(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final IFeedComponent LIZIZ(InterfaceC1659530tB6 context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new PadGameSkyLightComponentComponent(context);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final boolean LIZ(FeedParam feedParam) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        if (!Intrinsics.areEqual(feedParam.getEventType(), "homepage_pad_game")) {
            return false;
        }
        Lazy lazy = PadGameSkyLightComponentExperiment.LIZ;
        if (((Number) PadGameSkyLightComponentExperiment.LIZ.getValue()).intValue() != 1) {
            return false;
        }
        return true;
    }
}
