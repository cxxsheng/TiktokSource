package com.ss.android.ugc.aweme.globalgray;

import X.InterfaceC1659530tB6;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory;
import com.ss.android.ugc.aweme.feed.plato.core.ComponentCreateType;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class HomepageGrayComponentFactory implements IBaseListFragmentComponentFactory {
    public static HomepageGrayComponentFactory LJJIIJ() {
        return new HomepageGrayComponentFactory();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.extension.IFeedExt
    public final String getId() {
        return "com.ss.android.ugc.aweme.globalgray.HomepageGrayComponentFactory";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final ComponentCreateType createType() {
        return IBaseListFragmentComponentFactory.DefaultImpls.createType(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final IFeedComponent LIZIZ(InterfaceC1659530tB6 context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new HomepageGrayComponent(context);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final boolean LIZ(FeedParam feedParam) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            return false;
        }
        GlobalGrayManager.INSTANCE.getClass();
        if (!GlobalGrayManager.LJI().LIZIZ() && !GlobalGrayManager.LJI().LIZJ()) {
            return false;
        }
        return true;
    }
}
