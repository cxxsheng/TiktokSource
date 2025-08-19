package com.tt.miniapp.card;

import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.card.BdpMiniAppCardService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class MainCardIpcProviderImpl implements MainCardIpcProvider {
    @Override // com.tt.miniapp.card.MainCardIpcProvider
    public void clearAppCardHost(String appId) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        ((BdpMiniAppCardService) BdpManager.getInst().getService(BdpMiniAppCardService.class)).destroyAllCard(appId);
    }
}
