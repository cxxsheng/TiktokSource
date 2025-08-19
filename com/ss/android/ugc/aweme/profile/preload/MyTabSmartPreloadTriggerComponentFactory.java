package com.ss.android.ugc.aweme.profile.preload;

import X.InterfaceC1659530tB6;
import com.bytedance.android.ug.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory;
import com.ss.android.ugc.aweme.feed.plato.core.ComponentCreateType;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent;
import com.ss.android.ugc.aweme.profile.experiment.PandaAiPreloadMyProfileExp;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class MyTabSmartPreloadTriggerComponentFactory implements IBaseListFragmentComponentFactory {
    public static MyTabSmartPreloadTriggerComponentFactory LJJIIJ() {
        return new MyTabSmartPreloadTriggerComponentFactory();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.extension.IFeedExt
    public final String getId() {
        return "com.ss.android.ugc.aweme.profile.preload.MyTabSmartPreloadTriggerComponentFactory";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final ComponentCreateType createType() {
        return IBaseListFragmentComponentFactory.DefaultImpls.createType(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final IFeedComponent LIZIZ(InterfaceC1659530tB6 context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Log.i("MyTabPreload", "createComponent");
        return new MyTabSmartPreloadTriggerComponent(context);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final boolean LIZ(FeedParam feedParam) {
        boolean z;
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        if (((Boolean) PandaAiPreloadMyProfileExp.LIZ.getValue()).booleanValue() && Intrinsics.areEqual(feedParam.getEventType(), "homepage_hot")) {
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isMeetCondition isMeet:");
        sb.append(z);
        sb.append(" eventType:");
        sb.append(feedParam.getEventType());
        Log.i("MyTabPreload", StringBuilderCache.release(sb));
        return z;
    }
}
