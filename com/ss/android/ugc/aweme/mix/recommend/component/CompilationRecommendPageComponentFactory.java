package com.ss.android.ugc.aweme.mix.recommend.component;

import X.C787702vg;
import X.InterfaceC1659530tB6;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory;
import com.ss.android.ugc.aweme.feed.plato.core.ComponentCreateType;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class CompilationRecommendPageComponentFactory implements IBaseListFragmentComponentFactory {
    public static volatile CompilationRecommendPageComponentFactory a;

    public static CompilationRecommendPageComponentFactory LJJIIJ() {
        if (a == null) {
            synchronized (CompilationRecommendPageComponentFactory.class) {
                if (a == null) {
                    a = new CompilationRecommendPageComponentFactory();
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
        return Intrinsics.areEqual(feedParam.getEventType(), "compilation_recommend");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final IFeedComponent LIZIZ(InterfaceC1659530tB6 context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new CompilationRecommendPageComponent(context);
    }
}
