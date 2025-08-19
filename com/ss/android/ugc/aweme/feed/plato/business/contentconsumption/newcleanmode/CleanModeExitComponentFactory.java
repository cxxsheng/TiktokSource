package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.newcleanmode;

import X.C787702vg;
import X.InterfaceC1659530tB6;
import com.ss.android.ugc.aweme.feed.experiment.LPPEnableCleanModeAB;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory;
import com.ss.android.ugc.aweme.feed.plato.core.ComponentCreateType;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class CleanModeExitComponentFactory implements IBaseListFragmentComponentFactory {
    public static volatile CleanModeExitComponentFactory a;

    public static CleanModeExitComponentFactory LJJIIJ() {
        if (a == null) {
            synchronized (CleanModeExitComponentFactory.class) {
                if (a == null) {
                    a = new CleanModeExitComponentFactory();
                }
            }
        }
        return a;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final ComponentCreateType createType() {
        return IBaseListFragmentComponentFactory.DefaultImpls.createType(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.extension.IFeedExt
    public final String getId() {
        return C787702vg.LIZ(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final boolean LIZ(FeedParam feedParam) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        return LPPEnableCleanModeAB.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final IFeedComponent LIZIZ(InterfaceC1659530tB6 context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new UniCleanModeComponent(context);
    }
}
