package com.ss.android.ugc.aweme.setting.services;

import java.util.List;

/* loaded from: classes12.dex */
public final class SettingDependServiceImpl implements ISettingDependService {
    public static volatile SettingDependServiceImpl LIZ;

    public static SettingDependServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (SettingDependServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new SettingDependServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.setting.services.ISettingDependService
    public final List<String> LIZ() {
        return null;
    }
}
