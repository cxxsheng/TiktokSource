package com.tt.miniapp.manager.basebundle.prettrequest;

import android.app.Application;
import android.text.TextUtils;
import com.bytedance.bdp.app.miniapp.pkg.plugin.PluginFileManager;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.tt.miniapp.settings.data.SettingsDAO;
import com.tt.miniapp.settings.keys.Settings;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class PrefetchSettings {
    public static Set<String> disabledAppIds;
    public static Long expiredTime;
    public static Boolean isEnable;
    public static Boolean isEnableHostCommonParam;
    public static final PrefetchSettings INSTANCE = new PrefetchSettings();
    public static final Lazy preLocationMap$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS307S0000000_11.get$arr$(560));

    public final Map<String, PreLocationConfig> getPreLocationMap() {
        return (Map) preLocationMap$delegate.getValue();
    }

    private final boolean isEnable() {
        Boolean bool = isEnable;
        if (bool != null) {
            return bool.booleanValue();
        }
        Application application = BdpBaseApp.getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication()");
        boolean z = false;
        if (SettingsDAO.getInt(application, 0, Settings.BDP_STARTPAGE_PREFETCH, Settings.BdpStartpagePrefetchConfig.ENABLE) == 1 && SettingsDAO.getInt(application, 1, Settings.BDP_PREFETCH_LIBRA, Settings.BdpPrefetchLibra.ENABLE) == 1) {
            z = true;
        }
        isEnable = Boolean.valueOf(z);
        return z;
    }

    public final long getExpiredTime() {
        Long l = expiredTime;
        if (l != null) {
            return l.longValue();
        }
        long j = SettingsDAO.getLong(BdpBaseApp.getApplication(), 0L, Settings.BDP_STARTPAGE_PREFETCH, Settings.BdpStartpagePrefetchConfig.CACHE_DELAY_CLEAN_TIME);
        if (j <= 0) {
            j = 300;
        }
        return j * 1000;
    }

    public final boolean isEnableHostCommonParam() {
        Boolean bool = isEnableHostCommonParam;
        if (bool != null) {
            return bool.booleanValue();
        }
        Application application = BdpBaseApp.getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication()");
        boolean z = false;
        if (SettingsDAO.getInt(application, 1, Settings.BDP_STARTPAGE_PREFETCH, Settings.BdpStartpagePrefetchConfig.ENABLE_HOST_COMMON_PARAM) == 1) {
            z = true;
        }
        isEnableHostCommonParam = Boolean.valueOf(z);
        return z;
    }

    public final boolean isEnable(String appId) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        boolean z = false;
        if (!isEnable()) {
            return false;
        }
        if (disabledAppIds != null) {
            return !r0.contains(appId);
        }
        Application application = BdpBaseApp.getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication()");
        Set<String> setString = SettingsDAO.getSetString(application, Settings.BDP_PREFETCH_LIBRA, Settings.BdpPrefetchLibra.APPIDS);
        disabledAppIds = setString;
        if (setString != null && setString.contains(appId)) {
            z = true;
        }
        return !z;
    }

    public final boolean isWhiteSchema(SchemaInfo schemaInfo) {
        JSONArray jSONArrayOptJSONArray;
        Intrinsics.checkNotNullParameter(schemaInfo, "schemaInfo");
        Application application = BdpBaseApp.getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication()");
        if (PluginFileManager.LJI(schemaInfo.getStartPagePath()) && SettingsDAO.getInt(application, 0, Settings.BDP_STARTPAGE_PREFETCH, Settings.BdpStartpagePrefetchConfig.ENABLE_DYNAMIC_PLUGIN_PREFETCH) == 1) {
            return true;
        }
        JSONObject jSONObject = SettingsDAO.getJSONObject(application, Settings.BDP_STARTPAGE_PREFETCH, Settings.BdpStartpagePrefetchConfig.APP_PREFETCH_LiMIT);
        if (jSONObject == null) {
            return false;
        }
        Iterator<String> itKeys = jSONObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "jsonObject.keys()");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            if (Intrinsics.areEqual(schemaInfo.getAppId(), next)) {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(next);
                String location = schemaInfo.getLocation();
                if (!TextUtils.isEmpty(location) && (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("location")) != null && jSONArrayOptJSONArray.length() != 0) {
                    int length = jSONArrayOptJSONArray.length();
                    for (int i = 0; i < length; i++) {
                        if (Intrinsics.areEqual(location, jSONArrayOptJSONArray.optString(i))) {
                            return true;
                        }
                    }
                    return false;
                }
                String launchFrom = schemaInfo.getLaunchFrom();
                JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("launch_from");
                if (jSONArrayOptJSONArray2 == null || jSONArrayOptJSONArray2.length() == 0) {
                    return true;
                }
                int length2 = jSONArrayOptJSONArray2.length();
                for (int i2 = 0; i2 < length2; i2++) {
                    if (Intrinsics.areEqual(launchFrom, jSONArrayOptJSONArray2.optString(i2))) {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }
}
