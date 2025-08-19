package com.bytedance.minigame.nativegame.pipeline;

import X.AbstractC481060Imz;
import X.C472300IXh;
import X.C472330IXk;
import X.C472370IXo;
import X.C480980Imr;
import X.C481050Imy;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaInfo;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.minigame.merge.miniapphost.ubasicbase.stark.common.engine.GameEngine;
import com.minigame.merge.miniapphost.ubasicbase.stark.common.engine.GameEngineVersion;
import java.io.File;
import java.util.Map;

/* loaded from: classes4.dex */
public class StarkLauncherHelper {
    public static String TAG = "StarkLauncherHelper";

    public static String getPackageName(MiniAppFileDao miniAppFileDao) {
        String str = (String) C472370IXo.LIZ("package", "");
        if (str.isEmpty()) {
            return miniAppFileDao.metaInfo.appId;
        }
        return str;
    }

    public static void setupIfPreviewRuntime(String str, File file) {
        if (str.equals("preview") && file != null && file.exists()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
        }
    }

    public static StarkLocations generateStarkLocationsBeforeDownload(MiniAppFileDao miniAppFileDao, C472300IXh c472300IXh) {
        String packageName = getPackageName(miniAppFileDao);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(packageName);
        sb.append(".uc");
        String strRelease = StringBuilderCache.release(sb);
        if (c472300IXh.LIZIZ == GameEngine.Unreal4) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(packageName);
            sb2.append(".zip");
            strRelease = StringBuilderCache.release(sb2);
        }
        MiniAppMetaInfo miniAppMetaInfo = miniAppFileDao.metaInfo;
        String str = miniAppMetaInfo.appId;
        String str2 = miniAppMetaInfo.version;
        String strName = miniAppMetaInfo.getVersionType().name();
        Map<String, AbstractC481060Imz> map = C481050Imy.LIZ;
        GameEngineVersion gameEngineVersion = c472300IXh.LIZJ;
        return generateStarkLocationsBeforeDownload(miniAppFileDao, c472300IXh.LIZJ, C481050Imy.LIZIZ(gameEngineVersion, str, str2, strName, C481050Imy.LJIILIIL(gameEngineVersion, str, str2, strName), strRelease), "");
    }

    public static StarkLocations generateStarkLocationsBeforeDownload(MiniAppFileDao miniAppFileDao, GameEngineVersion gameEngineVersion, String str, String str2) {
        String strName = SchemaInfo.VersionType.current.name();
        MiniAppMetaInfo miniAppMetaInfo = miniAppFileDao.metaInfo;
        String str3 = miniAppMetaInfo.appId;
        String str4 = miniAppMetaInfo.version;
        SchemaInfo schemaInfo = miniAppFileDao.schema;
        if (schemaInfo != null) {
            strName = schemaInfo.getVersionType().name();
        }
        String str5 = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AppInfo:");
        sb.append(str3);
        sb.append(" version=");
        sb.append(str4);
        sb.append(" ,versiontype=");
        sb.append(strName);
        sb.append(" engineFolder= ");
        sb.append(str2);
        BdpLogger.i(str5, StringBuilderCache.release(sb));
        File file = new File(str);
        String strLJI = C481050Imy.LJI(gameEngineVersion, str3, str4, strName);
        String strLJFF = C481050Imy.LJFF(gameEngineVersion, str3, str4, strName);
        String strLJII = C481050Imy.LJII(gameEngineVersion, str3, str4, strName);
        String strLIZ = C481050Imy.LIZ(gameEngineVersion, str3, str4, strName);
        String[] strArrLJIIL = C481050Imy.LJIIL(gameEngineVersion, str3, str4, strName);
        if (!TextUtils.isEmpty(str2) && !strArrLJIIL[0].endsWith(str2)) {
            strArrLJIIL[0] = String.format("%s/%s", strArrLJIIL[0], str2);
        }
        if (C472330IXk.LIZ(miniAppFileDao)) {
            file = C472330IXk.LIZJ();
            strName = "local";
            strLJI = C481050Imy.LJI(gameEngineVersion, str3, str4, "local");
            strLJFF = C481050Imy.LJFF(gameEngineVersion, str3, str4, "local");
            strLJII = C481050Imy.LJII(gameEngineVersion, str3, str4, "local");
            strLIZ = C481050Imy.LIZ(gameEngineVersion, str3, str4, "local");
            strArrLJIIL = C481050Imy.LJIIL(gameEngineVersion, str3, str4, "local");
        }
        if (gameEngineVersion == GameEngineVersion.UnityInstantGame_0_1_5a) {
            strLJII = C480980Imr.LIZIZ(strLJII, str4);
        }
        String str6 = TAG;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("use apk ");
        sb2.append(file.getPath());
        BdpLogger.i(str6, StringBuilderCache.release(sb2));
        String str7 = TAG;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("libraryPath:");
        sb3.append(C481050Imy.LIZJ(strArrLJIIL));
        BdpLogger.i(str7, StringBuilderCache.release(sb3));
        StarkLocations starkLocations = new StarkLocations();
        starkLocations.apkPath = file.getPath();
        starkLocations.libraryPath = C481050Imy.LIZJ(strArrLJIIL);
        starkLocations.filePath = strLJII;
        starkLocations.cachePath = strLIZ;
        starkLocations.extFilePath = strLJI;
        starkLocations.extCachePath = strLJFF;
        starkLocations.packageName = str3;
        starkLocations.versionType = strName;
        return starkLocations;
    }
}
