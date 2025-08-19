package com.ss.android.ugc.aweme.feed.double_column.guide;

import X.C03AT;
import X.C1231970i3U;
import X.C787702vg;
import X.InterfaceC1659530tB6;
import X.ViewOnTouchListenerC1079020e4n;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory;
import com.ss.android.ugc.aweme.feed.plato.core.ComponentCreateType;
import com.ss.android.ugc.aweme.feed.plato.core.DummyFeedComponent;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class PinchEntranceGuideComponentFactory implements IBaseListFragmentComponentFactory {
    public static volatile PinchEntranceGuideComponentFactory a;

    public static PinchEntranceGuideComponentFactory LJJIIJ() {
        if (a == null) {
            synchronized (PinchEntranceGuideComponentFactory.class) {
                if (a == null) {
                    a = new PinchEntranceGuideComponentFactory();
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
        if (!(context instanceof C1231970i3U)) {
            return new DummyFeedComponent(context);
        }
        return new PinchEntranceGuideComponent(context);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final boolean LIZ(FeedParam feedParam) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        Keva keva = ViewOnTouchListenerC1079020e4n.j;
        String eventType = feedParam.getEventType();
        Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
        if (C03AT.LIZ(eventType) && Intrinsics.areEqual(feedParam.getEventType(), "homepage_hot")) {
            return true;
        }
        return false;
    }
}
