package com.bytedance.android.multilink.platform.impl;

import X.C21155217jn;
import X.InterfaceC21148917im;
import X.InterfaceC21151517jC;
import X.InterfaceC275950Akw;
import X.InterfaceC945740abp;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.DialogFragment;
import com.bytedance.android.live.ai.api.model.RechargeCurrentCacheData;
import com.bytedance.android.live.recharge.IMultiRechargeServiceExternal;
import com.bytedance.android.live.recharge.IRechargeServiceExternal;
import com.bytedance.android.live.recharge.exchange.IAutoExchangeService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.event.ShowPayCancelChargePanelEvent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public class MultiRechargeServiceExternal implements IMultiRechargeServiceExternal, IRechargeServiceExternal {
    public final IRechargeServiceExternal realService;

    @Override // com.bytedance.android.live.recharge.IRechargeServiceExternal
    public void clearCurrentRechargeCacheDataObject() {
        this.realService.clearCurrentRechargeCacheDataObject();
    }

    @Override // com.bytedance.android.live.recharge.IRechargeServiceExternal
    public void fetchAutoExchangeStatus(int i) {
        this.realService.fetchAutoExchangeStatus(i);
    }

    @Override // com.bytedance.android.live.recharge.IRechargeServiceExternal
    public InterfaceC275950Akw getCJExternalService() {
        return this.realService.getCJExternalService();
    }

    @Override // com.bytedance.android.live.recharge.IRechargeServiceExternal
    public RechargeCurrentCacheData getCurrentRechargeCacheDataObject() {
        RechargeCurrentCacheData currentRechargeCacheDataObject = this.realService.getCurrentRechargeCacheDataObject();
        Intrinsics.checkNotNullExpressionValue(currentRechargeCacheDataObject, "getCurrentRechargeCacheDataObject(...)");
        return currentRechargeCacheDataObject;
    }

    @Override // com.bytedance.android.live.recharge.IRechargeServiceExternal
    public IAutoExchangeService getExchangeUtils() {
        IAutoExchangeService exchangeUtils = this.realService.getExchangeUtils();
        Intrinsics.checkNotNullExpressionValue(exchangeUtils, "getExchangeUtils(...)");
        return exchangeUtils;
    }

    @Override // com.bytedance.android.live.recharge.IRechargeServiceExternal
    public InterfaceC945740abp getRechargeJsFactory() {
        return this.realService.getRechargeJsFactory();
    }

    @Override // com.bytedance.android.live.recharge.IRechargeServiceExternal
    public boolean isRechargeDialogShowing() {
        return this.realService.isRechargeDialogShowing();
    }

    @Override // com.bytedance.android.live.recharge.IMultiRechargeServiceExternal, com.bytedance.android.live.recharge.IRechargeServiceExternal
    public InterfaceC21148917im rechargeCenter() {
        return this.realService.rechargeCenter();
    }

    @Override // com.bytedance.android.live.recharge.IRechargeServiceExternal
    public void showPayCancelChargePanel(Context context, ShowPayCancelChargePanelEvent showPayCancelChargePanelEvent) {
        this.realService.showPayCancelChargePanel(context, showPayCancelChargePanelEvent);
    }

    @Override // com.bytedance.android.live.recharge.IRechargeServiceExternal
    public DialogFragment showRechargeDialogFragment(Context context, C21155217jn c21155217jn, InterfaceC21151517jC interfaceC21151517jC) {
        return this.realService.showRechargeDialogFragment(context, c21155217jn, interfaceC21151517jC);
    }

    @Override // com.bytedance.android.live.recharge.IRechargeServiceExternal
    public DialogFragment showRechargeDialogFragment(Context context, Bundle bundle, InterfaceC21151517jC interfaceC21151517jC) {
        return this.realService.showRechargeDialogFragment(context, bundle, interfaceC21151517jC);
    }

    public final IRechargeServiceExternal getRealService() {
        return this.realService;
    }

    public MultiRechargeServiceExternal() {
        this((IRechargeServiceExternal) ServiceManager.LJIIJ(IRechargeServiceExternal.class));
    }

    public MultiRechargeServiceExternal(IRechargeServiceExternal realService) {
        Intrinsics.checkNotNullParameter(realService, "realService");
        this.realService = realService;
    }
}
