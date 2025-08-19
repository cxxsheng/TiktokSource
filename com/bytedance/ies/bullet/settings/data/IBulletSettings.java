package com.bytedance.ies.bullet.settings.data;

import X.C1523160pd9;
import X.C1526430piQ;
import X.C1528620plx;
import X.C1529200pmt;
import X.C1538180q1N;
import X.C19854212fR;
import X.C2305251F5c;
import X.C547800LTr;
import X.C822880W9r;
import X.C822910W9u;
import com.bytedance.ies.bullet.base.settings.ForestSettingsConfig;
import com.bytedance.ies.bullet.secure.SccConfig;
import com.bytedance.ies.bullet.service.base.settings.CommonConfig;
import com.bytedance.ies.bullet.service.base.settings.MonitorSettingsConfig;
import com.bytedance.ies.bullet.service.base.settings.ResourceLoaderSettingsConfig;
import com.bytedance.news.common.settings.api.annotation.ISettings;
import com.bytedance.news.common.settings.api.annotation.Settings;

@Settings(migrations = {}, settingsId = "Bullet", storageKey = "bullet")
/* loaded from: classes26.dex */
public interface IBulletSettings extends ISettings {
    C1529200pmt getAnnieXPredefineConfig();

    C822880W9r getAnnieXPredefineWasmConfig();

    C2305251F5c getAnnieXRedirectConfig();

    C822910W9u getArgusSecuritySettingConfig();

    C547800LTr getClientAiConfig();

    CommonConfig getCommonConfig();

    ForestSettingsConfig getForestSettingConfig();

    C1538180q1N getMixConfig();

    MonitorSettingsConfig getMonitorConfig();

    C19854212fR getPIAConfig();

    C1528620plx getPineappleConfig();

    ResourceLoaderSettingsConfig getResourceLoaderConfig();

    SccConfig getSccSettingsConfig();

    C1523160pd9 getSecuritySettingConfig();

    C1526430piQ getWebConfig();
}
