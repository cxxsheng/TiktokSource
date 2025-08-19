package com.ss.android.ugc.luckybird.pendant.service;

import X.C787702vg;
import X.InterfaceC1659530tB6;
import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory;
import com.ss.android.ugc.aweme.feed.plato.core.ComponentCreateType;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class NewPendantFeedComponentFactory implements IBaseListFragmentComponentFactory {
    public static volatile NewPendantFeedComponentFactory a;

    public static NewPendantFeedComponentFactory LJJIIJ() {
        if (a == null) {
            synchronized (NewPendantFeedComponentFactory.class) {
                if (a == null) {
                    a = new NewPendantFeedComponentFactory();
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
    public final IFeedComponent LIZIZ(InterfaceC1659530tB6 context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new NewPendantFeedComponent(context);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final boolean LIZ(FeedParam feedParam) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        if (ABManager.getInstance().getIntValue(true, "new_pendant_opt", 31744, 0) != 0) {
            return true;
        }
        return false;
    }
}
