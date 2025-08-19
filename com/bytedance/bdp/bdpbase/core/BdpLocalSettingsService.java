package com.bytedance.bdp.bdpbase.core;

import android.app.Activity;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.service.IBdpService;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public interface BdpLocalSettingsService extends IBdpService {
    boolean getExperimentKey(String str);

    JSONObject getHostSettingsJSONObject(String str);

    JSONObject getSdkSettingsJSONObject(String str);

    void tipIfNotPreload(Activity activity, SchemaInfo schemaInfo);

    public static class BdpLocalSettingsServiceDefImpl implements BdpLocalSettingsService {
        @Override // com.bytedance.bdp.bdpbase.core.BdpLocalSettingsService
        public JSONObject getHostSettingsJSONObject(String str) {
            return null;
        }

        @Override // com.bytedance.bdp.bdpbase.core.BdpLocalSettingsService
        public JSONObject getSdkSettingsJSONObject(String str) {
            return null;
        }

        @Override // com.bytedance.bdp.bdpbase.core.BdpLocalSettingsService
        public void tipIfNotPreload(Activity activity, SchemaInfo schemaInfo) {
        }

        @Override // com.bytedance.bdp.bdpbase.core.BdpLocalSettingsService
        public boolean getExperimentKey(String str) {
            return false;
        }
    }
}
