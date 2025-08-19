package com.ss.android.ugc.aweme.mate.obd.ui;

import X.C035V;
import X.C1292780jdZ;
import X.C787702vg;
import X.InterfaceC1659530tB6;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory;
import com.ss.android.ugc.aweme.feed.plato.core.ComponentCreateType;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class MateObdFeedComponentFactory implements IBaseListFragmentComponentFactory {
    public static MateObdFeedComponentFactory LJJIIJ() {
        return new MateObdFeedComponentFactory();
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
        if (FamiliarTabService.INSTANCE.baseService().LLILZIL()) {
            return new MateObdBottomTabComponent(context);
        }
        return new MateObdTopTabComponent(context);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final boolean LIZ(FeedParam feedParam) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        if ((C1292780jdZ.LIZ() || C035V.LIZ()) && Intrinsics.areEqual(feedParam.getEventType(), "homepage_familiar") && feedParam.getPageType() == 22) {
            return true;
        }
        return false;
    }
}
