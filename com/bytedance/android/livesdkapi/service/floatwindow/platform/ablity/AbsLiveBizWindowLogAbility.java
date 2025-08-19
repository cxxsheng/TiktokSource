package com.bytedance.android.livesdkapi.service.floatwindow.platform.ablity;

import com.bytedance.android.livesdkapi.service.floatwindow.platform.model.LiveBizWindowAbilityEnv;
import java.util.Map;

/* loaded from: classes16.dex */
public abstract class AbsLiveBizWindowLogAbility implements ILiveBizWindowAbility {
    public LiveBizWindowAbilityEnv LIZ;

    public abstract Map<String, String> getBizExtra(boolean z);

    @Override // com.bytedance.android.livesdkapi.service.floatwindow.platform.ablity.ILiveBizWindowAbility
    public int getPriority() {
        return 10;
    }

    @Override // com.bytedance.android.livesdkapi.service.floatwindow.platform.ablity.ILiveBizWindowAbility
    public LiveBizWindowAbilityEnv getAbilityEnv() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.livesdkapi.service.floatwindow.platform.ablity.ILiveBizWindowAbility
    public void setAbilityEnv(LiveBizWindowAbilityEnv liveBizWindowAbilityEnv) {
        this.LIZ = liveBizWindowAbilityEnv;
    }
}
