package com.ss.android.ugc.aweme.detail.jingxuan;

import X.C781140Udp;
import X.InterfaceC1659530tB6;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory;
import com.ss.android.ugc.aweme.feed.plato.core.ComponentCreateType;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent;
import com.ss.android.ugc.aweme.jingxuan.core.experiment.JXPadCleanModeExp;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class JxPadPinchComponentFactory implements IBaseListFragmentComponentFactory {
    public static JxPadPinchComponentFactory LJJIIJ() {
        return new JxPadPinchComponentFactory();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.extension.IFeedExt
    public final String getId() {
        return "com.ss.android.ugc.aweme.familiar.feed.pinch.JxPadPinchComponentFactory";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final ComponentCreateType createType() {
        return IBaseListFragmentComponentFactory.DefaultImpls.createType(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final IFeedComponent LIZIZ(InterfaceC1659530tB6 context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new JxPadCleanModeComponent(context);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final boolean LIZ(FeedParam feedParam) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        if (!Intrinsics.areEqual(feedParam.getEventType(), "trending_page")) {
            C781140Udp c781140Udp = JXPadCleanModeExp.LIZ;
            if (JXPadCleanModeExp.LIZ(feedParam.getEventType())) {
                return true;
            }
            return false;
        }
        return false;
    }
}
