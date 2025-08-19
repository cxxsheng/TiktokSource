package com.ss.android.ugc.aweme.miniapp_impl.landingpage.v2;

import com.bytedance.ies.bullet.core.model.context.IContextProvider;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper;
import java.util.LinkedHashMap;

/* loaded from: classes36.dex */
public final class m implements IContextProvider<LynxInitDataWrapper> {
    public final /* synthetic */ MiniAppLandingPageActivityV2 a;

    @Override // com.bytedance.ies.bullet.service.base.IReleasable, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
    public final void release() {
    }

    @Override // com.bytedance.ies.bullet.core.model.context.IContextProvider
    public final LynxInitDataWrapper provideInstance() {
        LynxInitDataWrapper.Companion companion = LynxInitDataWrapper.Companion;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        MiniAppLandingPageActivityV2 miniAppLandingPageActivityV2 = this.a;
        linkedHashMap.put("enter_from", Integer.valueOf(miniAppLandingPageActivityV2.L));
        linkedHashMap.put("disable_config", Integer.valueOf(miniAppLandingPageActivityV2.Q));
        linkedHashMap.put("sub_source", miniAppLandingPageActivityV2.Z);
        linkedHashMap.put("homepage_param_dict", miniAppLandingPageActivityV2.P.toJson());
        linkedHashMap.put("open_time", Long.valueOf(miniAppLandingPageActivityV2.u1));
        linkedHashMap.put("opt_type", 2);
        companion.getClass();
        return LynxInitDataWrapper.Companion.LIZ(linkedHashMap);
    }

    public m(MiniAppLandingPageActivityV2 miniAppLandingPageActivityV2) {
        this.a = miniAppLandingPageActivityV2;
    }
}
