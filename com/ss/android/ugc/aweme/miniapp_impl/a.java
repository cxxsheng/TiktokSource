package com.ss.android.ugc.aweme.miniapp_impl;

import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpWindowAdapterABService;
import com.ss.android.ugc.aweme.miniapp_api.settings.BdpPadOptiConfigAB;
import com.ss.android.ugc.aweme.miniapp_api.settings.BdpToolbarTopLevelAB;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;

/* loaded from: classes12.dex */
public final class a implements BdpWindowAdapterABService {

    /* renamed from: com.ss.android.ugc.aweme.miniapp_impl.a$a, reason: collision with other inner class name */
    public static final class C0313a {
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.ui.BdpWindowAdapterABService
    public final boolean enableAB() {
        return BdpPadOptiConfigAB.INSTANCE.getEnable();
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.ui.BdpWindowAdapterABService
    public final boolean enableToolbarTopLevelAB() {
        return BdpToolbarTopLevelAB.INSTANCE.getEnable();
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.ui.BdpWindowAdapterABService
    public final boolean isFold() {
        return IFoldCommonServiceDelegate.INSTANCE.isFoldDevice();
    }
}
