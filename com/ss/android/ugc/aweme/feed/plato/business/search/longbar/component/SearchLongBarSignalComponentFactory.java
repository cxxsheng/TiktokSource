package com.ss.android.ugc.aweme.feed.plato.business.search.longbar.component;

import X.C03O0;
import X.C1231970i3U;
import X.InterfaceC1659530tB6;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory;
import com.ss.android.ugc.aweme.feed.plato.core.ComponentCreateType;
import com.ss.android.ugc.aweme.feed.plato.core.DummyFeedComponent;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.experiment.ABImGlobalPlaneExp;
import com.ss.android.ugc.aweme.search.experiment.SearchLongBarEntranceNewExperiment;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class SearchLongBarSignalComponentFactory implements IBaseListFragmentComponentFactory {
    public static SearchLongBarSignalComponentFactory LJJIIJ() {
        return new SearchLongBarSignalComponentFactory();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.extension.IFeedExt
    public final String getId() {
        return "com.ss.android.ugc.aweme.feed.plato.business.search.longbar.component.SearchLongBarSignalComponentFactory";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final ComponentCreateType createType() {
        return IBaseListFragmentComponentFactory.DefaultImpls.createType(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final boolean LIZ(FeedParam feedParam) {
        IIMService iIMServiceCreateIIMServicebyMonsterPlugin;
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        if (Intrinsics.areEqual(feedParam.getEventType(), "homepage_hot")) {
            if (!((Boolean) SearchLongBarEntranceNewExperiment.LIZ.getValue()).booleanValue() || ((iIMServiceCreateIIMServicebyMonsterPlugin = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false)) != null && iIMServiceCreateIIMServicebyMonsterPlugin.getImGlobalPlaneService() != null && ABImGlobalPlaneExp.LIZ())) {
                C03O0.LIZIZ(0);
            } else {
                return true;
            }
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final IFeedComponent LIZIZ(InterfaceC1659530tB6 context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!FeedPinchService.INSTANCE.isPinchStablePage(ActivityStack.getTopActivity(), context.getFeedParamP().getEnterFrom()) && (context instanceof C1231970i3U)) {
            return new SearchLongBarSignalComponent(context);
        }
        return new DummyFeedComponent(context);
    }
}
