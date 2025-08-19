package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.cast.component;

import X.C094F;
import X.C2264931DeC;
import X.InterfaceC1659530tB6;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory;
import com.ss.android.ugc.aweme.feed.plato.core.ComponentCreateType;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent;
import com.ss.android.ugc.aweme.projectscreen_api.api.ICastService;
import com.ss.android.ugc.aweme.projectscreen_api.experiment.CastInnerEnableExperiment;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class CastControlComponentFactory implements IBaseListFragmentComponentFactory {
    public static CastControlComponentFactory LJJIIJ() {
        return new CastControlComponentFactory();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.extension.IFeedExt
    public final String getId() {
        return "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.cast.CastControlComponentFactory";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final ComponentCreateType createType() {
        return IBaseListFragmentComponentFactory.DefaultImpls.createType(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final IFeedComponent LIZIZ(InterfaceC1659530tB6 context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new CastControlComponent(context);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final boolean LIZ(FeedParam feedParam) {
        C2264931DeC c2264931DeCLJIIL;
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        if (CastInnerEnableExperiment.LIZ()) {
            return false;
        }
        ICastService.Companion companion = ICastService.LIZ;
        companion.getInstance().LJFF();
        String scene = feedParam.getScene();
        if (scene == null || !Intrinsics.areEqual(scene, "feed_share_scene_name")) {
            return true;
        }
        C094F viewModel = companion.getInstance().getViewModel();
        if (viewModel != null && (c2264931DeCLJIIL = viewModel.LJIIL()) != null) {
            c2264931DeCLJIIL.postValue("");
        }
        return false;
    }
}
