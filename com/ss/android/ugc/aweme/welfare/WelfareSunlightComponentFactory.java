package com.ss.android.ugc.aweme.welfare;

import X.InterfaceC1659530tB6;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory;
import com.ss.android.ugc.aweme.feed.plato.core.ComponentCreateType;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class WelfareSunlightComponentFactory implements IBaseListFragmentComponentFactory {
    public static WelfareSunlightComponentFactory LJJIIJ() {
        return new WelfareSunlightComponentFactory();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.extension.IFeedExt
    public final String getId() {
        return "com.ss.android.ugc.aweme.welfare.WelfareSunlightComponentFactory";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final ComponentCreateType createType() {
        return IBaseListFragmentComponentFactory.DefaultImpls.createType(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final boolean LIZ(FeedParam feedParam) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        String eventType = feedParam.getEventType();
        if (!Intrinsics.areEqual(eventType, "welfare_homepage") && !Intrinsics.areEqual(eventType, "welfare_task")) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final IFeedComponent LIZIZ(InterfaceC1659530tB6 context) {
        Intrinsics.checkNotNullParameter(context, "context");
        WelfareSunlightComponent welfareSunlightComponent = new WelfareSunlightComponent(context);
        ConcurrentHashMap<String, WelfareSunlightComponent> concurrentHashMap = WelfareSunlightTaskManager.LIZJ;
        if (concurrentHashMap.get("WelfareSunlightComponent") == null) {
            concurrentHashMap.put("WelfareSunlightComponent", welfareSunlightComponent);
        }
        return welfareSunlightComponent;
    }
}
