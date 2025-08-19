package com.bytedance.ttcjpaysdk.code.common.service;

import com.bytedance.caijing.sdk.infra.base.core.di.ICJService;
import com.bytedance.ttcjpaysdk.code.common.api.ILoginAbility;
import com.bytedance.ttcjpaysdk.code.common.api.IPermissionAbility;
import com.bytedance.ttcjpaysdk.code.common.api.ui.IUIAbility;
import com.bytedance.ttcjpaysdk.code.common.nfc.CJCodeNfcService;

/* loaded from: classes35.dex */
public interface CJCodeCommonService extends ICJService {
    ILoginAbility loginAbility();

    CJCodeNfcService nfcService();

    IPermissionAbility permissionAbility();

    void preloadConfigFromAB();

    boolean stopDeepLinkActivityFinish();

    IUIAbility uiAbility();
}
