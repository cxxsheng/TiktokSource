package com.ss.android.ad.applinksdk.settings;

import com.bytedance.news.common.settings.api.annotation.ISettings;
import com.bytedance.news.common.settings.api.annotation.Settings;
import org.json.JSONObject;

@Settings(settingsId = "bytedanceadsdk", storageKey = "app_link_settings")
/* loaded from: classes26.dex */
public interface AppLinkSettingsSelf extends ISettings {
    JSONObject getABSettings();
}
