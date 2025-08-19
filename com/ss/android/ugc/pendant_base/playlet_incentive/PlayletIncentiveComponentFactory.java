package com.ss.android.ugc.pendant_base.playlet_incentive;

import X.C779860Ubl;
import X.C787702vg;
import X.InterfaceC1135470fXq;
import X.InterfaceC1659530tB6;
import android.content.ComponentCallbacks2;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory;
import com.ss.android.ugc.aweme.feed.plato.core.ComponentCreateType;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.luckybird.pendant.LuckyBirdServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class PlayletIncentiveComponentFactory implements IBaseListFragmentComponentFactory {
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
        return new PlayletIncentiveComponent(context);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final boolean LIZ(FeedParam feedParam) {
        InterfaceC1135470fXq interfaceC1135470fXq;
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        if (!LuckyBirdServiceImpl.LIZ().LJIJJLI()) {
            C779860Ubl.LIZJ("PlayletIncentiveComponentFactory", "命中新挂件");
            return false;
        }
        if (!PlayletIncentiveAb.LIZ()) {
            return false;
        }
        if (Intrinsics.areEqual(feedParam.getFrom(), "from_playlet_video")) {
            return true;
        }
        ComponentCallbacks2 currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity == null) {
            currentActivity = ActivityStack.getTopActivity();
        }
        if ((currentActivity instanceof InterfaceC1135470fXq) && (interfaceC1135470fXq = (InterfaceC1135470fXq) currentActivity) != null) {
            String previousPage = interfaceC1135470fXq.getPreviousPage();
            String enterMethod = interfaceC1135470fXq.getEnterMethod();
            if (Intrinsics.areEqual(previousPage, "incentive_task_page") && (Intrinsics.areEqual(enterMethod, "playlet_task") || Intrinsics.areEqual(enterMethod, "playlet_task_hide_pendant"))) {
                return true;
            }
        }
        return false;
    }
}
