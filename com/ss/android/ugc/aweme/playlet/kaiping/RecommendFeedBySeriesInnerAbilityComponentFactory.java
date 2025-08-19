package com.ss.android.ugc.aweme.playlet.kaiping;

import X.InterfaceC1659530tB6;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory;
import com.ss.android.ugc.aweme.feed.plato.core.ComponentCreateType;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent;
import com.ss.android.ugc.aweme.playlet.exp.PlayletSplashExp;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class RecommendFeedBySeriesInnerAbilityComponentFactory implements IBaseListFragmentComponentFactory {
    public static RecommendFeedBySeriesInnerAbilityComponentFactory LJJIIJ() {
        return new RecommendFeedBySeriesInnerAbilityComponentFactory();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.extension.IFeedExt
    public final String getId() {
        return "com.ss.android.ugc.aweme.playlet.kaiping.SeriesOutterRecommendFeedAbilityComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final ComponentCreateType createType() {
        return ComponentCreateType.BOOT_START;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final IFeedComponent LIZIZ(InterfaceC1659530tB6 context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new SeriesOutterRecommendFeedAbilityComponent(context);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final boolean LIZ(FeedParam feedParam) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        boolean z = false;
        if (Intrinsics.areEqual(feedParam.getEventType(), "homepage_hot") && !feedParam.isInFsMode() && (PlayletSplashExp.LIZ() == 1 || PlayletSplashExp.LIZ() == 2 || PlayletSplashExp.LIZ() == 3)) {
            z = true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isMeetCondition = ");
        sb.append(z);
        sb.append(" feedParam = ");
        sb.append(feedParam);
        ALog.i("SeriesOutterRecommendFeedAbilityComponent", StringBuilderCache.release(sb));
        return z;
    }
}
