package com.ss.android.ugc.aweme.im.business.chat.feature.input.panel;

import X.C1848800y6N;
import X.InterfaceC1722550uok;
import com.bd.im.model.xr.XrMobParams;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.group.GroupAVCallServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.service.model.StartIMSingleCallParams;
import com.ss.android.ugc.aweme.rips.DI;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class RipsPanelChannelCompatible implements InterfaceC1722550uok, DI {
    public static final /* synthetic */ KProperty<Object>[] e;
    public final InjectionAware a;
    public final SessionInfo b;
    public final ReadOnlyProperty c;
    public final Lazy d;

    @Override // com.ss.android.ugc.aweme.rips.DI
    public final InjectionAware getInjectionAware() {
        return this.a;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(RipsPanelChannelCompatible.class, "avCallServiceLogic", "getAvCallServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/group/GroupAVCallServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        e = new KProperty[]{propertyReference1Impl};
    }

    public RipsPanelChannelCompatible(InjectionAware injectionAware) {
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.a = injectionAware;
        this.b = (SessionInfo) injectionAware.get(SessionInfo.class, null);
        this.c = injectionAware.LJI(this, GroupAVCallServiceLogic.class, null);
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 310));
    }

    @Override // X.InterfaceC1722550uok
    public final void clickAudioCall(XrMobParams xrMobParams, String str) {
        Intrinsics.checkNotNullParameter(xrMobParams, "xrMobParams");
        ((InterfaceC1722550uok) this.d.getValue()).clickAudioCall(xrMobParams, str);
    }

    @Override // X.InterfaceC1722550uok
    public final void clickFeedShareCall(XrMobParams xrMobParams, String str) {
        Intrinsics.checkNotNullParameter(xrMobParams, "xrMobParams");
        ((InterfaceC1722550uok) this.d.getValue()).clickFeedShareCall(xrMobParams, str);
    }

    @Override // X.InterfaceC1722550uok
    public final void clickGameCall(XrMobParams xrMobParams, String str) {
        Intrinsics.checkNotNullParameter(xrMobParams, "xrMobParams");
        ((InterfaceC1722550uok) this.d.getValue()).clickGameCall(xrMobParams, str);
    }

    @Override // X.InterfaceC1722550uok
    public final void clickVideoCall(XrMobParams xrMobParams, String str, StartIMSingleCallParams.ApplyEffectParams applyEffectParams) {
        Intrinsics.checkNotNullParameter(xrMobParams, "xrMobParams");
        String str2 = C1848800y6N.LIZ;
        C1848800y6N.LJIJI(this.b.getConversationId(), UGCMonitor.TYPE_VIDEO, "panel", GeckoXAdapter.INVALID_BUCKET_ID, this.b.isGroupChat());
        ((InterfaceC1722550uok) this.d.getValue()).clickVideoCall(xrMobParams, str, applyEffectParams);
    }
}
