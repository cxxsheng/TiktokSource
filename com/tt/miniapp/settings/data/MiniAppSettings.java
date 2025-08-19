package com.tt.miniapp.settings.data;

import android.content.Context;
import com.bytedance.bdp.app.miniapp.base.helper.MiniAppVersionHelper;
import com.bytedance.bdp.appbase.base.event.BdpAppEventReportRules;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.PuppetValue;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.settings.BdpAppSettings;
import com.bytedance.bdp.appbase.settings.IAppSettingsHandler;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.ProcessUtil;
import com.tt.miniapp.offlinezip.OfflineZipManager;
import com.tt.miniapp.settings.keys.Settings;
import com.tt.miniapp.settings.unisus.IMiniAppSettings;
import com.tt.miniapp.trust.BdpTrustHelperService;
import com.tt.miniapp.util.ChannelUtil;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS17S0100200_11;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class MiniAppSettings implements IAppSettingsHandler, IMiniAppSettings {
    public final String TAG;
    public final Context context;
    public LoadSettingSuspend loadSuspend;
    public final Object mLock;
    public final Lazy mMiniAppSettings$delegate;

    public final BdpAppSettings getMMiniAppSettings() {
        return (BdpAppSettings) this.mMiniAppSettings$delegate.getValue();
    }

    @Override // com.tt.miniapp.settings.unisus.IMiniAppSettings
    public long getSettingsTime() {
        return getMMiniAppSettings().getSettingsTime();
    }

    @Override // com.tt.miniapp.settings.unisus.IMiniAppSettings
    public void clearMockSettings() {
        if (DebugUtil.debug() || ChannelUtil.isLocalTest()) {
            getMMiniAppSettings().clearMockSettings();
        }
    }

    @Override // com.tt.miniapp.settings.unisus.IMiniAppSettings
    @Deprecated(message = "replace getSettings(key)")
    /* renamed from: getSettings */
    public JSONObject mo1068getSettings() {
        return getMMiniAppSettings().getSettings();
    }

    public final JSONObject getSettings(String... keys) {
        Intrinsics.checkNotNullParameter(keys, "keys");
        return getSettings(ArraysKt___ArraysKt.toList(keys));
    }

    @Override // com.tt.miniapp.settings.unisus.IMiniAppSettings
    public JSONArray getSettingsArray(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return getMMiniAppSettings().getSettingsArray(key);
    }

    @Override // com.tt.miniapp.settings.unisus.IMiniAppSettings
    public JSONObject getSettings(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return getMMiniAppSettings().getSettings(key);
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

    public MiniAppSettings(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.TAG = "MiniAppSettingsHelper";
        this.mMiniAppSettings$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 652));
        this.mLock = new Object();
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

    @Override // com.tt.miniapp.settings.unisus.IMiniAppSettings
    public Chain<Boolean> loadSettingInPeriod(long j) {
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        if (jCurrentTimeMillis - getSettingsTime() < Math.max(0L, j)) {
            return Chain.Companion.simple(Boolean.TRUE);
        }
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.postOnCPU();
        chainCreate.lock(this.mLock);
        Chain<Boolean> chainCertain = chainCreate.map(new ALambdaS17S0100200_11(this, jCurrentTimeMillis, j, 1)).certain((AnonymousClass2) new Function3<Flow, Boolean, Throwable, Boolean>() { // from class: com.tt.miniapp.settings.data.MiniAppSettings.loadSettingInPeriod.2
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Boolean invoke(Flow flow, Boolean bool, Throwable th) {
                boolean zBooleanValue;
                Flow certain = flow;
                Boolean bool2 = bool;
                Intrinsics.checkNotNullParameter(certain, "$this$certain");
                if (bool2 != null) {
                    zBooleanValue = bool2.booleanValue();
                } else {
                    zBooleanValue = false;
                }
                return Boolean.valueOf(zBooleanValue);
            }
        });
        chainCertain.unlock(this.mLock);
        return chainCertain;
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
            getMMiniAppSettings().setMockSettings(key, jSONObject);
        }
    }

    public final class LoadSettingSuspend {
        public final String from;
        public final long periodSec;
        public final PuppetValue<Boolean> suspend;
        public final /* synthetic */ MiniAppSettings this$0;

        public LoadSettingSuspend(MiniAppSettings miniAppSettings, String from, PuppetValue<Boolean> suspend, long j) {
            Intrinsics.checkNotNullParameter(from, "from");
            Intrinsics.checkNotNullParameter(suspend, "suspend");
            this.this$0 = miniAppSettings;
            this.from = from;
            this.suspend = suspend;
            this.periodSec = j;
        }
    }

    @Override // com.tt.miniapp.settings.unisus.IMiniAppSettings
    public void updateSettings(boolean z, String from, boolean z2, long j) {
        Intrinsics.checkNotNullParameter(from, "from");
        BdpLogger.i(this.TAG, "updateSettings", from, Boolean.valueOf(z), Boolean.valueOf(z2), "delayMs", Long.valueOf(j));
        getMMiniAppSettings().updateSettings(z, from, z2, j);
    }

    @Override // com.bytedance.bdp.appbase.settings.IAppSettingsHandler
    public void onUpdateSettings(JSONObject oldSettings, JSONObject newSettings, String from, long j) {
        boolean z;
        Intrinsics.checkNotNullParameter(oldSettings, "oldSettings");
        Intrinsics.checkNotNullParameter(newSettings, "newSettings");
        Intrinsics.checkNotNullParameter(from, "from");
        BdpLogger.i(this.TAG, "onUpdateSettings");
        LoadSettingSuspend loadSettingSuspend = this.loadSuspend;
        if (loadSettingSuspend != null && Intrinsics.areEqual(loadSettingSuspend.from, from)) {
            PuppetValue<Boolean> puppetValue = loadSettingSuspend.suspend;
            if ((System.currentTimeMillis() / 1000) - getSettingsTime() < Math.max(0L, loadSettingSuspend.periodSec)) {
                z = true;
            } else {
                z = false;
            }
            puppetValue.resume(Boolean.valueOf(z));
        }
        if (ProcessUtil.isMainProcess(this.context)) {
            SettingsDiffUploader.INSTANCE.mpUploadDiff(oldSettings, newSettings);
            OfflineZipManager.INSTANCE.checkUpdateOfflineZip(this.context, null, new String[0]);
        }
        BdpAppEventReportRules.setEventLogReportConfig(getSettings("bdp_event_log_report_config"));
        BdpTrustHelperService bdpTrustHelperService = (BdpTrustHelperService) BdpManager.getInst().getService(BdpTrustHelperService.class);
        JSONObject settings = getSettings(Settings.BDP_INDUSTRY_CONFIG);
        if (settings == null) {
            settings = new JSONObject();
        }
        bdpTrustHelperService.setBdpIndustryConfig(settings);
        BdpTrustHelperService bdpTrustHelperService2 = (BdpTrustHelperService) BdpManager.getInst().getService(BdpTrustHelperService.class);
        JSONObject settings2 = getSettings(Settings.BDP_INDUSTRY_CONFIG_V3);
        if (settings2 == null) {
            settings2 = new JSONObject();
        }
        bdpTrustHelperService2.setBdpIndustryConfigV3(settings2);
        BdpTrustHelperService bdpTrustHelperService3 = (BdpTrustHelperService) BdpManager.getInst().getService(BdpTrustHelperService.class);
        JSONObject settings3 = getSettings(Settings.BDP_DYNAMIC_CONTAINER_CONFIG);
        if (settings3 == null) {
            settings3 = new JSONObject();
        }
        bdpTrustHelperService3.setBdpDynamicContainerConfig(settings3);
    }
}
