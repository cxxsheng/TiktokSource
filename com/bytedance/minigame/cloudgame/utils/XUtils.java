package com.bytedance.minigame.cloudgame.utils;

import X.C472290IXg;
import X.C472300IXh;
import X.C472370IXo;
import X.C473470Iak;
import X.C480980Imr;
import X.C481170InA;
import X.C481180InB;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.text.TextUtils;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaInfo;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.nativegame.SCBoxIniter;
import com.bytedance.minigame.nativegame.decompress.DeflaterUtils;
import com.bytedance.minigame.nativegame.downloader.config.SBundleInfo;
import com.bytedance.minigame.nativegame.downloader.config.SPackageInfo;
import com.bytedance.minigame.stark.container.utils.JsonConverter;
import com.bytedance.minigame.webglgame.launch.UnityWebGLResComm;
import com.bytedance.minigame.webglgame.model.StarkWebGLPackage;
import com.bytedance.minigame.webglgame.model.UnityJsModel;
import com.bytedance.minigame.webglgame.storage.StarkWebGLPaths;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ttnet.TTNetInit;
import com.google.gson.Gson;
import com.minigame.merge.miniapp.MiniGameCloudSettings;
import com.minigame.merge.miniapp.cloudminigame.util.XPlayConfigInfo;
import com.minigame.merge.miniapphost.ubasicbase.stark.common.engine.GameEngine;
import com.minigame.merge.miniapphost.ubasicbase.stark.common.engine.GameEngineVersion;
import com.minigame.merge.miniapphost.ubasicbase.stark.common.gamemanager.GameInfo;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class XUtils {
    public static boolean LIZ;

    public enum LocalTestFlag {
        NONE,
        ENTER_CLOUD,
        ENTER_SC,
        JUMP_AB
    }

    public static boolean LJI(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            Object systemService = context.getSystemService("connectivity");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
            NetworkInfo networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo((ConnectivityManager) systemService);
            if (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo != null) {
                if (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.getType() == 1) {
                    return true;
                }
                return false;
            }
            return false;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.clo1.ut.xut", "iswificon42", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("XUtils", "isWiFiConnected error ", e);
            return false;
        }
    }

    public static JSONObject LIZ(String appid) {
        JSONObject settingJson;
        Intrinsics.checkNotNullParameter(appid, "appid");
        BdpHostSettingService bdpHostSettingService = (BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class);
        JSONObject settingJson2 = null;
        if (bdpHostSettingService != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sc_cloud_game_ab_");
            sb.append(appid);
            settingJson = bdpHostSettingService.getSettingJson(StringBuilderCache.release(sb));
        } else {
            settingJson = null;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("getAbSettings: appSettingsJson = ");
        sb2.append(settingJson);
        sb2.append("  appid = ");
        sb2.append(appid);
        BdpLogger.i("XUtils", StringBuilderCache.release(sb2));
        if (settingJson != null) {
            return settingJson;
        }
        BdpHostSettingService bdpHostSettingService2 = (BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class);
        if (bdpHostSettingService2 != null) {
            settingJson2 = bdpHostSettingService2.getSettingJson("sc_cloud_game_ab");
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("getAbSettings: settingsJson = ");
        sb3.append(settingJson2);
        BdpLogger.i("XUtils", StringBuilderCache.release(sb3));
        return settingJson2;
    }

    public static LocalTestFlag LIZIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        LocalTestFlag localTestFlag = LocalTestFlag.NONE;
        StringBuilder sb = StringBuilderCache.get();
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(context);
        Intrinsics.checkNotNull(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir);
        sb.append(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir.getAbsolutePath());
        sb.append("/open_cloud.flag");
        File file = new File(StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(context);
        Intrinsics.checkNotNull(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir2);
        sb2.append(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir2.getAbsolutePath());
        sb2.append("/open_sc.flag");
        File file2 = new File(StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(context);
        Intrinsics.checkNotNull(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir3);
        sb3.append(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir3.getAbsolutePath());
        sb3.append("/open_ab.flag");
        File file3 = new File(StringBuilderCache.release(sb3));
        StringBuilder sb4 = StringBuilderCache.get();
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(context);
        Intrinsics.checkNotNull(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir4);
        sb4.append(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir4.getAbsolutePath());
        sb4.append("/show_half_cloud.flag");
        File file4 = new File(StringBuilderCache.release(sb4));
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("checkIsOpenCloud: openCloudFile = ");
        sb5.append(file.getAbsolutePath());
        BdpLogger.i("XUtils", StringBuilderCache.release(sb5));
        if (file.exists()) {
            BdpLogger.i("XUtils", "checkIsOpenCloud: openCloudFile flag exists ");
            localTestFlag = LocalTestFlag.ENTER_CLOUD;
        }
        if (file2.exists()) {
            BdpLogger.i("XUtils", "checkIsOpenCloud: openSCFile flag exists ");
            localTestFlag = LocalTestFlag.ENTER_SC;
        }
        if (file3.exists()) {
            BdpLogger.i("XUtils", "checkIsOpenCloud: openSCFile flag exists ");
            localTestFlag = LocalTestFlag.JUMP_AB;
        }
        if (file4.exists()) {
            LIZ = true;
        }
        return localTestFlag;
    }

    public static StarkWebGLPackage LIZJ(MiniAppFileDao miniAppFileDao) {
        String strOptString;
        MiniAppMetaInfo miniAppMetaInfo;
        JSONObject originData;
        if (miniAppFileDao != null && (miniAppMetaInfo = miniAppFileDao.metaInfo) != null && (originData = miniAppMetaInfo.getOriginData()) != null) {
            strOptString = originData.optString("version_state_json");
        } else {
            strOptString = null;
        }
        if (strOptString == null) {
            BdpLogger.e("XUtils", "getWebGLPackage failed, versionStateJson is null");
            return null;
        }
        try {
            String strOptString2 = miniAppFileDao.metaInfo.getOriginData().optString("version_state_json");
            if (strOptString2 == null) {
                strOptString2 = "";
            }
            String strOptString3 = new JSONObject(strOptString2).optString("webgl_package_android");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("webgl package info: ");
            sb.append(strOptString3);
            BdpLogger.i("XUtils", StringBuilderCache.release(sb));
            return (StarkWebGLPackage) JsonConverter.fromJson(strOptString3, StarkWebGLPackage.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.clo1.ut.xut", "gweglpac", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("getWebGLPackage failed, invalid json: ");
            sb2.append(e.getLocalizedMessage());
            BdpLogger.e("XUtils", StringBuilderCache.release(sb2));
            return null;
        }
    }

    public static boolean LJ(String appid) {
        boolean zOptBoolean;
        boolean zOptBoolean2;
        String strOptString;
        JSONObject settingJson;
        String strOptString2;
        Intrinsics.checkNotNullParameter(appid, "appid");
        JSONObject jSONObjectLIZ = LIZ(appid);
        if (jSONObjectLIZ != null) {
            zOptBoolean = jSONObjectLIZ.optBoolean("switch");
            zOptBoolean2 = jSONObjectLIZ.optBoolean("ab_switch");
        } else {
            zOptBoolean = false;
            zOptBoolean2 = false;
        }
        if (jSONObjectLIZ != null) {
            strOptString = jSONObjectLIZ.optString("ab_name");
        } else {
            strOptString = null;
        }
        String str = "";
        if (strOptString == null) {
            strOptString = "";
        }
        BdpHostSettingService bdpHostSettingService = (BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class);
        if (bdpHostSettingService != null && (settingJson = bdpHostSettingService.getSettingJson("sc_cloud_game_ab_app_id_list")) != null && (strOptString2 = settingJson.optString(strOptString)) != null) {
            str = strOptString2;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isEnableUseXGround allSwitch = ");
        sb.append(zOptBoolean);
        sb.append(" abSwitch = ");
        sb.append(zOptBoolean2);
        sb.append(" abName = ");
        sb.append(strOptString);
        sb.append(" abAppIdList = ");
        sb.append(str);
        sb.append(" abAppIdList.contains(appid)=");
        sb.append(StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) appid, false, 2, (Object) null));
        BdpLogger.i("XUtils", StringBuilderCache.release(sb));
        if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) appid, false, 2, (Object) null)) {
            return zOptBoolean2;
        }
        return zOptBoolean;
    }

    public static XPlayConfigInfo LJIIIIZZ(MiniAppFileDao miniAppFileDao) {
        boolean z;
        boolean z2;
        JSONObject value;
        try {
            new XPlayConfigInfo(false, "", false, -1, false, "", false);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("appId : ");
            sb.append(miniAppFileDao.metaInfo.appId);
            BdpLogger.i("XUtils", StringBuilderCache.release(sb));
            Lazy<JSONObject> lazy = MiniGameCloudSettings.LIZ;
            C481180InB c481180InBLIZ = C481170InA.LIZ(miniAppFileDao.metaInfo.appId);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("appCloudConfig : ");
            sb2.append(c481180InBLIZ);
            BdpLogger.i("XUtils", StringBuilderCache.release(sb2));
            String strOptString = miniAppFileDao.metaInfo.getOriginData().optString("cloud_game_settings");
            if (strOptString == null) {
                strOptString = "";
            }
            Object objFromJson = new Gson().fromJson(new JSONObject(strOptString).optString("xplay_config_info"), XPlayConfigInfo.class);
            Intrinsics.checkNotNullExpressionValue(objFromJson, "Gson().fromJson(configIn…ayConfigInfo::class.java)");
            XPlayConfigInfo xPlayConfigInfo = (XPlayConfigInfo) objFromJson;
            if (((XPlayConfigInfo) objFromJson).getEnableUseCloud() && c481180InBLIZ.LIZIZ) {
                z = true;
            } else {
                z = false;
            }
            xPlayConfigInfo.setCloudGame(z);
            XPlayConfigInfo xPlayConfigInfo2 = (XPlayConfigInfo) objFromJson;
            if (((XPlayConfigInfo) objFromJson).getEnableUseCloud() && (value = MiniGameCloudSettings.LIZ.getValue()) != null && value.optBoolean("totalSwitch")) {
                z2 = true;
            } else {
                z2 = false;
            }
            xPlayConfigInfo2.setEnableUseCloud(z2);
            ((XPlayConfigInfo) objFromJson).setOnlyCloud(true);
            ((XPlayConfigInfo) objFromJson).setBackScGameTimeOut(30000);
            ((XPlayConfigInfo) objFromJson).setNotCheckNewUser(true);
            return (XPlayConfigInfo) objFromJson;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.clo1.ut.xut", "parseXPlayConfigInfoForMiniGame", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("XUtils", Log.getStackTraceString(e));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("parseXplayConfigInfoForMiniGame error-->");
            sb3.append(e.getMessage());
            sb3.append(", metaInfo --> ");
            sb3.append(miniAppFileDao.metaInfo.appExtraJson);
            BdpLogger.e("XUtils", StringBuilderCache.release(sb3));
            return null;
        }
    }

    public static boolean LIZLLL(Context context, String appid) {
        int iOptInt;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appid, "appid");
        int effectiveConnectionType = TTNetInit.getEffectiveConnectionType();
        JSONObject jSONObjectLIZ = LIZ(appid);
        int iOptInt2 = -1;
        if (jSONObjectLIZ != null) {
            iOptInt = jSONObjectLIZ.optInt("min_connect_type", -1);
            iOptInt2 = jSONObjectLIZ.optInt("is_need_wifi", -1);
        } else {
            iOptInt = -1;
        }
        if (iOptInt2 > 0 && !LJI(context)) {
            BdpLogger.i("XUtils", "isConnectTypeReady not wifi");
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enable use minConnectTypeInt = ");
        sb.append(iOptInt);
        sb.append(" connectType = ");
        sb.append(effectiveConnectionType);
        BdpLogger.i("XUtils", StringBuilderCache.release(sb));
        if (iOptInt > 0 && effectiveConnectionType > 0 && effectiveConnectionType < iOptInt) {
            return false;
        }
        return true;
    }

    public static XPlayConfigInfo LJII(BdpAppContext appContext, MiniAppFileDao fileDao) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("parseXPlayConfigInfo--> originData == ");
            sb.append(fileDao.metaInfo.getOriginData());
            BdpLogger.i("XUtils", StringBuilderCache.release(sb));
            String strOptString = fileDao.metaInfo.getOriginData().optString("version_state_json");
            if (strOptString == null) {
                strOptString = "";
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("parseXPlayConfigInfo--> versionStateJsonStr == ");
            sb2.append(strOptString);
            BdpLogger.i("XUtils", StringBuilderCache.release(sb2));
            if (appContext.getAppInfo().isCloudNormalGame()) {
                XPlayConfigInfo xPlayConfigInfoLJIIIIZZ = LJIIIIZZ(fileDao);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("versionStateJsonStr is null parseXPlayConfigInfoForMiniGame-->");
                sb3.append(xPlayConfigInfoLJIIIIZZ);
                BdpLogger.i("XUtils", StringBuilderCache.release(sb3));
                return xPlayConfigInfoLJIIIIZZ;
            }
            Object objFromJson = new Gson().fromJson(new JSONObject(strOptString).optString("xplay_config_info"), XPlayConfigInfo.class);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("parseXPlayConfigInfo-->");
            sb4.append(objFromJson);
            BdpLogger.i("XUtils", StringBuilderCache.release(sb4));
            return (XPlayConfigInfo) objFromJson;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.clo1.ut.xut", "paxplconi", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("XUtils", Log.getStackTraceString(e));
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("parseXPlayConfigInfo error-->");
            sb5.append(e.getMessage());
            sb5.append(", metaInfo --> ");
            sb5.append(fileDao.metaInfo.appExtraJson);
            BdpLogger.e("XUtils", StringBuilderCache.release(sb5));
            return null;
        }
    }

    public static boolean LJFF(Context context, MiniAppFileDao fileDao) {
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        String str2 = "";
        if (C472290IXg.LIZIZ(fileDao).LIZIZ == GameEngine.UnityWebGL) {
            try {
                UnityJsModel unityJsModel = new UnityJsModel();
                unityJsModel.setWebGLPackage(LIZJ(fileDao));
                StarkWebGLPaths starkWebGLPaths = StarkWebGLPaths.INSTANCE;
                Context contextLIZ = C473470Iak.LIZ();
                Intrinsics.checkNotNullExpressionValue(contextLIZ, "getApplicationContext()");
                MiniAppMetaInfo miniAppMetaInfo = fileDao.metaInfo;
                starkWebGLPaths.init(contextLIZ, miniAppMetaInfo.appId, miniAppMetaInfo.getVersionType().name(), fileDao.metaInfo.version, unityJsModel, false);
                UnityWebGLResComm unityWebGLResComm = UnityWebGLResComm.INSTANCE;
                MiniAppMetaInfo miniAppMetaInfo2 = fileDao.metaInfo;
                if (miniAppMetaInfo2 != null && (str = miniAppMetaInfo2.appId) != null) {
                    str2 = str;
                }
                Map<String, String> downloadCacheInfo = unityWebGLResComm.readDownloadCacheInfo(C480980Imr.LIZIZ(starkWebGLPaths.getDataRootDir(str2), ".download_cache"));
                downloadCacheInfo.putAll(unityWebGLResComm.readDownloadCacheInfo(unityWebGLResComm.newJsCoreCacheHashPath()));
                StarkWebGLPackage starkWebGLPackageLIZJ = LIZJ(fileDao);
                Intrinsics.checkNotNull(starkWebGLPackageLIZJ);
                if (unityWebGLResComm.checkIfNeedDownload(downloadCacheInfo, "package.zip", starkWebGLPackageLIZJ.getUrl(), starkWebGLPackageLIZJ.getMd5(), true)) {
                    BdpLogger.i("XUtils", "imczy checkNeedDownloadWebglPkg: true");
                    return true;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.mi.clo1.ut.xut", "chneedowweb6pk", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                BdpLogger.e("XUtils", "imczy checkNeedDownloadWebglPkg: error ", e);
            }
        } else {
            String str3 = (String) C472370IXo.LIZ("bundlesV2", "");
            if (TextUtils.isEmpty(str3)) {
                BdpLogger.i("XUtils", "isNeedDownloadPkg: bundlesV2 is empty");
                return false;
            }
            SPackageInfo sPackageInfo = (SPackageInfo) GsonProtectorUtils.fromJson(new Gson(), DeflaterUtils.unzipString(str3), SPackageInfo.class);
            if (sPackageInfo == null) {
                BdpLogger.i("XUtils", "isNeedDownloadPkg: m_packagesInfo == null");
                return false;
            }
            SCBoxIniter.INSTANCE.initSCBox(context, fileDao.metaInfo.appId);
            C472300IXh c472300IXhLIZIZ = C472290IXg.LIZIZ(fileDao);
            GameEngineVersion gameEngineVersion = c472300IXhLIZIZ.LIZJ;
            GameInfo gameInfo = new GameInfo();
            gameInfo.setAppid(fileDao.metaInfo.appId);
            gameInfo.setVersion(fileDao.metaInfo.version);
            gameInfo.setVersionType(fileDao.metaInfo.getVersionType().name());
            gameInfo.setAccessTime(System.currentTimeMillis());
            gameInfo.setEngine(c472300IXhLIZIZ.LIZ);
            sPackageInfo.bindGameVersion(gameEngineVersion, gameInfo);
            List<SBundleInfo> list = sPackageInfo.bundles;
            Intrinsics.checkNotNull(list);
            ArrayList arrayList = new ArrayList(list.size());
            List<SBundleInfo> list2 = sPackageInfo.bundles;
            Intrinsics.checkNotNull(list2);
            for (SBundleInfo sBundleInfo : list2) {
                if (sBundleInfo.shouldDownloadByUseFile()) {
                    arrayList.add(sBundleInfo);
                }
            }
            BdpLogger.i("XUtils", "isNeedDownloadPkg: m_downloadList = " + arrayList.size());
            if (arrayList.size() > 0) {
                return true;
            }
        }
        return false;
    }
}
