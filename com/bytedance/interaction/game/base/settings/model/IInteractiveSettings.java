package com.bytedance.interaction.game.base.settings.model;

import X.C1529390pnC;
import X.C535801w9;
import com.bytedance.news.common.settings.api.annotation.ISettings;
import com.bytedance.news.common.settings.api.annotation.Settings;

@Settings(settingsId = "interactive_sdk", storageKey = "interactive_sdk")
/* loaded from: classes26.dex */
public interface IInteractiveSettings extends ISettings {
    C535801w9 getInteractiveGameConfigs();

    C1529390pnC getPredefineConfig();
}
