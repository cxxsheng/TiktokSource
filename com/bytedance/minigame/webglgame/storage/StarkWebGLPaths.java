package com.bytedance.minigame.webglgame.storage;

import X.C472260IXd;
import X.C480980Imr;
import X.C491680J9v;
import android.app.Application;
import android.content.Context;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.host.IMglHostAppService;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.minigame.webglgame.debug.StarkDebugUtil;
import com.bytedance.minigame.webglgame.debug.StarkWebGLLocalDebug;
import com.bytedance.minigame.webglgame.model.UnityJsModel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.base.file.transfer.WebGLUserDirTransferManager;
import com.tt.miniapp.base.path.PathUtil;
import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* loaded from: classes4.dex */
public final class StarkWebGLPaths {
    public static String engineRootDir;
    public static String externalJsCoreDir;
    public static String localTestDir;
    public static String localTestPackageDir;
    public static final StarkWebGLPaths INSTANCE = new StarkWebGLPaths();
    public static final Regex WEBGL_ID_REGEX = new Regex("tt[a-z0-9]+");
    public static final Map<String, String> filesRootDirs = new LinkedHashMap();
    public static final Map<String, String> cacheRootDirs = new LinkedHashMap();
    public static final Map<String, String> externalFilesDirs = new LinkedHashMap();

    public final String getLocalTestDir() {
        String str = localTestDir;
        if (str == null) {
            return "";
        }
        return str;
    }

