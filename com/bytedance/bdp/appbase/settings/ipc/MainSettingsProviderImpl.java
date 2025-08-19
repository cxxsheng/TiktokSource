package com.bytedance.bdp.appbase.settings.ipc;

import com.bytedance.bdp.appbase.settings.expose.BdpABManager;
import com.bytedance.bdp.appbase.settings.update.BdpMainSettingsUpdater;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class MainSettingsProviderImpl implements MainSettingsProvider {
    @Override // com.bytedance.bdp.appbase.settings.ipc.MainSettingsProvider
    public void clearMockSettings(String str) {
        BdpMainSettingsUpdater.LIZJ(str).LIZ();
    }

    @Override // com.bytedance.bdp.appbase.settings.ipc.MainSettingsProvider
    public void markExpose(String str, String str2) {
        BdpABManager.INSTANCE.markExpose(str, str2);
    }

    @Override // com.bytedance.bdp.appbase.settings.ipc.MainSettingsProvider
    public void setMockSettings(String str, String str2, JSONObject jSONObject) {
        BdpMainSettingsUpdater.LIZJ(str).LIZLLL(str2, jSONObject);
    }

    @Override // com.bytedance.bdp.appbase.settings.ipc.MainSettingsProvider
    public void updateSettings(String str, Map<String, String> map, boolean z, String str2, boolean z2) {
        BdpMainSettingsUpdater.LIZJ(str).LJII(map, str2, z, z2);
    }
}
