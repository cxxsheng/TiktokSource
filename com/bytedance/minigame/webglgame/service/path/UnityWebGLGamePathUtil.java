package com.bytedance.minigame.webglgame.service.path;

import X.C483530Iqy;
import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.webglgame.storage.StarkWebGLPaths;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.base.path.PathUtil;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes4.dex */
public final class UnityWebGLGamePathUtil {
    public static final UnityWebGLGamePathUtil INSTANCE = new UnityWebGLGamePathUtil();
    public static final ConcurrentHashMap<DirType, String> mPathMap = new ConcurrentHashMap<>();

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DirType.values().length];
            try {
                iArr[DirType.DIR_TEMP.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.mi.web4.se.pat.UnityWebGLGamePathUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[DirType.DIR_USER.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.mi.web4.se.pat.UnityWebGLGamePathUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[DirType.DIR_PKG.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.b.mi.web4.se.pat.UnityWebGLGamePathUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private final boolean doubleCheckDir(File file) {
        if (file.exists()) {
            return true;
        }
        file.mkdirs();
        return file.exists();
    }

    private final String getAppId(BdpAppContext bdpAppContext) {
        String appId = bdpAppContext.getAppInfo().getAppId();
        if (appId == null) {
            return "";
        }
        return appId;
    }

    private final String getVersion(BdpAppContext bdpAppContext) {
        return bdpAppContext.getAppInfo().getVersion();
    }

    private final String getVersionType(BdpAppContext bdpAppContext) {
        return bdpAppContext.getAppInfo().getVersionType().name();
    }

    @JvmStatic
    public static final File getAppTempDir(String appId) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        File file = new File(StarkWebGLPaths.INSTANCE.getTempDir(appId));
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    @JvmStatic
    public static final File getAppUserDir(String appId) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        File file = new File(StarkWebGLPaths.INSTANCE.getUserDir(appId));
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    public final File getCurrentContextInstallDir(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        File file = new File(getDirPath(appContext, DirType.DIR_PKG));
        doubleCheckDir(file);
        return file;
    }

    public final File getCurrentContextTempDir(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        File file = new File(getDirPath(appContext, DirType.DIR_TEMP));
        doubleCheckDir(file);
        return file;
    }

    public final File getCurrentContextUserDir(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        File file = new File(getDirPath(appContext, DirType.DIR_USER));
        doubleCheckDir(file);
        return file;
    }

    public final boolean isDirCodeRootPath(BdpAppContext appContext, String schemePath) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(schemePath, "schemePath");
        return PathUtil.isPathEqualsOrStartsWithPrefix(toRealPath(appContext, schemePath), getDirPath(appContext, DirType.DIR_PKG));
    }

    public final boolean isParentDirExits(BdpAppContext appContext, String filePath) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        File parentFile = new File(toRealPath(appContext, filePath)).getParentFile();
        if (parentFile == null) {
            return false;
        }
        return parentFile.exists();
    }

    public final String getDirPath(BdpAppContext appContext, DirType dirType) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(dirType, "dirType");
        String str = mPathMap.get(dirType);
        if (str != null) {
            return str;
        }
        return getDirPath(getAppId(appContext), getVersionType(appContext), getVersion(appContext), dirType);
    }

    @JvmStatic
    public static final boolean isReadable(BdpAppContext appContext, File localFile) throws IOException {
        String schemeToAbsolutePath;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(localFile, "localFile");
        try {
            schemeToAbsolutePath = localFile.getCanonicalPath();
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.web4.se.pat.uni6", "isrea4", "java/io/IOException", ProfileManager.VERSION);
            BdpLogger.e("PathUtil", e);
        }
        if (TextUtils.isEmpty(schemeToAbsolutePath)) {
            return false;
        }
        UnityWebGLGamePathUtil unityWebGLGamePathUtil = INSTANCE;
        DirType dirType = DirType.DIR_USER;
        if (!TextUtils.equals(schemeToAbsolutePath, unityWebGLGamePathUtil.getDirPath(appContext, dirType))) {
            Intrinsics.checkNotNullExpressionValue(schemeToAbsolutePath, "schemeToAbsolutePath");
            StringBuilder sb = StringBuilderCache.get();
            sb.append(unityWebGLGamePathUtil.getDirPath(appContext, dirType));
            String str = File.separator;
            sb.append(str);
            if (!StringsKt__StringsJVMKt.startsWith$default(schemeToAbsolutePath, StringBuilderCache.release(sb), false, 2, null)) {
                DirType dirType2 = DirType.DIR_TEMP;
                if (!TextUtils.equals(schemeToAbsolutePath, unityWebGLGamePathUtil.getDirPath(appContext, dirType2))) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(unityWebGLGamePathUtil.getDirPath(appContext, dirType2));
                    sb2.append(str);
                    if (!StringsKt__StringsJVMKt.startsWith$default(schemeToAbsolutePath, StringBuilderCache.release(sb2), false, 2, null)) {
                        DirType dirType3 = DirType.DIR_PKG;
                        if (!TextUtils.equals(schemeToAbsolutePath, unityWebGLGamePathUtil.getDirPath(appContext, dirType3))) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append(unityWebGLGamePathUtil.getDirPath(appContext, dirType3));
                            sb3.append(str);
                            if (!StringsKt__StringsJVMKt.startsWith$default(schemeToAbsolutePath, StringBuilderCache.release(sb3), false, 2, null)) {
                                if (!StringsKt__StringsKt.contains$default((CharSequence) schemeToAbsolutePath, (CharSequence) "StarkContainer/WebGL", false, 2, (Object) null)) {
                                    return C483530Iqy.LIZ.LIZLLL(appContext, localFile);
                                }
                                return false;
                            }
                        }
                    }
                }
            }
        }
        return true;
    }

    public final boolean isWriteable(BdpAppContext appContext, File localFile) throws IOException {
        String schemeToAbsolutePath;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(localFile, "localFile");
        try {
            schemeToAbsolutePath = localFile.getCanonicalPath();
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.web4.se.pat.uni6", "iswri1", "java/io/IOException", ProfileManager.VERSION);
            BdpLogger.e("PathUtil", e);
        }
        if (TextUtils.isEmpty(schemeToAbsolutePath)) {
            return false;
        }
        DirType dirType = DirType.DIR_USER;
        if (!TextUtils.equals(schemeToAbsolutePath, getDirPath(appContext, dirType))) {
            Intrinsics.checkNotNullExpressionValue(schemeToAbsolutePath, "schemeToAbsolutePath");
            StringBuilder sb = StringBuilderCache.get();
            sb.append(getDirPath(appContext, dirType));
            String str = File.separator;
            sb.append(str);
            if (!StringsKt__StringsJVMKt.startsWith$default(schemeToAbsolutePath, StringBuilderCache.release(sb), false, 2, null)) {
                DirType dirType2 = DirType.DIR_PKG;
                if (!TextUtils.equals(schemeToAbsolutePath, getDirPath(appContext, dirType2))) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(getDirPath(appContext, dirType2));
                    sb2.append(str);
                    if (!StringsKt__StringsJVMKt.startsWith$default(schemeToAbsolutePath, StringBuilderCache.release(sb2), false, 2, null)) {
                        if (!StringsKt__StringsKt.contains$default((CharSequence) schemeToAbsolutePath, (CharSequence) "StarkContainer/WebGL", false, 2, (Object) null)) {
                            return C483530Iqy.LIZ.LJ(appContext, localFile);
                        }
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public final String toSchemePath(BdpAppContext appContext, String absolutePath) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(absolutePath, "absolutePath");
        try {
            if (TextUtils.isEmpty(absolutePath)) {
                return "";
            }
            DirType dirType = DirType.DIR_USER;
            if (StringsKt__StringsJVMKt.startsWith$default(absolutePath, getDirPath(appContext, dirType), false, 2, null)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("scfile://user");
                String strSubstring = absolutePath.substring(getDirPath(appContext, dirType).length());
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                sb.append(strSubstring);
                return StringBuilderCache.release(sb);
            }
            DirType dirType2 = DirType.DIR_TEMP;
            if (StringsKt__StringsJVMKt.startsWith$default(absolutePath, getDirPath(appContext, dirType2), false, 2, null)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("scfile://temp");
                String strSubstring2 = absolutePath.substring(getDirPath(appContext, dirType2).length());
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                sb2.append(strSubstring2);
                return StringBuilderCache.release(sb2);
            }
            DirType dirType3 = DirType.DIR_PKG;
            if (StringsKt__StringsJVMKt.startsWith$default(absolutePath, getDirPath(appContext, dirType3), false, 2, null)) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("scfile://pkg");
                String strSubstring3 = absolutePath.substring(getDirPath(appContext, dirType3).length());
                Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
                sb3.append(strSubstring3);
                return StringBuilderCache.release(sb3);
            }
            return absolutePath;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.mi.web4.se.pat.uni6", "tschpat", "java/lang/Throwable", ProfileManager.VERSION);
            BdpLogger.e("PathUtil", th);
            return "";
        }
    }

    @JvmStatic
    public static final String toRealPath(BdpAppContext appContext, String schemePath) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(schemePath, "schemePath");
        try {
            if (TextUtils.isEmpty(schemePath)) {
                return INSTANCE.getDirPath(appContext, DirType.DIR_PKG);
            }
            if (StringsKt__StringsJVMKt.startsWith$default(schemePath, "scfile://user", false, 2, null)) {
                UnityWebGLGamePathUtil unityWebGLGamePathUtil = INSTANCE;
                return unityWebGLGamePathUtil.getRealFilePath(schemePath, unityWebGLGamePathUtil.getDirPath(appContext, DirType.DIR_USER), "scfile://user");
            }
            if (StringsKt__StringsJVMKt.startsWith$default(schemePath, "scfile://temp", false, 2, null)) {
                UnityWebGLGamePathUtil unityWebGLGamePathUtil2 = INSTANCE;
                return unityWebGLGamePathUtil2.getRealFilePath(schemePath, unityWebGLGamePathUtil2.getDirPath(appContext, DirType.DIR_TEMP), "scfile://temp");
            }
            if (StringsKt__StringsJVMKt.startsWith$default(schemePath, "scfile://pkg", false, 2, null)) {
                UnityWebGLGamePathUtil unityWebGLGamePathUtil3 = INSTANCE;
                return unityWebGLGamePathUtil3.getRealFilePath(schemePath, unityWebGLGamePathUtil3.getDirPath(appContext, DirType.DIR_PKG), "scfile://pkg");
            }
            if (StringsKt__StringsJVMKt.startsWith$default(schemePath, "ttfile://", false, 2, null)) {
                return C483530Iqy.LIZ.LJFF(appContext, schemePath);
            }
            if (!StringsKt__StringsJVMKt.startsWith$default(schemePath, "http", false, 2, null)) {
                UnityWebGLGamePathUtil unityWebGLGamePathUtil4 = INSTANCE;
                DirType dirType = DirType.DIR_PKG;
                if (!StringsKt__StringsJVMKt.startsWith$default(schemePath, unityWebGLGamePathUtil4.getDirPath(appContext, dirType), false, 2, null) && !StringsKt__StringsJVMKt.startsWith$default(schemePath, unityWebGLGamePathUtil4.getDirPath(appContext, DirType.DIR_USER), false, 2, null) && !StringsKt__StringsJVMKt.startsWith$default(schemePath, unityWebGLGamePathUtil4.getDirPath(appContext, DirType.DIR_TEMP), false, 2, null)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(unityWebGLGamePathUtil4.getDirPath(appContext, dirType));
                    sb.append(File.separator);
                    sb.append(schemePath);
                    return StringBuilderCache.release(sb);
                }
                return schemePath;
            }
            return schemePath;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.mi.web4.se.pat.uni6", "trea1pat", "java/lang/Throwable", ProfileManager.VERSION);
            BdpLogger.e("PathUtil", th);
            return "";
        }
    }

    @JvmStatic
    public static final File getAppPkgDir(String appId, String versionType, String version) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(versionType, "versionType");
        Intrinsics.checkNotNullParameter(version, "version");
        File file = new File(StarkWebGLPaths.INSTANCE.getPackageDir(appId, versionType, version));
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    private final String getRealFilePath(String str, String str2, String str3) {
        String strSubstring = str.substring(str3.length());
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        if (!TextUtils.isEmpty(strSubstring)) {
            String separator = File.separator;
            Intrinsics.checkNotNullExpressionValue(separator, "separator");
            if (StringsKt__StringsJVMKt.startsWith$default(strSubstring, separator, false, 2, null)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str2);
                String strSubstring2 = str.substring(str3.length());
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                sb.append(strSubstring2);
                return StringBuilderCache.release(sb);
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str2);
        sb2.append(File.separator);
        String strSubstring3 = str.substring(str3.length());
        Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
        sb2.append(strSubstring3);
        return StringBuilderCache.release(sb2);
    }

    private final String getDirPath(String str, String str2, String str3, DirType dirType) {
        String canonicalPath;
        File appTempDir;
        ConcurrentHashMap<DirType, String> concurrentHashMap = mPathMap;
        String str4 = concurrentHashMap.get(dirType);
        if (str4 != null) {
            return str4;
        }
        synchronized (this) {
            canonicalPath = concurrentHashMap.get(dirType);
            if (canonicalPath == null) {
                int i = WhenMappings.$EnumSwitchMapping$0[dirType.ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i == 3) {
                            appTempDir = getAppPkgDir(str, str2, str3);
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                    } else {
                        appTempDir = getAppUserDir(str);
                    }
                } else {
                    appTempDir = getAppTempDir(str);
                }
                try {
                    canonicalPath = appTempDir.getCanonicalPath();
                    if (INSTANCE.doubleCheckDir(appTempDir)) {
                        concurrentHashMap.put(dirType, canonicalPath);
                    } else {
                        BdpLogger.e("PathUtil", "dir not exist", dirType.getValue(), canonicalPath);
                    }
                } catch (IOException e) {
                    CatcherTrace.reportThrowable(e, "c.b.mi.web4.se.pat.uni6", "gdirpat", "java/io/IOException", ProfileManager.VERSION);
                    BdpLogger.e("PathUtil", e);
                    return "";
                }
            }
            if (canonicalPath == null) {
                canonicalPath = "";
            }
        }
        return canonicalPath;
    }

    @JvmStatic
    public static final String toRealPath(String appId, String versionType, String version, String schemePath) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(versionType, "versionType");
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(schemePath, "schemePath");
        try {
            if (TextUtils.isEmpty(schemePath)) {
                return INSTANCE.getDirPath(appId, versionType, version, DirType.DIR_PKG);
            }
            if (StringsKt__StringsJVMKt.startsWith$default(schemePath, "scfile://user", false, 2, null)) {
                UnityWebGLGamePathUtil unityWebGLGamePathUtil = INSTANCE;
                return unityWebGLGamePathUtil.getRealFilePath(schemePath, unityWebGLGamePathUtil.getDirPath(appId, versionType, version, DirType.DIR_USER), "scfile://user");
            }
            if (StringsKt__StringsJVMKt.startsWith$default(schemePath, "scfile://temp", false, 2, null)) {
                UnityWebGLGamePathUtil unityWebGLGamePathUtil2 = INSTANCE;
                return unityWebGLGamePathUtil2.getRealFilePath(schemePath, unityWebGLGamePathUtil2.getDirPath(appId, versionType, version, DirType.DIR_TEMP), "scfile://temp");
            }
            if (StringsKt__StringsJVMKt.startsWith$default(schemePath, "scfile://pkg", false, 2, null)) {
                UnityWebGLGamePathUtil unityWebGLGamePathUtil3 = INSTANCE;
                return unityWebGLGamePathUtil3.getRealFilePath(schemePath, unityWebGLGamePathUtil3.getDirPath(appId, versionType, version, DirType.DIR_PKG), "scfile://pkg");
            }
            if (!StringsKt__StringsJVMKt.startsWith$default(schemePath, "http", false, 2, null)) {
                UnityWebGLGamePathUtil unityWebGLGamePathUtil4 = INSTANCE;
                DirType dirType = DirType.DIR_PKG;
                if (!StringsKt__StringsJVMKt.startsWith$default(schemePath, unityWebGLGamePathUtil4.getDirPath(appId, versionType, version, dirType), false, 2, null) && !StringsKt__StringsJVMKt.startsWith$default(schemePath, unityWebGLGamePathUtil4.getDirPath(appId, versionType, version, DirType.DIR_USER), false, 2, null) && !StringsKt__StringsJVMKt.startsWith$default(schemePath, unityWebGLGamePathUtil4.getDirPath(appId, versionType, version, DirType.DIR_TEMP), false, 2, null)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(unityWebGLGamePathUtil4.getDirPath(appId, versionType, version, dirType));
                    sb.append(File.separator);
                    sb.append(schemePath);
                    return StringBuilderCache.release(sb);
                }
                return schemePath;
            }
            return schemePath;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.mi.web4.se.pat.uni6", "trea1pat", "java/lang/Throwable", ProfileManager.VERSION);
            BdpLogger.e("PathUtil", th);
            return "";
        }
    }
}