    public final String getGodotJsCoreDir() {
        String str = engineRootDir;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("engineRootDir");
            str = null;
        }
        return C480980Imr.LIZIZ(str, "jscore_godot");
    }

    public final String getLibraryDir() {
        String str = engineRootDir;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("engineRootDir");
            str = null;
        }
        return C480980Imr.LIZIZ(str, "libs");
    }

    public final String getJsCoreDir() {
        String str = externalJsCoreDir;
        if (str != null && str.length() != 0) {
            String str2 = externalJsCoreDir;
            Intrinsics.checkNotNull(str2);
            return str2;
        }
        String str3 = engineRootDir;
        if (str3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("engineRootDir");
            str3 = null;
        }
        return C480980Imr.LIZIZ(str3, "jscore");
    }

    public final List<String> getAllWebGLAppIds() {
        File[] fileArrListFiles;
        Context applicationContext = HostAppInfoUtil.getHostApplication().getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getHostApplication().applicationContext");
        init(applicationContext);
        String str = engineRootDir;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("engineRootDir");
            str = null;
        }
        File file = new File(str);
        if (file.exists() && (fileArrListFiles = file.listFiles(new FilenameFilter() { // from class: com.bytedance.minigame.webglgame.storage.StarkWebGLPaths$getAllWebGLAppIds$2$1
            @Override // java.io.FilenameFilter
            public final boolean accept(File file2, String name) {
                File[] fileArrListFiles2;
                Regex regex = StarkWebGLPaths.WEBGL_ID_REGEX;
                Intrinsics.checkNotNullExpressionValue(name, "name");
                if (regex.matchEntire(name) == null) {
                    return false;
                }
                String str2 = StarkWebGLPaths.engineRootDir;
                if (str2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("engineRootDir");
                    str2 = null;
                }
                File file3 = new File(C480980Imr.LIZIZ(str2, name, "current", "package"));
                if (!file3.exists() || (fileArrListFiles2 = file3.listFiles()) == null || fileArrListFiles2.length == 0) {
                    return false;
                }
                return true;
            }
        })) != null) {
            ArrayList arrayList = new ArrayList(fileArrListFiles.length);
            for (File file2 : fileArrListFiles) {
                arrayList.add(file2.getName());
            }
            List<String> list = CollectionsKt___CollectionsKt.toList(arrayList);
            if (list != null) {
                return list;
            }
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public final void setLocalTestPackageDir(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        localTestPackageDir = path;
    }

    public final String getCacheRootDir(String appId) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        String str = cacheRootDirs.get(appId);
        if (str == null) {
            return "";
        }
        return str;
    }

    public final String getDataRootDir(String appid) {
        Intrinsics.checkNotNullParameter(appid, "appid");
        String str = filesRootDirs.get(appid);
        if (str == null) {
            return "";
        }
        return str;
    }

    public final String getExeternalFilesDir(String appId) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        String str = externalFilesDirs.get(appId);
        if (str == null) {
            return "";
        }
        return str;
    }

    public final String getJsCoreCacheDir(String cacheName) {
        Intrinsics.checkNotNullParameter(cacheName, "cacheName");
        String str = engineRootDir;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("engineRootDir");
            str = null;
        }
        return C480980Imr.LIZIZ(str, cacheName);
    }

    public final String getTempDir(String appId) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        return C480980Imr.LIZIZ(getCacheRootDir(appId), "temp");
    }

    public final void init(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (engineRootDir == null) {
            String absolutePath = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context).getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath, "context.filesDir.absolutePath");
            engineRootDir = C480980Imr.LIZIZ(absolutePath, "StarkContainer/WebGL");
        }
    }

    public final void cleanTempDir(String appId) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("begin clean ");
            sb.append(getTempDir(appId));
            sb.append(" done.");
            BdpLogger.d("StarkWebGLPaths", StringBuilderCache.release(sb));
            C491680J9v.LIZLLL(new File(getTempDir(appId)));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("clean ");
            sb2.append(getTempDir(appId));
            sb2.append(" done.");
            BdpLogger.d("StarkWebGLPaths", StringBuilderCache.release(sb2));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.web4.sto1.sta25", "cle1tem1dir", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public final String getUserDir(String appId) throws IOException {
        Intrinsics.checkNotNullParameter(appId, "appId");
        WebGLUserDirTransferManager.LIZ.getClass();
        if (WebGLUserDirTransferManager.LIZIZ(appId) && WebGLUserDirTransferManager.LIZJ(appId)) {
            Application hostApplication = ((IMglHostAppService) BdpManager.getInst().getService(IMglHostAppService.class)).getHostApplication();
            Intrinsics.checkNotNullExpressionValue(hostApplication, "getInst().getService(IMg…ass.java).hostApplication");
            String canonicalPath = PathUtil.getAppUserDir(hostApplication, appId).getCanonicalPath();
            Intrinsics.checkNotNullExpressionValue(canonicalPath, "getAppUserDir(app, appId).canonicalPath");
            return canonicalPath;
        }
        return C480980Imr.LIZIZ(getDataRootDir(appId), "user");
    }

    private final String getExternalCacheDir(Context context) {
        String strCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageState;
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir;
        try {
            strCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageState = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageState();
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageState, "{\n            Environmen…lStorageState()\n        }");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.web4.sto1.sta25", "gext2cadir", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            strCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageState = "";
        }
        if (Intrinsics.areEqual("mounted", strCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageState)) {
            fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(context);
        } else {
            fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir = null;
        }
        if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir == null) {
            try {
                fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir = new File(new File(new File(new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory(), "Android"), "data"), context.getPackageName()), "cache");
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.mi.web4.sto1.sta25", "gext2cadir", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e("StarkWebGLPaths", "Environment.getExternalStorageDirectory exception", e2);
                fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(context);
                if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir != null && !fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir.exists()) {
                    BdpLogger.i("StarkWebGLPaths", "fallback get external cache dir result", Boolean.valueOf(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir.mkdirs()));
                }
            }
        }
        if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir == null) {
            String absolutePath = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(context).getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath, "{\n            context.ca…ir.absolutePath\n        }");
            return absolutePath;
        }
        String absolutePath2 = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath2, "{\n            appDir.absolutePath\n        }");
        return absolutePath2;
    }

    public final String getAppIdRoot(String appId, String versionType) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(versionType, "versionType");
        String absolutePath = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(HostAppInfoUtil.getHostApplication()).getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "app.filesDir.absolutePath");
        return C480980Imr.LIZIZ(absolutePath, "StarkContainer/WebGL", appId, versionType);
    }

    public final String getPackageDir(String appId, String versionType, String version) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(versionType, "versionType");
        Intrinsics.checkNotNullParameter(version, "version");
        String str = localTestPackageDir;
        if (str != null && str.length() != 0 && C491680J9v.LJI(localTestPackageDir)) {
            String str2 = localTestPackageDir;
            Intrinsics.checkNotNull(str2);
            return str2;
        }
        return C480980Imr.LIZIZ(getDataRootDir(appId), "package", version);
    }

    public final void init(Context context, String appId, String versionType, String version, UnityJsModel unityJsModel, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(versionType, "versionType");
        Intrinsics.checkNotNullParameter(version, "version");
        init(context);
        String strLIZIZ = engineRootDir;
        if (strLIZIZ == null) {
            Intrinsics.throwUninitializedPropertyAccessException("engineRootDir");
            strLIZIZ = null;
        }
        if (unityJsModel != null && StarkDebugUtil.INSTANCE.isDebugMode(unityJsModel) && StarkWebGLLocalDebug.INSTANCE.getUseExternalStorage()) {
            File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(context, null);
            if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir != null) {
                String absolutePath = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir.getAbsolutePath();
                Intrinsics.checkNotNullExpressionValue(absolutePath, "it.absolutePath");
                strLIZIZ = C480980Imr.LIZIZ(absolutePath, "StarkContainer/WebGL");
            }
            externalJsCoreDir = C480980Imr.LIZIZ(strLIZIZ, "jscore");
        }
        filesRootDirs.put(appId, C480980Imr.LIZIZ(strLIZIZ, appId, versionType));
        cacheRootDirs.put(appId, C480980Imr.LIZIZ(getExternalCacheDir(context), "StarkContainer/WebGL", appId, versionType));
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(context, null);
        if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir2 != null) {
            String absolutePath2 = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir2.getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath2, "it.absolutePath");
            localTestDir = C480980Imr.LIZIZ(absolutePath2, "StarkContainer/WebGL", appId, "local");
            Map<String, String> map = externalFilesDirs;
            String absolutePath3 = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir2.getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath3, "it.absolutePath");
            map.put(appId, C480980Imr.LIZIZ(absolutePath3, "StarkContainer/WebGL", appId));
        }
        C472260IXd.LIZLLL(C480980Imr.LIZIZ(getDataRootDir(appId), "package"), appId, versionType, version, z);
        C491680J9v.LJ(C480980Imr.LIZIZ(getDataRootDir(appId), ".download_cache"));
    }
}
