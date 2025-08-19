package com.bytedance.minigame.stark.container;

import X.AbstractC481060Imz;
import X.C0JFO;
import X.C472300IXh;
import X.C472370IXo;
import X.C473470Iak;
import X.C481050Imy;
import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.bdp.app.miniapp.core.AppContextManager;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaInfo;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.minigame.stark.container.settings.SettingsHelper;
import com.bytedance.minigame.webglgame.storage.StarkWebGLPaths;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.unbridge.UNBridge;
import com.minigame.merge.miniapphost.game.IUnityGameManagerService;
import com.minigame.merge.miniapphost.ubasicbase.stark.common.engine.GameEngine;
import com.minigame.merge.miniapphost.ubasicbase.stark.common.engine.GameEngineVersion;
import com.minigame.merge.miniapphost.ubasicbase.stark.common.gamemanager.StarkGameManager;
import com.minigame.merge.miniapphost.ubasicbase.stark.starksdk.modules.MonitorModule;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS364S0000000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class StarkInitializer {
    public static final StarkInitializer INSTANCE = new StarkInitializer();
    public static final String TAG = "StarkInitializer";

    public final String getTAG() {
        return TAG;
    }

    public final void initWhenMetaReadyAtMainThread(BdpAppContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        IAppInfo appInfo = context.getAppInfo();
        if (!C0JFO.LJJIIZI) {
            C0JFO.LJJIIZI = true;
            MonitorModule monitorModule = C0JFO.LIZJ;
            if (monitorModule == null) {
                C0JFO.LIZJ = new MonitorModule(appInfo);
            } else {
                monitorModule.UpdateAppInfo(appInfo);
            }
            UNBridge.registerModule(C0JFO.LIZJ);
        }
    }

    private final void injectKey(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject(str);
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object obj = jSONObject.get(next);
            String str2 = TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("versionStateJson: update config, key: ");
            sb.append(next);
            sb.append(", value: ");
            sb.append(obj);
            BdpLogger.d(str2, StringBuilderCache.release(sb));
            C472370IXo.LIZJ(C472370IXo.LJ, obj, next);
        }
    }

    public final void updateSettings(Context context, String str, String str2) {
        String str3 = str2;
        String str4 = str;
        Intrinsics.checkNotNullParameter(context, "context");
        if (str4 == null || str4.length() == 0) {
            str4 = "default";
        }
        String hostId = HostAppInfoUtil.getHostInfo().getAppId();
        try {
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "context.applicationContext");
            if (str3 == null) {
                str3 = "current";
            }
            Intrinsics.checkNotNullExpressionValue(hostId, "hostId");
            new SettingsHelper(applicationContext, str4, str3, hostId, AFLambdaS364S0000000_11.get$arr$(52));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.sta.con.sta30", "uset1", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e(TAG, e.toString());
        }
    }

    public final void initWhenMetaReady(MiniAppFileDao fileDao, C472300IXh gameEngineInfo, boolean z) {
        String strName;
        SchemaInfo.VersionType versionType;
        String scPackageJson;
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        Intrinsics.checkNotNullParameter(gameEngineInfo, "gameEngineInfo");
        try {
            String string = JSONObjectProtectorUtils.getString(fileDao.metaInfo.getOriginData(), "app_ext_json");
            if (!TextUtils.isEmpty(string)) {
                JSONObject jSONObject = new JSONObject(string);
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    Object obj = jSONObject.get(next);
                    String str = TAG;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("appExtraJson: update config, key: ");
                    sb.append(next);
                    sb.append(", value: ");
                    sb.append(obj);
                    BdpLogger.d(str, StringBuilderCache.release(sb));
                    C472370IXo.LIZJ(C472370IXo.LIZLLL, obj, next);
                }
            }
            BdpAppContext appContextByAppId = AppContextManager.getAppContextByAppId(fileDao.metaInfo.appId);
            if (appContextByAppId != null && ((IUnityGameManagerService) appContextByAppId.getService(IUnityGameManagerService.class)).isNativeGame() && (scPackageJson = fileDao.metaInfo.mixJson.optString("sc_package_json", "")) != null && scPackageJson.length() != 0) {
                StarkInitializer starkInitializer = INSTANCE;
                Intrinsics.checkNotNullExpressionValue(scPackageJson, "scPackageJson");
                starkInitializer.injectKey(scPackageJson);
            }
            String versionStateJson = JSONObjectProtectorUtils.getString(fileDao.metaInfo.getOriginData(), "version_state_json");
            if (!TextUtils.isEmpty(versionStateJson)) {
                Intrinsics.checkNotNullExpressionValue(versionStateJson, "versionStateJson");
                injectKey(versionStateJson);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.sta.con.sta30", "inwhmet1rea2", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e(TAG, e.toString());
        }
        String appid = fileDao.metaInfo.appId;
        HostAppInfoUtil.getHostInfo().getAppId();
        String version = fileDao.metaInfo.version;
        SchemaInfo schemaInfo = fileDao.schema;
        if (schemaInfo == null || (versionType = schemaInfo.getVersionType()) == null || (strName = versionType.name()) == null) {
            strName = "current";
        }
        String str2 = TAG;
        BdpLogger.i(str2, "First try get settings from cache");
        Application hostApplication = HostAppInfoUtil.getHostApplication();
        Intrinsics.checkNotNullExpressionValue(hostApplication, "getHostApplication()");
        updateSettings(hostApplication, appid, strName);
        C472370IXo.LIZJ(0, appid, "appID");
        C472370IXo.LIZJ(0, Boolean.TRUE, "init");
        GameEngine gameEngine = gameEngineInfo.LIZIZ;
        if (gameEngine != GameEngine.UnityWebGL && gameEngine != GameEngine.GodotWebGL) {
            Map<String, AbstractC481060Imz> map = C481050Imy.LIZ;
            GameEngineVersion engineVersion = gameEngineInfo.LIZJ;
            Intrinsics.checkNotNullParameter(engineVersion, "engineVersion");
            Intrinsics.checkNotNullParameter(appid, "appid");
            Intrinsics.checkNotNullParameter(version, "version");
            if (!C481050Imy.LJIIIZ(engineVersion, appid, version, strName).LJFF(appid, version, strName, z)) {
                BdpLogger.e(str2, "StarkPathHelper generation failed");
            }
        } else {
            StarkWebGLPaths starkWebGLPaths = StarkWebGLPaths.INSTANCE;
            Context contextLIZ = C473470Iak.LIZ();
            Intrinsics.checkNotNullExpressionValue(contextLIZ, "getApplicationContext()");
            MiniAppMetaInfo miniAppMetaInfo = fileDao.metaInfo;
            starkWebGLPaths.init(contextLIZ, miniAppMetaInfo.appId, miniAppMetaInfo.getVersionType().name(), fileDao.metaInfo.version, null, z);
        }
        StarkGameManager starkGameManager = StarkGameManager.LIZ;
        int i = gameEngineInfo.LIZ;
        starkGameManager.getClass();
        StarkGameManager.LJIIIZ(i, appid, strName, version);
    }
}
