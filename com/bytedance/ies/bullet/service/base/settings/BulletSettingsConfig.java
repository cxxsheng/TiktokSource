package com.bytedance.ies.bullet.service.base.settings;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class BulletSettingsConfig {
    public final AppInfo LIZ;
    public final IBulletSettingsNetwork LIZIZ;
    public boolean LIZJ;

    public final AppInfo getAppInfo() {
        return this.LIZ;
    }

    public final IBulletSettingsNetwork getNetwork() {
        return this.LIZIZ;
    }

    public BulletSettingsConfig(AppInfo appInfo, IBulletSettingsNetwork network) {
        Intrinsics.checkNotNullParameter(appInfo, "appInfo");
        Intrinsics.checkNotNullParameter(network, "network");
        this.LIZ = appInfo;
        this.LIZIZ = network;
    }
}
