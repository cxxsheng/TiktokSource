package com.bytedance.ttcjpaysdk.code.common.nfc;

import android.view.ViewGroup;
import com.bytedance.caijing.sdk.infra.base.core.di.ICJService;

/* loaded from: classes35.dex */
public interface CJCodeNfcService extends ICJService {
    INfcBizAbility getBizAbility();

    INfcConfigAbility getConfigAbility();

    INfcExperimentApi getExperimentApi();

    INfcHandler getHandler();

    INfcRootView getRootViewManager(ViewGroup viewGroup);
}
