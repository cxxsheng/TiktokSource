package com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.switchnet;

import X.InterfaceC1659530tB6;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory;
import com.ss.android.ugc.aweme.feed.plato.core.ComponentCreateType;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent;
import com.ss.android.ugc.aweme.setting.SwitchNetSetting;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class SwitchNetComponentFactory implements IBaseListFragmentComponentFactory {
    public static SwitchNetComponentFactory LJJIIJ() {
        return new SwitchNetComponentFactory();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.extension.IFeedExt
    public final String getId() {
        return "com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.switchnet.SwitchNetComponentFactory";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final ComponentCreateType createType() {
        return IBaseListFragmentComponentFactory.DefaultImpls.createType(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final IFeedComponent LIZIZ(InterfaceC1659530tB6 context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new SwitchNetComponent(context);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final boolean LIZ(FeedParam feedParam) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        Keva.getRepo("network_keva").getBoolean("key_has_weak_net_happened_r", false);
        boolean zIsEnable = SwitchNetSetting.INSTANCE.isEnable();
        if (!CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"homepage_hot", "homepage_follow", "homepage_familiar", "homepage_fresh"}).contains(feedParam.getEventType()) || !zIsEnable) {
            return false;
        }
        return true;
    }
}
