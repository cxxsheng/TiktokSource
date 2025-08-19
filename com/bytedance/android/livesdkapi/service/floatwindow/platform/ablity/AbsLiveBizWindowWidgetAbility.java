package com.bytedance.android.livesdkapi.service.floatwindow.platform.ablity;

import android.content.Context;
import android.view.View;
import com.bytedance.android.livesdkapi.service.floatwindow.platform.model.LiveBizWindowAbilityEnv;

/* loaded from: classes16.dex */
public abstract class AbsLiveBizWindowWidgetAbility implements ILiveBizWindowAbility {
    public LiveBizWindowAbilityEnv LIZ;

    public abstract View getBizInteractView(Context context, int i, int i2);

    @Override // com.bytedance.android.livesdkapi.service.floatwindow.platform.ablity.ILiveBizWindowAbility
    public int getPriority() {
        return 10;
    }

    public abstract void onAttach();

    public abstract void onBizInteractViewClick();

    public abstract void onDetach();

    @Override // com.bytedance.android.livesdkapi.service.floatwindow.platform.ablity.ILiveBizWindowAbility
    public LiveBizWindowAbilityEnv getAbilityEnv() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.livesdkapi.service.floatwindow.platform.ablity.ILiveBizWindowAbility
    public void setAbilityEnv(LiveBizWindowAbilityEnv liveBizWindowAbilityEnv) {
        this.LIZ = liveBizWindowAbilityEnv;
    }
}
