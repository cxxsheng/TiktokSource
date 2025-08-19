package com.ss.android.ugc.aweme.im.scheduler;

import X.InterfaceC1659530tB6;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory;
import com.ss.android.ugc.aweme.feed.plato.core.ComponentCreateType;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent;
import com.ss.android.ugc.aweme.im.compatible.IImFirstFrameService;
import com.ss.android.ugc.aweme.im.compatible.ImFirstFrameServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ImFeedFirstFrameObserverComponentFactory implements IBaseListFragmentComponentFactory {
    public static ImFeedFirstFrameObserverComponentFactory LJJIIJ() {
        return new ImFeedFirstFrameObserverComponentFactory();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.extension.IFeedExt
    public final String getId() {
        return "com.ss.android.ugc.aweme.im.scheduler.ImFeedFirstFrameObserverComponentFactory";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final ComponentCreateType createType() {
        return ComponentCreateType.BOOT_FINISH;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final IFeedComponent LIZIZ(InterfaceC1659530tB6 context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new ImFeedFirstFrameObserverComponent(context);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final boolean LIZ(FeedParam feedParam) {
        IImFirstFrameService iImFirstFrameServiceLIZIZ;
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IImFirstFrameService.class, false);
        if (serviceFromMap != null) {
            iImFirstFrameServiceLIZIZ = (IImFirstFrameService) serviceFromMap;
        } else {
            iImFirstFrameServiceLIZIZ = ImFirstFrameServiceImpl.LIZIZ();
        }
        return iImFirstFrameServiceLIZIZ.LIZ(feedParam);
    }
}
