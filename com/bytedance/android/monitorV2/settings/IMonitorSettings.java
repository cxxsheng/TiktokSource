package com.bytedance.android.monitorV2.settings;

import X.C155R;
import X.C1GYI;
import X.C1GYU;
import com.bytedance.news.common.settings.api.annotation.ISettings;
import com.bytedance.news.common.settings.api.annotation.Settings;

@Settings(migrations = {}, settingsId = "hybrid_monitor", storageKey = "hybrid_monitor")
/* loaded from: classes26.dex */
public interface IMonitorSettings extends ISettings {
    C1GYU getLynxBlankConfig();

    C155R getMonitorConfig();

    C1GYI getWebBlankConfig();
}
