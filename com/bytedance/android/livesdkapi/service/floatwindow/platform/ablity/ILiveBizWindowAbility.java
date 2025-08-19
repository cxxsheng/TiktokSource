package com.bytedance.android.livesdkapi.service.floatwindow.platform.ablity;

import com.bytedance.android.livesdkapi.service.floatwindow.platform.model.LiveBizWindowAbilityEnv;

/* loaded from: classes16.dex */
public interface ILiveBizWindowAbility {
    boolean enable();

    LiveBizWindowAbilityEnv getAbilityEnv();

    String getBizTag();

    int getPriority();

    void setAbilityEnv(LiveBizWindowAbilityEnv liveBizWindowAbilityEnv);
}
