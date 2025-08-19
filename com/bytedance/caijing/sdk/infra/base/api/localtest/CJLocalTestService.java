package com.bytedance.caijing.sdk.infra.base.api.localtest;

import com.bytedance.caijing.sdk.infra.base.core.di.ICJService;

/* loaded from: classes26.dex */
public interface CJLocalTestService extends ICJService {
    boolean isAlogDebugEnv();

    void showCJAnnieXToast(String str);

    void showCJH5DeprecatedTip();

    void showCJH5JSBRegisterFailMsg();

    void showCJH5OverrideFailMsg();

    void showPluginNotReadyEnvTip();
}
