package com.bytedance.minigame.merge.app.miniapp.base.helper;

import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.core.BdpStartUpParam;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import com.bytedance.minigame.merge.app.miniapp.business.launch.startupmode.AppStartUpModeConfig;
import com.bytedance.minigame.merge.appbase.interaction.util.InteractionSdkKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class StartUpModeHelper {
    public static final StartUpModeHelper INSTANCE = new StartUpModeHelper();
    public static final Lazy DEFAULT_STARTUP_MODE_CONFIG$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(254));
    public static final Lazy GAME_STARTUP_MODE_CONFIG$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(255));
    public static final Lazy INTERACTION_GAME_STARTUP_MODE_CONFIG$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(256));
    public static final Lazy mpStartModeConfig$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(260));
    public static final Lazy mpIdsConfig$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(258));
    public static final Lazy mpSceneConfig$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(259));
    public static final Lazy mpDefaultConfig$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(257));

    private final AppStartUpModeConfig getDEFAULT_STARTUP_MODE_CONFIG() {
        return (AppStartUpModeConfig) DEFAULT_STARTUP_MODE_CONFIG$delegate.getValue();
    }

    private final AppStartUpModeConfig getGAME_STARTUP_MODE_CONFIG() {
        return (AppStartUpModeConfig) GAME_STARTUP_MODE_CONFIG$delegate.getValue();
    }

    private final AppStartUpModeConfig getINTERACTION_GAME_STARTUP_MODE_CONFIG() {
        return (AppStartUpModeConfig) INTERACTION_GAME_STARTUP_MODE_CONFIG$delegate.getValue();
    }

    private final JSONObject getMpDefaultConfig() {
        return (JSONObject) mpDefaultConfig$delegate.getValue();
    }

    private final JSONObject getMpIdsConfig() {
        return (JSONObject) mpIdsConfig$delegate.getValue();
    }

    private final JSONObject getMpSceneConfig() {
        return (JSONObject) mpSceneConfig$delegate.getValue();
    }

    public final JSONObject getMpStartModeConfig() {
        return (JSONObject) mpStartModeConfig$delegate.getValue();
    }

    public final SchemaInfo.LaunchMode getStartUpLaunchMode(SchemaInfo schemaInfo) {
        SchemaInfo.LaunchMode launchMode;
        if (schemaInfo != null && (launchMode = schemaInfo.getLaunchMode()) != null) {
            return launchMode;
        }
        return getStartUpConfigByBySchema(schemaInfo).launchMode;
    }

    private final AppStartUpModeConfig innerGetRemoteStartUpConfigByBySchema(SchemaInfo schemaInfo) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        if (schemaInfo != null) {
            JSONObject mpIdsConfig = getMpIdsConfig();
            if (mpIdsConfig != null && (jSONObjectOptJSONObject2 = mpIdsConfig.optJSONObject(schemaInfo.getAppId())) != null) {
                AppStartUpModeConfig appStartUpModeConfigFromJSON = AppStartUpModeConfig.fromJSON(jSONObjectOptJSONObject2);
                Intrinsics.checkNotNullExpressionValue(appStartUpModeConfigFromJSON, "fromJSON(it)");
                return appStartUpModeConfigFromJSON;
            }
            JSONObject mpSceneConfig = getMpSceneConfig();
            if (mpSceneConfig != null && (jSONObjectOptJSONObject = mpSceneConfig.optJSONObject(schemaInfo.getScene())) != null) {
                AppStartUpModeConfig appStartUpModeConfigFromJSON2 = AppStartUpModeConfig.fromJSON(jSONObjectOptJSONObject);
                Intrinsics.checkNotNullExpressionValue(appStartUpModeConfigFromJSON2, "fromJSON(it)");
                return appStartUpModeConfigFromJSON2;
            }
            JSONObject mpDefaultConfig = getMpDefaultConfig();
            if (mpDefaultConfig != null) {
                AppStartUpModeConfig appStartUpModeConfigFromJSON3 = AppStartUpModeConfig.fromJSON(mpDefaultConfig);
                Intrinsics.checkNotNullExpressionValue(appStartUpModeConfigFromJSON3, "fromJSON(it)");
                return appStartUpModeConfigFromJSON3;
            }
        }
        return getDEFAULT_STARTUP_MODE_CONFIG();
    }

    public final AppStartUpModeConfig getStartUpConfigByBySchema(SchemaInfo schemaInfo) {
        if (schemaInfo != null) {
            if (InteractionSdkKt.openGameUseInteractionSdk(schemaInfo)) {
                return getINTERACTION_GAME_STARTUP_MODE_CONFIG();
            }
            if (schemaInfo.isGame()) {
                return getGAME_STARTUP_MODE_CONFIG();
            }
        }
        boolean z = false;
        BdpLogger.i("StartUpModeHelper", "ab test", ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bdp_miniapp_ab_test"));
        JSONObject settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bdp_miniapp_host_process");
        BdpLogger.i("StartUpModeHelper", "hit exp:", settingJson);
        if (settingJson != null && settingJson.optInt("enable") == 1) {
            AppStartUpModeConfig appStartUpModeConfigInnerGetRemoteStartUpConfigByBySchema = innerGetRemoteStartUpConfigByBySchema(schemaInfo);
            if (settingJson.optInt("preload_app") == 1) {
                z = true;
            }
            appStartUpModeConfigInnerGetRemoteStartUpConfigByBySchema.preload = z;
            return appStartUpModeConfigInnerGetRemoteStartUpConfigByBySchema;
        }
        return getDEFAULT_STARTUP_MODE_CONFIG();
    }

    public final boolean isHostProcessMode(BdpStartUpParam bdpStartUpParam, SchemaInfo schemaInfo) {
        return Intrinsics.areEqual("host", getStartUpProcessMode(bdpStartUpParam, schemaInfo));
    }

    public final String getStartUpProcessMode(BdpStartUpParam bdpStartUpParam, SchemaInfo schemaInfo) {
        String startMode;
        if (bdpStartUpParam != null) {
            startMode = bdpStartUpParam.getStartMode();
        } else {
            startMode = null;
        }
        if (!TextUtils.isEmpty(startMode)) {
            Intrinsics.checkNotNull(startMode);
            return startMode;
        }
        String str = getStartUpConfigByBySchema(schemaInfo).processMode;
        Intrinsics.checkNotNullExpressionValue(str, "{\n            getStartUp…fo).processMode\n        }");
        return str;
    }
}
