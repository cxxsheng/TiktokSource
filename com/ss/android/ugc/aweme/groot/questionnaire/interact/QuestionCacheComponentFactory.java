package com.ss.android.ugc.aweme.groot.questionnaire.interact;

import X.C01BN;
import X.C20028113Hw;
import X.C20028213Hx;
import X.C20028313Hy;
import X.C20028413Hz;
import X.C787702vg;
import X.InterfaceC1659530tB6;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory;
import com.ss.android.ugc.aweme.feed.plato.core.ComponentCreateType;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class QuestionCacheComponentFactory implements IBaseListFragmentComponentFactory {
    public static QuestionCacheComponentFactory LJJIIJ() {
        return new QuestionCacheComponentFactory();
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
    public final IFeedComponent LIZIZ(InterfaceC1659530tB6 context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new QuestionCacheComponent(context);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final boolean LIZ(FeedParam feedParam) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        C20028113Hw c20028113Hw = C20028213Hx.LIZ;
        if (!C20028213Hx.LIZ.LIZIZ()) {
            C20028413Hz c20028413Hz = C20028313Hy.LIZ;
            if (!C20028313Hy.LIZ.LIZ()) {
                return false;
            }
        }
        if (!C01BN.LIZ() && Intrinsics.areEqual("homepage_hot", feedParam.getEventType())) {
            return true;
        }
        return false;
    }
}
