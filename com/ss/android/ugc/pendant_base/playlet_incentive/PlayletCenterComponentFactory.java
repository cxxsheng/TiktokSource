package com.ss.android.ugc.pendant_base.playlet_incentive;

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
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class PlayletCenterComponentFactory implements IBaseListFragmentComponentFactory {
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
        return new PlayletCenterComponet(context);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final boolean LIZ(FeedParam feedParam) {
        InterfaceC1135470fXq interfaceC1135470fXq;
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        if (!PlayletIncentiveAb.LIZ()) {
            return false;
        }
        ComponentCallbacks2 currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity == null) {
            currentActivity = ActivityStack.getTopActivity();
        }
        if ((currentActivity instanceof InterfaceC1135470fXq) && (interfaceC1135470fXq = (InterfaceC1135470fXq) currentActivity) != null) {
            String previousPage = interfaceC1135470fXq.getPreviousPage();
            String enterMethod = interfaceC1135470fXq.getEnterMethod();
            if (Intrinsics.areEqual(previousPage, "incentive_task_page")) {
                if (!Intrinsics.areEqual(enterMethod, "playlet_task") && !Intrinsics.areEqual(enterMethod, "playlet_task_hide_pendant")) {
                    return true;
                }
            } else {
                return true;
            }
        }
        return false;
    }
}
