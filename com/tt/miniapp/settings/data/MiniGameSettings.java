package com.tt.miniapp.settings.data;

import android.app.Application;
import com.bytedance.bdp.app.miniapp.base.helper.MiniAppVersionHelper;
import com.bytedance.bdp.appbase.base.event.BdpAppEventReportRules;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.settings.BdpAppSettings;
import com.bytedance.bdp.appbase.settings.IAppSettingsHandler;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.ProcessUtil;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.tt.miniapp.offlinezip.OfflineZipManager;
import com.tt.miniapp.settings.unisus.IMiniAppSettings;
import com.tt.miniapp.settings.unisus.UnisusMiniGameSettings;
import com.tt.miniapp.util.ChannelUtil;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class MiniGameSettings implements IAppSettingsHandler, IMiniAppSettings {
    public static final MiniGameSettings INSTANCE = new MiniGameSettings();
    public static final String TAG = "MiniGameSettings";
    public static final Lazy mMiniGameSettings$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(613));
    public static final Lazy mUnisusMiniGameSettings$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(614));

    private final BdpAppSettings getMMiniGameSettings() {
        return (BdpAppSettings) mMiniGameSettings$delegate.getValue();
    }

    private final UnisusMiniGameSettings getMUnisusMiniGameSettings() {
        return (UnisusMiniGameSettings) mUnisusMiniGameSettings$delegate.getValue();
    }

    @Override // com.tt.miniapp.settings.unisus.IMiniAppSettings
    public long getSettingsTime() {
        return getMMiniGameSettings().getSettingsTime();
    }

    @Override // com.tt.miniapp.settings.unisus.IMiniAppSettings
    public void clearMockSettings() {
        if (DebugUtil.debug() || ChannelUtil.isLocalTest()) {
            getMMiniGameSettings().clearMockSettings();
        }
    }

    @Override // com.tt.miniapp.settings.unisus.IMiniAppSettings
    @Deprecated(message = "replace getSettings(key)")
    /* renamed from: getSettings */
    public JSONObject mo1068getSettings() {
        return getMMiniGameSettings().getSettings();
    }

    public final JSONObject getSettings(String... keys) {
        Intrinsics.checkNotNullParameter(keys, "keys");
        return getSettings(ArraysKt___ArraysKt.toList(keys));
    }

    @Override // com.tt.miniapp.settings.unisus.IMiniAppSettings
    public JSONArray getSettingsArray(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return getMMiniGameSettings().getSettingsArray(key);
    }

    @Override // com.tt.miniapp.settings.unisus.IMiniAppSettings
    public Chain<Boolean> loadSettingInPeriod(long j) {
        return Chain.Companion.simple(Boolean.FALSE);
    }

    @Override // com.tt.miniapp.settings.unisus.IMiniAppSettings
    public JSONObject getSettings(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return getMMiniGameSettings().getSettings(key);
    }

    @Override // com.bytedance.bdp.appbase.settings.IAppSettingsHandler
    public Map<String, String> onQueryParams(String bdpAppId) {
        Intrinsics.checkNotNullParameter(bdpAppId, "bdpAppId");
        HashMap map = new HashMap();
        MiniAppVersionHelper miniAppVersionHelper = MiniAppVersionHelper.INSTANCE;
        map.put("tma_version", miniAppVersionHelper.getMiniAppSdkVersion());
        map.put("tma_full_version", miniAppVersionHelper.LIZ());
        return map;
    }

    public final JSONObject getSettings(List<String> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        JSONObject settings = getSettings(list.get(0));
        int size = list.size();
        for (int i = 1; i < size; i++) {
            if (settings != null) {
                settings = settings.optJSONObject(list.get(i));
            } else {
                settings = null;
            }
        }
        return settings;
    }

    public final JSONObject getSettings(Enum<?>... keys) {
        Intrinsics.checkNotNullParameter(keys, "keys");
        ArrayList arrayList = new ArrayList(keys.length);
        for (Enum<?> r0 : keys) {
            arrayList.add(r0.toString());
        }
        return getSettings(arrayList);
    }

    @Override // com.tt.miniapp.settings.unisus.IMiniAppSettings
    public void setMockSettings(String key, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (DebugUtil.debug() || ChannelUtil.isLocalTest()) {
            getMMiniGameSettings().setMockSettings(key, jSONObject);
        }
    }

    @Override // com.bytedance.bdp.appbase.settings.IAppSettingsHandler
    public void onUpdateSettings(JSONObject oldSettings, JSONObject newSettings, String from, long j) {
        Intrinsics.checkNotNullParameter(oldSettings, "oldSettings");
        Intrinsics.checkNotNullParameter(newSettings, "newSettings");
        Intrinsics.checkNotNullParameter(from, "from");
        BdpLogger.i(TAG, "onUpdateSettings");
        Application context = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
        if (ProcessUtil.isMainProcess(context)) {
            SettingsDiffUploader.INSTANCE.mpUploadDiff(oldSettings, newSettings);
            OfflineZipManager offlineZipManager = OfflineZipManager.INSTANCE;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            offlineZipManager.checkUpdateOfflineZip(context, null, new String[0]);
        }
        BdpAppEventReportRules.setEventLogReportConfig(getSettings("bdp_event_log_report_config"));
    }

    @Override // com.tt.miniapp.settings.unisus.IMiniAppSettings
    public void updateSettings(boolean z, String from, boolean z2, long j) {
        Intrinsics.checkNotNullParameter(from, "from");
        BdpLogger.i(TAG, "updateSettings", from, Boolean.valueOf(z), Boolean.valueOf(z2), "delayMs", Long.valueOf(j));
        getMMiniGameSettings().updateSettings(z, from, z2, j);
        getMUnisusMiniGameSettings().updateSettings(z, from, z2, j);
    }
}
