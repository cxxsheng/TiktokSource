package com.ss.android.ugc.aweme.setting;

import X.C0CZB;
import X.C20648415kF;
import X.C785520Ukt;
import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.concurrent.TTExecutors;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.ConfigurationCallbacks;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class SharePlatformManager {
    public static final SharePlatformManager INSTANCE = new SharePlatformManager();
    public static volatile Map<String, Map<String, Map<String, List<C0CZB>>>> localSettingsMap;
    public static volatile Map<String, Map<String, Map<String, List<C0CZB>>>> settingsMap;

    public final Map<String, Map<String, Map<String, List<C0CZB>>>> getLocalSettingsMap() {
        return localSettingsMap;
    }

    public final Map<String, Map<String, Map<String, List<C0CZB>>>> getSettingsMap() {
        return settingsMap;
    }

    public final void init() {
        CrashlyticsWrapper.log("SharePlatformManager", "init");
        TTExecutors.getIOThreadPool().execute(new Runnable() { // from class: com.ss.android.ugc.aweme.setting.SharePlatformManager.init.1
            public CallbackRunnable _d_p;

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public final void run() {
                Map<String, Map<String, Map<String, List<C0CZB>>>> mapLIZ;
                SharePlatformManager sharePlatformManager = SharePlatformManager.INSTANCE;
                if (sharePlatformManager.getSettingsMap() == null || sharePlatformManager.getLocalSettingsMap() == null) {
                    CrashlyticsWrapper.log("SharePlatformManager", "read local settings");
                    CallScope callScope = new CallScope();
                    AwemePaasTargetUtilsKt.getCurrentAppTarget();
                    AwemePaasTargetUtilsKt.getCurrentAppTarget();
                    if (!callScope.getHasMatched()) {
                        callScope.getCallResult().value = "sharePlatform.json";
                    }
                    C785520Ukt c785520Ukt = (C785520Ukt) GsonProtectorUtils.fromJson(new Gson(), SharePlatformSettings.INSTANCE.readString((String) callScope.getCallResult().value, AppContextManager.INSTANCE.getApplicationContext()), C785520Ukt.class);
                    if (c785520Ukt != null && (mapLIZ = c785520Ukt.LIZ()) != null) {
                        sharePlatformManager.setLocalSettingsMap(mapLIZ);
                        if (sharePlatformManager.getSettingsMap() == null) {
                            CrashlyticsWrapper.log("SharePlatformManager", "set local settings");
                            sharePlatformManager.setSettingsMap(mapLIZ);
                        }
                    }
                }
                sharePlatformManager.getServerSettings();
                SettingsManager.getInstance().registerConfigurationCallbacks(new ConfigurationCallbacks() { // from class: com.ss.android.ugc.aweme.setting.SharePlatformManager.init.1.2
                    @Override // com.bytedance.ies.abmock.ConfigurationCallbacks
                    public final void onChanged() {
                        CrashlyticsWrapper.log("SharePlatformManager", "settings config change");
                        SharePlatformManager.INSTANCE.getServerSettings();
                    }
                });
            }
        });
    }

    public final void getServerSettings() {
        Map<String, Map<String, Map<String, List<C0CZB>>>> mapLIZ;
        C785520Ukt c785520Ukt = (C785520Ukt) SettingsManager.getInstance().getValueSafely("ug_sharepanel_dynamic_config", C785520Ukt.class, SharePlatformSettings.f65default);
        if (c785520Ukt != null && (mapLIZ = c785520Ukt.LIZ()) != null) {
            CrashlyticsWrapper.log("SharePlatformManager", "set server settings");
            settingsMap = mapLIZ;
        }
    }

    public final void setLocalSettingsMap(Map<String, Map<String, Map<String, List<C0CZB>>>> map) {
        localSettingsMap = map;
    }

    public final void setSettingsMap(Map<String, Map<String, Map<String, List<C0CZB>>>> map) {
        settingsMap = map;
    }

    public final Map<String, Map<String, Map<String, List<C0CZB>>>> getSettings(boolean z) {
        if (ABManager.getInstance().getBooleanValue(true, "ug_share_settings_opt", 31744, false)) {
            return getSettingsByOpt(z);
        }
        return getSharePlatformModel(z);
    }

    public final Map<String, Map<String, Map<String, List<C0CZB>>>> getSharePlatformModel(boolean z) {
        Map<String, Map<String, Map<String, List<C0CZB>>>> mapLIZ;
        try {
            long jCurrentThreadTimeMillis = SystemClock.currentThreadTimeMillis();
            if (z) {
                mapLIZ = SharePlatformSettings.INSTANCE.getSharePanelSetting().LIZ();
            } else {
                mapLIZ = SharePlatformSettings.INSTANCE.getDefault().LIZ();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("get settings cost time ");
            sb.append(SystemClock.currentThreadTimeMillis() - jCurrentThreadTimeMillis);
            CrashlyticsWrapper.log("SharePlatformManager", StringBuilderCache.release(sb));
            return mapLIZ;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.sha121", "gshpla1mod", "java/lang/Exception", ProfileManager.VERSION);
            return new C785520Ukt(new LinkedHashMap()).LIZ();
        }
    }

    public final Map<String, Map<String, Map<String, List<C0CZB>>>> getSettingsByOpt(boolean z) {
        Map<String, Map<String, Map<String, List<C0CZB>>>> mapLIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("get settings settingsMap ");
        sb.append(settingsMap);
        sb.append(" local settingsMap ");
        sb.append(localSettingsMap);
        CrashlyticsWrapper.log("SharePlatformManager", StringBuilderCache.release(sb));
        C20648415kF.LJFF("share_settings_load_time");
        long jCurrentThreadTimeMillis = SystemClock.currentThreadTimeMillis();
        if (!z) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("local settings ");
            sb2.append(localSettingsMap);
            CrashlyticsWrapper.log("SharePlatformManager", StringBuilderCache.release(sb2));
            mapLIZ = localSettingsMap;
            if (mapLIZ == null) {
                mapLIZ = SharePlatformSettings.INSTANCE.getDefault().LIZ();
            }
        } else {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("server settings ");
            sb3.append(settingsMap);
            CrashlyticsWrapper.log("SharePlatformManager", StringBuilderCache.release(sb3));
            if (settingsMap == null) {
                getServerSettings();
            }
            mapLIZ = settingsMap;
            if (mapLIZ == null) {
                mapLIZ = SharePlatformSettings.INSTANCE.getDefault().LIZ();
            }
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("get settings cost time ");
        sb4.append(SystemClock.currentThreadTimeMillis() - jCurrentThreadTimeMillis);
        CrashlyticsWrapper.log("SharePlatformManager", StringBuilderCache.release(sb4));
        C20648415kF.LJ("share_settings_load_time", new JSONObject());
        return mapLIZ;
    }

    public final List<C0CZB> getChannelModel(Map<String, List<C0CZB>> map, String channelName) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(channelName, "channelName");
        List<C0CZB> list = map.get(channelName);
        if (list == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return list;
    }

    public final Map<String, List<C0CZB>> getDialogModel(Map<String, Map<String, List<C0CZB>>> map, String dialogName) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(dialogName, "dialogName");
        Map<String, List<C0CZB>> map2 = map.get(dialogName);
        if (map2 == null) {
            return new LinkedHashMap();
        }
        return map2;
    }

    public final Map<String, Map<String, List<C0CZB>>> getSceneModel(Map<String, Map<String, Map<String, List<C0CZB>>>> map, String sceneName) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(sceneName, "sceneName");
        Map<String, Map<String, List<C0CZB>>> map2 = map.get(sceneName);
        if (map2 == null) {
            return new LinkedHashMap();
        }
        return map2;
    }

    public final C0CZB getChannel(List<C0CZB> list, int i) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        C0CZB c0czb = (C0CZB) CollectionsKt___CollectionsKt.getOrNull(list, i);
        if (c0czb == null) {
            return new C0CZB("", new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), "", 0);
        }
        return c0czb;
    }
}
