package com.ss.android.ugc.awemepushlib.mediaguide;

import X.C0HDD;
import X.C15L3;
import X.InterfaceC1659530tB6;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.back_ground_play.impl.KeepBgPlayServiceImpl;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory;
import com.ss.android.ugc.aweme.feed.plato.core.ComponentCreateType;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.awemepushapi.settings.PushMediaGuideExperiment;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class PushDetailSelectedComponentFactory implements IBaseListFragmentComponentFactory {
    public static PushDetailSelectedComponentFactory LJJIIJ() {
        return new PushDetailSelectedComponentFactory();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.extension.IFeedExt
    public final String getId() {
        return ".PushMediaGuideComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final ComponentCreateType createType() {
        return IBaseListFragmentComponentFactory.DefaultImpls.createType(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final IFeedComponent LIZIZ(InterfaceC1659530tB6 context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new PushPermissionMediaGuideComponent(context);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final boolean LIZ(FeedParam feedParam) {
        boolean z;
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        if (PushMediaGuideExperiment.LIZ().LIZJ() && !KeepBgPlayServiceImpl.LJFF().LIZJ() && !C0HDD.LIZJ(AppContextManager.INSTANCE.getApplicationContext()) && C15L3.LIZ()) {
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isMeetCondition ");
        sb.append(z);
        CrashlyticsWrapper.log(4, "PushPermissionMediaGuide", StringBuilderCache.release(sb));
        return z;
    }
}
