package com.ss.android.ugc.pendant_base.playlet_incentive;

import X.C787702vg;
import X.InterfaceC1135470fXq;
import X.InterfaceC1659530tB6;
import android.app.Activity;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory;
import com.ss.android.ugc.aweme.feed.plato.core.ComponentCreateType;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.pendant.abtest.PlayletIncentiveRoiAb;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class PlayletCenterHidePendantComponentFactory implements IBaseListFragmentComponentFactory {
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
        return new PlayletCenterHidePendantComponent(context);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final boolean LIZ(FeedParam feedParam) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        if (!PlayletIncentiveRoiAb.LIZ()) {
            return false;
        }
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity == null) {
            currentActivity = ActivityStack.getTopActivity();
        }
        if (!(currentActivity instanceof InterfaceC1135470fXq)) {
            return false;
        }
        return true;
    }
}
