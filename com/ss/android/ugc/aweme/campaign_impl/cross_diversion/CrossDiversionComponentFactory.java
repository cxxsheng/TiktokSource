package com.ss.android.ugc.aweme.campaign_impl.cross_diversion;

import X.InterfaceC1659530tB6;
import X.InterfaceC964403j5;
import com.ss.android.ugc.aweme.feed.Feed0VVManagerUtils;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory;
import com.ss.android.ugc.aweme.feed.plato.core.ComponentCreateType;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class CrossDiversionComponentFactory implements IBaseListFragmentComponentFactory {
    public static CrossDiversionComponentFactory LJJIIJ() {
        return new CrossDiversionComponentFactory();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.extension.IFeedExt
    public final String getId() {
        return "com.ss.android.ugc.aweme.campaign_impl.cross_diversion.CrossDiversionComponentFactory";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final ComponentCreateType createType() {
        return IBaseListFragmentComponentFactory.DefaultImpls.createType(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final IFeedComponent LIZIZ(InterfaceC1659530tB6 context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new CrossDiversionComponent(context);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final boolean LIZ(FeedParam feedParam) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        ConcurrentHashMap<String, InterfaceC964403j5> concurrentHashMap = CrossDiversionManager.LJIIJ;
        if (Intrinsics.areEqual(feedParam.getEventType(), "homepage_hot")) {
            if ((!concurrentHashMap.isEmpty()) || Feed0VVManagerUtils.isFirstInstallAndFirstLaunch().booleanValue()) {
                return true;
            }
            return false;
        }
        return false;
    }
}
