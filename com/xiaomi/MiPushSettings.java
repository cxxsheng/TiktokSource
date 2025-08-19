package com.xiaomi;

import com.bytedance.push.settings.ILocalSettings;
import com.bytedance.push.settings.annotation.Settings;

@Settings(storageKey = "push_multi_process_config", supportMultiProcess = true)
/* loaded from: classes3.dex */
public interface MiPushSettings extends ILocalSettings {
    boolean hasUpgradeTo3616();

    void setUpgradeTo3616(boolean z);
}
