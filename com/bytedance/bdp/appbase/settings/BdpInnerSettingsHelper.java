package com.bytedance.bdp.appbase.settings;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.settingservice.IBdpSettingService;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

@Deprecated(message = "jiangling: 后续会干掉，请求时参数比miniapp/minigame的少，导致settings不完整")
/* loaded from: classes4.dex */
public final class BdpInnerSettingsHelper implements IAppSettingsHandler {
    public static final boolean isRemoveInnerForGame;
    public static final Lazy service$delegate;
    public static final BdpInnerSettingsHelper INSTANCE = new BdpInnerSettingsHelper();
    public static final Lazy mBdpSettings$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(211));

    @JvmStatic
    public static /* synthetic */ void getService$annotations() {
    }

    @Override // com.bytedance.bdp.appbase.settings.IAppSettingsHandler
    public Map<String, String> onQueryParams(String bdpAppId) {
        Intrinsics.checkNotNullParameter(bdpAppId, "bdpAppId");
        return null;
    }

    @Override // com.bytedance.bdp.appbase.settings.IAppSettingsHandler
    public void onUpdateSettings(JSONObject oldSettings, JSONObject newSettings, String from, long j) {
        Intrinsics.checkNotNullParameter(oldSettings, "oldSettings");
        Intrinsics.checkNotNullParameter(newSettings, "newSettings");
        Intrinsics.checkNotNullParameter(from, "from");
    }

    private final BdpAppSettings getMBdpSettings() {
        return (BdpAppSettings) mBdpSettings$delegate.getValue();
    }

    @JvmStatic
    public static final JSONObject getMiniAppSettings() {
        return getService().getMiniAppSetting();
    }

    public static final IBdpSettingService getService() {
        Object value = service$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-service>(...)");
        return (IBdpSettingService) value;
    }

    static {
        Lazy lazy = BdpSdkSettingsOptV1AB.LIZ;
        isRemoveInnerForGame = BdpSdkSettingsOptV1AB.LIZJ;
        service$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(212));
    }

    @JvmStatic
    public static final JSONObject getMiniAppSettings(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return getService().getMiniAppSetting(key);
    }

    @JvmStatic
    public static final JSONObject getMiniGameSettings(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (isRemoveInnerForGame) {
            return getService().getMiniGameSetting(key);
        }
        return INSTANCE.getMBdpSettings().getSettings(key);
    }

    @JvmStatic
    public static final void updateMiniGameSettings(String from, boolean z, boolean z2, long j) {
        Intrinsics.checkNotNullParameter(from, "from");
        if (isRemoveInnerForGame) {
            getService().updateMiniGameSettings(from, z, z2, j);
        } else {
            BdpLogger.i("BdpInnerSettingsHelper", "updateMiniGameSettings", from, Boolean.valueOf(z2), "delayMs", Long.valueOf(j));
            INSTANCE.getMBdpSettings().updateSettings(z, from, z2, j);
        }
    }
}
