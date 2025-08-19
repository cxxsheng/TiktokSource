package com.tt.miniapp.settings.data;

import com.bytedance.bdp.app.miniapp.core.KernelInitFlag;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.event.EcoCoreEvent;
import com.bytedance.bdp.bdpbase.core.BdpLocalAB;
import com.bytedance.bdp.bdpbase.core.BdpLocalSettingsService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.devtool.BdpLocalTestDevToolService;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import com.tt.miniapp.settings.unisus.IMiniAppSettings;
import com.tt.miniapp.util.ChannelUtil;
import java.util.ArrayList;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.ALambdaS65S0001000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class MiniAppSettingsHelper {
    public static final MiniAppSettingsHelper INSTANCE = new MiniAppSettingsHelper();
    public static final Lazy mMiniAppSettings$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(612));
    public static final Lazy cpRequestTypeConfig$delegate = LazyKt__LazyJVMKt.lazy((MiniAppSettingsHelper$cpRequestTypeConfig$2) new Function0<JSONObject>() { // from class: com.tt.miniapp.settings.data.MiniAppSettingsHelper$cpRequestTypeConfig$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ JSONObject invoke() {
            return ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bdp_network_pure_ttnet_ab");
        }
    });
    public static final Lazy bdpLocalTestService$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(611));

    private final BdpLocalTestDevToolService getBdpLocalTestService() {
        return (BdpLocalTestDevToolService) bdpLocalTestService$delegate.getValue();
    }

    private final JSONObject getCpRequestTypeConfig() {
        return (JSONObject) cpRequestTypeConfig$delegate.getValue();
    }

    private final IMiniAppSettings getMMiniAppSettings() {
        return (IMiniAppSettings) mMiniAppSettings$delegate.getValue();
    }

    @Deprecated(message = "replace getSettings(key)")
    @JvmStatic
    public static final JSONObject getSettings() {
        return INSTANCE.getMMiniAppSettings().mo1068getSettings();
    }

    @JvmStatic
    public static final void clearMockSettings() {
        if (DebugUtil.debug() || ChannelUtil.isLocalTest()) {
            INSTANCE.getMMiniAppSettings().clearMockSettings();
        }
    }

    @JvmStatic
    public static final String getRequestType() {
        String strOptString;
        JSONObject cpRequestTypeConfig = INSTANCE.getCpRequestTypeConfig();
        if (cpRequestTypeConfig == null || (strOptString = cpRequestTypeConfig.optString("request_type")) == null) {
            return "okhttp";
        }
        return strOptString;
    }

    @JvmStatic
    public static final long getSettingTime() {
        if (KernelInitFlag.LIZ()) {
            return INSTANCE.getMMiniAppSettings().getSettingsTime();
        }
        return 0L;
    }

    @JvmStatic
    public static final JSONArray getSettingsArray(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return INSTANCE.getMMiniAppSettings().getSettingsArray(key);
    }

    @JvmStatic
    public static final Chain<Boolean> loadSettingInPeriod(long j) {
        return INSTANCE.getMMiniAppSettings().loadSettingInPeriod(j);
    }

    @JvmStatic
    public static final void updateSettingsWithMeta(int i) {
        BdpPool.executeQuickly(new ALambdaS65S0001000_11(i, 1));
    }

    @JvmStatic
    public static final JSONObject getSettings(String... keys) {
        Intrinsics.checkNotNullParameter(keys, "keys");
        return getSettings((List<String>) ArraysKt___ArraysKt.toList(keys));
    }

    @JvmStatic
    public static final JSONObject getSettingsNonNull(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        JSONObject settings = getSettings(key);
        if (settings == null) {
            return new JSONObject();
        }
        return settings;
    }

    @JvmStatic
    public static final JSONObject getSettings(List<String> list) {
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

    @JvmStatic
    public static final JSONObject getSettingsNonNull(String... keys) {
        Intrinsics.checkNotNullParameter(keys, "keys");
        JSONObject settings = getSettings((List<String>) ArraysKt___ArraysKt.toList(keys));
        if (settings == null) {
            return new JSONObject();
        }
        return settings;
    }

    public final void checkSettingsVersion(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        EcoCoreEvent.Builder builder = EcoCoreEvent.Companion.builder("mp_settings_version", appContext, null, null);
        builder.kv("settings_time", Long.valueOf(getMMiniAppSettings().getSettingsTime()));
        builder.kv("settings_interval_time", Long.valueOf((System.currentTimeMillis() / 1000) - getMMiniAppSettings().getSettingsTime()));
        builder.flush();
    }

    @JvmStatic
    public static final JSONObject getSettings(Enum<?>... keys) {
        Intrinsics.checkNotNullParameter(keys, "keys");
        ArrayList arrayList = new ArrayList(keys.length);
        for (Enum<?> r0 : keys) {
            arrayList.add(r0.toString());
        }
        return getSettings(arrayList);
    }

    @JvmStatic
    public static final JSONObject getSettingsNonNull(Enum<?>... keys) {
        Intrinsics.checkNotNullParameter(keys, "keys");
        ArrayList arrayList = new ArrayList(keys.length);
        for (Enum<?> r0 : keys) {
            arrayList.add(r0.toString());
        }
        JSONObject settings = getSettings(arrayList);
        if (settings == null) {
            return new JSONObject();
        }
        return settings;
    }

    @JvmStatic
    public static final JSONObject getSettings(String key) {
        JSONObject sdkSettingsJSONObject;
        Intrinsics.checkNotNullParameter(key, "key");
        if (DebugUtil.DEBUG && BdpLocalAB.PerfTools.getValue() && (sdkSettingsJSONObject = ((BdpLocalSettingsService) BdpManager.getInst().getService(BdpLocalSettingsService.class)).getSdkSettingsJSONObject(key)) != null) {
            return sdkSettingsJSONObject;
        }
        if (DebugUtil.debug() || ChannelUtil.isLocalTest()) {
            MiniAppSettingsHelper miniAppSettingsHelper = INSTANCE;
            if (miniAppSettingsHelper.getBdpLocalTestService().hasMockSettings(key)) {
                return miniAppSettingsHelper.getBdpLocalTestService().getMockSettings(key);
            }
        }
        return INSTANCE.getMMiniAppSettings().getSettings(key);
    }

    @JvmStatic
    public static final List<String> getListStringNonNull(JSONObject jSONObject, String key) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        List<String> listOptListString = optListString(jSONObject, key);
        if (listOptListString == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return listOptListString;
    }

    @JvmStatic
    public static final void setMockSettings(String key, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (DebugUtil.debug() || ChannelUtil.isLocalTest()) {
            INSTANCE.getMMiniAppSettings().setMockSettings(key, jSONObject);
        }
    }

    @JvmStatic
    public static final List<Integer> optListInt(JSONObject jSONObject, String key) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(key);
        if (jSONArrayOptJSONArray == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int length = jSONArrayOptJSONArray.length();
        for (int i = 0; i < length; i++) {
            arrayList.add(Integer.valueOf(jSONArrayOptJSONArray.optInt(i)));
        }
        return arrayList;
    }

    @JvmStatic
    public static final List<String> optListString(JSONObject jSONObject, String key) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(key);
        if (jSONArrayOptJSONArray == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int length = jSONArrayOptJSONArray.length();
        for (int i = 0; i < length; i++) {
            String strOptString = jSONArrayOptJSONArray.optString(i);
            Intrinsics.checkNotNullExpressionValue(strOptString, "jsonArray.optString(i)");
            arrayList.add(strOptString);
        }
        return arrayList;
    }

    @JvmStatic
    public static final void updateSettings(String from, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(from, "from");
        BdpLogger.i("MiniAppSettingsHelper", "updateSettings", from, Boolean.valueOf(z), Boolean.valueOf(z2));
        INSTANCE.getMMiniAppSettings().updateSettings(z, from, z2, 0L);
    }

    @JvmStatic
    public static final void updateSettings(String from, boolean z, boolean z2, long j) {
        Intrinsics.checkNotNullParameter(from, "from");
        BdpLogger.i("MiniAppSettingsHelper", "updateSettings", from, Boolean.valueOf(z), Boolean.valueOf(z2));
        INSTANCE.getMMiniAppSettings().updateSettings(z, from, z2, j);
    }
}
