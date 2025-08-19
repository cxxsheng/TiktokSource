package com.bytedance.ies.ugc.aweme.horizon.feed.component;

import X.C787702vg;
import X.InterfaceC1659530tB6;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory;
import com.ss.android.ugc.aweme.feed.plato.core.ComponentCreateType;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent;
import com.ss.android.ugc.aweme.o.oplayer.experiment.FeedSlidesVideoPreRenderExp;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FeedPhotosPreRenderComponentFactory implements IBaseListFragmentComponentFactory {
    public static volatile FeedPhotosPreRenderComponentFactory a;

    public static FeedPhotosPreRenderComponentFactory LJJIIJ() {
        if (a == null) {
            synchronized (FeedPhotosPreRenderComponentFactory.class) {
                if (a == null) {
                    a = new FeedPhotosPreRenderComponentFactory();
                }
            }
        }
        return a;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final ComponentCreateType createType() {
        return ComponentCreateType.BOOT_FINISH;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.extension.IFeedExt
    public final String getId() {
        return C787702vg.LIZ(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final IFeedComponent LIZIZ(InterfaceC1659530tB6 context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new FeedSlidesVideoPreRenderComponent(context);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final boolean LIZ(FeedParam feedParam) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        return ((Boolean) FeedSlidesVideoPreRenderExp.LIZLLL.getValue()).booleanValue();
    }
}
