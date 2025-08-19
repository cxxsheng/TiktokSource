package com.bytedance.ies.android.rifle;

import com.bytedance.ies.android.rifle.initializer.IBaseConfig;
import com.bytedance.ies.bullet.service.base.lynx.ILynxConfig;

/* loaded from: classes26.dex */
public final class BaseConfigImpl implements IBaseConfig {
    public static BaseConfigImpl LIZIZ() {
        return new BaseConfigImpl();
    }

    @Override // com.bytedance.ies.android.rifle.initializer.IBaseConfig
    public final ILynxConfig LIZ() {
        IRifleService rifleService = Rifle.Companion.getInstance().getRifleService();
        if (rifleService == null || !(rifleService instanceof RifleService)) {
            return null;
        }
        return ((RifleService) rifleService).getLynxConfig$rifle_impl_cnRelease();
    }
}
