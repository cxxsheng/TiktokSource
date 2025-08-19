package com.bytedance.kmp.spi.android.host_impl;

import X.C389610F9g;
import X.C389680F9n;
import X.InterfaceC389730F9s;
import com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.api.ICommonSubscribePanelService;
import com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.impl.paneltask.CommonSubscribePanelTaskManager;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class kmp_host_impl_for_com_bytedance_kmp_touch_infra_commonsubscibe_business_layer_impl_service_CommonSubscribePanelServiceImpl implements ICommonSubscribePanelService {
    public static volatile kmp_host_impl_for_com_bytedance_kmp_touch_infra_commonsubscibe_business_layer_impl_service_CommonSubscribePanelServiceImpl LIZIZ;
    public final /* synthetic */ C389680F9n LIZ = new C389680F9n();

    public static kmp_host_impl_for_com_bytedance_kmp_touch_infra_commonsubscibe_business_layer_impl_service_CommonSubscribePanelServiceImpl LJJLIIJ() {
        if (LIZIZ == null) {
            synchronized (kmp_host_impl_for_com_bytedance_kmp_touch_infra_commonsubscibe_business_layer_impl_service_CommonSubscribePanelServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new kmp_host_impl_for_com_bytedance_kmp_touch_infra_commonsubscibe_business_layer_impl_service_CommonSubscribePanelServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.api.ICommonSubscribePanelService
    public final void LJIJ(String popId, InterfaceC389730F9s interfaceC389730F9s) {
        Intrinsics.checkNotNullParameter(popId, "popId");
        this.LIZ.LJIJ(popId, interfaceC389730F9s);
    }

    @Override // com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.api.ICommonSubscribePanelService
    public final void LJJLIIIJLJLI(C389610F9g panelConfig) {
        Intrinsics.checkNotNullParameter(panelConfig, "panelConfig");
        this.LIZ.getClass();
        CommonSubscribePanelTaskManager.LIZLLL(panelConfig);
    }
}
