package com.tt.miniapp.settings.data;

import com.bytedance.bdp.appbase.settingservice.IBdpSettingService;
import com.tt.miniapp.settings.keys.Settings;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class BdpSettingServiceImpl implements IBdpSettingService {
    @Override // com.bytedance.bdp.appbase.settingservice.IBdpSettingService
    public JSONObject getMiniAppSetting() {
        return MiniAppSettingsHelper.getSettings();
    }

    @Override // com.bytedance.bdp.appbase.settingservice.IBdpSettingService
    public JSONObject getNetRespFilterSettings() {
        return MiniAppSettingsHelper.getSettings("network_response_monitor_config");
    }

    @Override // com.bytedance.bdp.appbase.settingservice.IBdpSettingService
    public JSONArray getExceptionPopupRegex() {
        JSONObject settings = MiniAppSettingsHelper.getSettings((Enum<?>[]) new Enum[]{Settings.BDP_STABILITY_CONFIG});
        if (settings != null) {
            return settings.optJSONArray("exception_popup_regex");
        }
        return null;
    }

    @Override // com.bytedance.bdp.appbase.settingservice.IBdpSettingService
    public int getPopupDetectionSettings() {
        JSONObject settings = MiniAppSettingsHelper.getSettings((Enum<?>[]) new Enum[]{Settings.BDP_STABILITY_CONFIG});
        if (settings == null) {
            return 0;
        }
        return settings.optInt("detect_popup_duration");
    }

    @Override // com.bytedance.bdp.appbase.settingservice.IBdpSettingService
    public JSONObject getMiniAppSetting(String... param) {
        Intrinsics.checkNotNullParameter(param, "param");
        return MiniAppSettingsHelper.getSettings((String[]) Arrays.copyOf(param, param.length));
    }

    @Override // com.bytedance.bdp.appbase.settingservice.IBdpSettingService
    public JSONObject getMiniGameSetting(String... param) {
        Intrinsics.checkNotNullParameter(param, "param");
        return MiniGameSettings.INSTANCE.getSettings((String[]) Arrays.copyOf(param, param.length));
    }

    @Override // com.bytedance.bdp.appbase.settingservice.IBdpSettingService
    public void updateMiniAppSettings(String from, boolean z, boolean z2, long j) {
        Intrinsics.checkNotNullParameter(from, "from");
        MiniAppSettingsHelper.updateSettings(from, z, z2, j);
    }

    @Override // com.bytedance.bdp.appbase.settingservice.IBdpSettingService
    public void updateMiniGameSettings(String from, boolean z, boolean z2, long j) {
        Intrinsics.checkNotNullParameter(from, "from");
        MiniGameSettings.INSTANCE.updateSettings(z, from, z2, j);
    }
}
