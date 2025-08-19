package com.ss.android.ugc.aweme.live.feedpage;

import X.C2329561G0p;
import X.C927410a8G;
import X.InterfaceC1659530tB6;
import com.ss.android.ugc.aweme.experiment.CheckLiveStatusByteLinkOpt;
import com.ss.android.ugc.aweme.experiment.CheckLiveStatusOpt;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory;
import com.ss.android.ugc.aweme.feed.plato.core.ComponentCreateType;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class CheckLiveStatusComponentFactory implements IBaseListFragmentComponentFactory {
    public static CheckLiveStatusComponentFactory LJJIIJ() {
        return new CheckLiveStatusComponentFactory();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.extension.IFeedExt
    public final String getId() {
        return "com.ss.android.ugc.aweme.live.feedpage.CheckLiveStatusComponentFactory";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final ComponentCreateType createType() {
        return IBaseListFragmentComponentFactory.DefaultImpls.createType(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final IFeedComponent LIZIZ(InterfaceC1659530tB6 context) {
        String eventType;
        List<String> listLJII;
        Intrinsics.checkNotNullParameter(context, "context");
        FeedParam paramP = context.getParamP();
        if (paramP == null || (eventType = paramP.getEventType()) == null) {
            eventType = "";
        }
        if (CheckLiveStatusByteLinkOpt.LIZ().LJ() && (listLJII = CheckLiveStatusByteLinkOpt.LIZ().LJII()) != null && listLJII.contains(eventType)) {
            return new CheckLiveStatusComponentV2(context);
        }
        return new CheckLiveStatusComponent(context);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final boolean LIZ(FeedParam feedParam) {
        List<String> listLIZJ;
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        if (C927410a8G.LIZ(feedParam.getEventType())) {
            LiveOuterService.LLLLLLIL().LLIILZL();
            if (!C2329561G0p.LIZ.hasPluginInstalled() && LiveOuterService.LLLLLLIL().LJLLL(feedParam.getEventType())) {
                return true;
            }
        }
        if (CheckLiveStatusOpt.LIZ() && (listLIZJ = CheckLiveStatusOpt.LIZIZ().LIZJ()) != null && listLIZJ.contains(feedParam.getEventType())) {
            return true;
        }
        return false;
    }
}
