package com.tt.miniapp.base.path;

import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.service.protocol.path.PathService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;

/* loaded from: classes4.dex */
public final class PathServiceImpl extends PathService {
    public static final Companion Companion = new Companion();
    public final ConcurrentHashMap<DirType, String> mPathMap;

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DirType.values().length];
            try {
                iArr[DirType.DIR_TEMP.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.ba.pat.PathServiceImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[DirType.DIR_USER.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.tt.m.ba.pat.PathServiceImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[DirType.DIR_CODE_ROOT.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.tt.m.ba.pat.PathServiceImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[DirType.DIR_SDCARD_ROOT.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
                CatcherTrace.reportThrowable(e4, "c.tt.m.ba.pat.PathServiceImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @JvmStatic
    public static final String getDirPath(Context context, MetaInfo metaInfo, DirType dirType) {
        return Companion.getDirPath(context, metaInfo, dirType);
    }

    @JvmStatic
    public static final String getRealFilePath(String str, String str2, String str3) {
        return Companion.getRealFilePath(str, str2, str3);
    }

    @JvmStatic
    public static final boolean isReadable(Context context, MetaInfo metaInfo, File file) {
        return Companion.isReadable(context, metaInfo, file);
    }

    @JvmStatic
    public static final String toRealPath(Context context, MetaInfo metaInfo, String str) {
        return Companion.toRealPath(context, metaInfo, str);
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.path.PathService
    public boolean getUserDirStrategy() {
        return true;
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    private final IAppInfo getAppInfo() {
        return getAppContext().getAppInfo();
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.path.PathService
    public File getCurrentContextInstallDir() {
        File file = new File(getDirPath(DirType.DIR_CODE_ROOT));
        doubleCheckDir(file);
        return file;
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.path.PathService
    public File getCurrentContextTempDir() {
        File file = new File(getDirPath(DirType.DIR_TEMP));
        doubleCheckDir(file);
        return file;
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.path.PathService
    public File getCurrentContextUserDir() {
        File file = new File(getDirPath(DirType.DIR_USER));
        doubleCheckDir(file);
        return file;
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.path.PathService
    public void preHot() {
        getDirPath(DirType.DIR_TEMP);
        getDirPath(DirType.DIR_USER);
        getDirPath(DirType.DIR_CODE_ROOT);
        getDirPath(DirType.DIR_SDCARD_ROOT);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PathServiceImpl(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.mPathMap = new ConcurrentHashMap<>();
    }

    private final boolean doubleCheckDir(File file) {
        if (file.exists()) {
            return true;
        }
        file.mkdirs();
        return file.exists();
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.path.PathService
    public boolean isDirCodeRootPath(String schemePath) {
        Intrinsics.checkNotNullParameter(schemePath, "schemePath");
        return PathUtil.isPathEqualsOrStartsWithPrefix(toRealPath(schemePath), getDirPath(DirType.DIR_CODE_ROOT));
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.path.PathService
    public boolean isParentDirExists(String filePath) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        File parentFile = new File(toRealPath(filePath)).getParentFile();
        if (parentFile == null) {
            return false;
        }
        return parentFile.exists();
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.path.PathService
    public void syncExtractFile(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        String schemePath = toSchemePath(path);
        AbsPkgSource absPkgSource = (AbsPkgSource) getAppContext().getService(AbsPkgSource.class);
        if (absPkgSource.syncFindFile(schemePath) != null) {
            absPkgSource.syncExtractFile(schemePath);
        }
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.path.PathService
    public boolean isReadable(String schemePath) {
        Intrinsics.checkNotNullParameter(schemePath, "schemePath");
        if (PathUtil.isLocalTTFileSchemePath(schemePath) && !PathUtil.isLegalTTFilePath(schemePath)) {
            return false;
        }
        return isReadable(new File(toRealPath(schemePath)));
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.path.PathService
    public boolean isWritable(File localFile) throws IOException {
        String path;
        Intrinsics.checkNotNullParameter(localFile, "localFile");
        try {
            path = localFile.getCanonicalPath();
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.ba.pat.pat1", "iswri", "java/io/IOException", ProfileManager.VERSION);
            BdpLogger.printStacktrace(e);
        }
        if (TextUtils.isEmpty(path)) {
            return false;
        }
        String dirPath = getDirPath(DirType.DIR_USER);
        Intrinsics.checkNotNullExpressionValue(path, "path");
        if (!PathUtil.isPathEqualsOrStartsWithPrefix(path, dirPath)) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.path.PathService
    public boolean isReadable(File localFile) throws IOException {
        String path;
        Intrinsics.checkNotNullParameter(localFile, "localFile");
        try {
            path = localFile.getCanonicalPath();
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.ba.pat.pat1", "isrea4", "java/io/IOException", ProfileManager.VERSION);
            BdpLogger.printStacktrace(e);
        }
        if (TextUtils.isEmpty(path)) {
            return false;
        }
        String dirPath = getDirPath(DirType.DIR_USER);
        Intrinsics.checkNotNullExpressionValue(path, "path");
        if (PathUtil.isPathEqualsOrStartsWithPrefix(path, dirPath) || PathUtil.isPathEqualsOrStartsWithPrefix(path, getDirPath(DirType.DIR_TEMP))) {
            return true;
        }
        if (!PathUtil.isPathEqualsOrStartsWithPrefix(path, getDirPath(DirType.DIR_CODE_ROOT))) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.path.PathService
    public boolean isWritable(String schemePath) {
        Intrinsics.checkNotNullParameter(schemePath, "schemePath");
        if (PathUtil.isLocalTTFileSchemePath(schemePath) && !PathUtil.isLegalTTFilePath(schemePath)) {
            return false;
        }
        return isWritable(new File(toRealPath(schemePath)));
    }

    private final String getDirPath(DirType dirType) {
        File appTempDir;
        String str = this.mPathMap.get(dirType);
        if (str != null) {
            return str;
        }
        synchronized (this) {
            String canonicalPath = this.mPathMap.get(dirType);
            if (canonicalPath == null) {
                Application applicationContext = getAppContext().getApplicationContext();
                IAppInfo appInfo = getAppInfo();
                String appId = appInfo.getAppId();
                if (appId == null) {
                    return "";
                }
                int i = WhenMappings.$EnumSwitchMapping$0[dirType.ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i == 4) {
                                appTempDir = PathUtil.getExternalSDCardRootDir(applicationContext);
                            } else {
                                throw new NoWhenBranchMatchedException();
                            }
                        } else if (appInfo.getMetaInfo() != null && appInfo.getVersionCode() != 0) {
                            appTempDir = PathUtil.getAppInstallDir(applicationContext, appId, appInfo.getVersionCode());
                        } else {
                            appTempDir = null;
                        }
                    } else {
                        appTempDir = PathUtil.getAppUserDir(applicationContext, appId);
                    }
                } else {
                    appTempDir = PathUtil.getAppTempDir(applicationContext, appId);
                }
                if (appTempDir == null) {
                    return "";
                }
                try {
                    canonicalPath = appTempDir.getCanonicalPath();
                    if (doubleCheckDir(appTempDir)) {
                        this.mPathMap.put(dirType, canonicalPath);
                    } else {
                        DebugUtil.outputError("PathService", "dir not exist", dirType.getValue(), canonicalPath);
                        PathServiceMonitorUtil.INSTANCE.monitorDirNotExist(getAppContext(), dirType.getValue(), canonicalPath);
                    }
                } catch (IOException e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.ba.pat.pat1", "gdirpat", "java/io/IOException", ProfileManager.VERSION);
                    BdpLogger.printStacktrace(e);
                    PathServiceMonitorUtil pathServiceMonitorUtil = PathServiceMonitorUtil.INSTANCE;
                    BdpAppContext appContext = getAppContext();
                    String absolutePath = appTempDir.getAbsolutePath();
                    if (absolutePath == null) {
                        absolutePath = "";
                    }
                    pathServiceMonitorUtil.monitorInvalidFilePath(appContext, absolutePath, dirType);
                    return "";
                }
            }
            if (canonicalPath == null) {
                canonicalPath = "";
            }
            return canonicalPath;
        }
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.path.PathService
    public String toRealPath(String schemePath) throws JSONException {
        Intrinsics.checkNotNullParameter(schemePath, "schemePath");
        try {
            if (TextUtils.isEmpty(schemePath)) {
                return getDirPath(DirType.DIR_CODE_ROOT);
            }
            if (PathUtil.isPathEqualsOrStartsWithPrefix(schemePath, "ttfile://user")) {
                return Companion.getRealFilePath(schemePath, getDirPath(DirType.DIR_USER), "ttfile://user");
            }
            if (PathUtil.isPathEqualsOrStartsWithPrefix(schemePath, "ttfile://temp")) {
                return Companion.getRealFilePath(schemePath, getDirPath(DirType.DIR_TEMP), "ttfile://temp");
            }
            if (!StringsKt__StringsJVMKt.startsWith$default(schemePath, "http", false, 2, null) && !StringsKt__StringsJVMKt.startsWith$default(schemePath, getDirPath(DirType.DIR_CODE_ROOT), false, 2, null) && !StringsKt__StringsJVMKt.startsWith$default(schemePath, getDirPath(DirType.DIR_USER), false, 2, null) && !StringsKt__StringsJVMKt.startsWith$default(schemePath, getDirPath(DirType.DIR_TEMP), false, 2, null) && !StringsKt__StringsJVMKt.startsWith$default(schemePath, getDirPath(DirType.DIR_SDCARD_ROOT), false, 2, null)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(getDirPath(DirType.DIR_CODE_ROOT));
                sb.append(File.separator);
                sb.append(schemePath);
                return StringBuilderCache.release(sb);
            }
            return schemePath;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.tt.m.ba.pat.pat1", "trea1pat", "java/lang/Throwable", ProfileManager.VERSION);
            BdpLogger.printStacktrace(th);
            PathServiceMonitorUtil.INSTANCE.monitorConvertPathError(getAppContext(), "schemeToReal", th);
            return "";
        }
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.path.PathService
    public String toSchemePath(String absolutePath) throws JSONException {
        Intrinsics.checkNotNullParameter(absolutePath, "absolutePath");
        try {
            if (TextUtils.isEmpty(absolutePath)) {
                return "";
            }
            String dirPath = getDirPath(DirType.DIR_USER);
            if (StringsKt__StringsJVMKt.startsWith$default(absolutePath, dirPath, false, 2, null)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ttfile://user");
                String strSubstring = absolutePath.substring(dirPath.length());
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                sb.append(strSubstring);
                return StringBuilderCache.release(sb);
            }
            String dirPath2 = getDirPath(DirType.DIR_TEMP);
            if (StringsKt__StringsJVMKt.startsWith$default(absolutePath, dirPath2, false, 2, null)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("ttfile://temp");
                String strSubstring2 = absolutePath.substring(dirPath2.length());
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                sb2.append(strSubstring2);
                return StringBuilderCache.release(sb2);
            }
            String dirPath3 = getDirPath(DirType.DIR_CODE_ROOT);
            if (StringsKt__StringsJVMKt.startsWith$default(absolutePath, dirPath3, false, 2, null)) {
                if (absolutePath.length() - dirPath3.length() > 0) {
                    String strSubstring3 = absolutePath.substring(dirPath3.length() + 1);
                    Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
                    return strSubstring3;
                }
                String strSubstring4 = absolutePath.substring(dirPath3.length());
                Intrinsics.checkNotNullExpressionValue(strSubstring4, "substring(...)");
                return strSubstring4;
            }
            return absolutePath;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.tt.m.ba.pat.pat1", "tschpat", "java/lang/Throwable", ProfileManager.VERSION);
            BdpLogger.printStacktrace(th);
            PathServiceMonitorUtil.INSTANCE.monitorConvertPathError(getAppContext(), "realToScheme", th);
            return "";
        }
    }

    public static final class Companion {

        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[DirType.values().length];
                try {
                    iArr[DirType.DIR_TEMP.ordinal()] = 1;
                } catch (NoSuchFieldError e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.ba.pat.PathServiceImpl$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                }
                try {
                    iArr[DirType.DIR_USER.ordinal()] = 2;
                } catch (NoSuchFieldError e2) {
                    CatcherTrace.reportThrowable(e2, "c.tt.m.ba.pat.PathServiceImpl$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                }
                try {
                    iArr[DirType.DIR_CODE_ROOT.ordinal()] = 3;
                } catch (NoSuchFieldError e3) {
                    CatcherTrace.reportThrowable(e3, "c.tt.m.ba.pat.PathServiceImpl$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                }
                try {
                    iArr[DirType.DIR_SDCARD_ROOT.ordinal()] = 4;
                } catch (NoSuchFieldError e4) {
                    CatcherTrace.reportThrowable(e4, "c.tt.m.ba.pat.PathServiceImpl$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        @JvmStatic
        public final String getRealFilePath(String str, String str2, String str3) {
            String strSubstring = str.substring(str3.length());
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            if (!TextUtils.isEmpty(strSubstring)) {
                String separator = File.separator;
                Intrinsics.checkNotNullExpressionValue(separator, "separator");
                if (StringsKt__StringsJVMKt.startsWith$default(strSubstring, separator, false, 2, null)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str2);
                    sb.append(strSubstring);
                    return StringBuilderCache.release(sb);
                }
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str2);
            sb2.append(File.separator);
            sb2.append(strSubstring);
            return StringBuilderCache.release(sb2);
        }

        @JvmStatic
        public final boolean isReadable(Context context, MetaInfo metaInfo, File localFile) throws IOException {
            String path;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(metaInfo, "metaInfo");
            Intrinsics.checkNotNullParameter(localFile, "localFile");
            try {
                path = localFile.getCanonicalPath();
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.ba.pat.pat6", "isrea4", "java/io/IOException", ProfileManager.VERSION);
                BdpLogger.printStacktrace(e);
            }
            if (TextUtils.isEmpty(path)) {
                return false;
            }
            String dirPath = getDirPath(context, metaInfo, DirType.DIR_USER);
            Intrinsics.checkNotNullExpressionValue(path, "path");
            if (PathUtil.isPathEqualsOrStartsWithPrefix(path, dirPath) || PathUtil.isPathEqualsOrStartsWithPrefix(path, getDirPath(context, metaInfo, DirType.DIR_TEMP))) {
                return true;
            }
            if (!PathUtil.isPathEqualsOrStartsWithPrefix(path, getDirPath(context, metaInfo, DirType.DIR_CODE_ROOT))) {
                return false;
            }
            return true;
        }

        @JvmStatic
        public final String getDirPath(Context context, MetaInfo metaInfo, DirType dirType) throws IOException {
            File appTempDir;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(metaInfo, "metaInfo");
            Intrinsics.checkNotNullParameter(dirType, "dirType");
            String str = metaInfo.appId;
            int i = WhenMappings.$EnumSwitchMapping$0[dirType.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            appTempDir = PathUtil.getExternalSDCardRootDir(context);
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                    } else {
                        appTempDir = PathUtil.getAppInstallDir(context, str, metaInfo.versionCode);
                    }
                } else {
                    appTempDir = PathUtil.getAppUserDir(context, str);
                }
            } else {
                appTempDir = PathUtil.getAppTempDir(context, str);
            }
            if (appTempDir == null) {
                return "";
            }
            if (!appTempDir.exists()) {
                appTempDir.mkdirs();
            }
            if (appTempDir.exists()) {
                try {
                    String canonicalPath = appTempDir.getCanonicalPath();
                    Intrinsics.checkNotNullExpressionValue(canonicalPath, "dir.canonicalPath");
                    return canonicalPath;
                } catch (IOException e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.ba.pat.pat6", "gdirpat", "java/io/IOException", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("error:");
                    sb.append(Log.getStackTraceString(e));
                    BdpLogger.e("getDirPath", StringBuilderCache.release(sb));
                }
            }
            return "";
        }

        @JvmStatic
        public final String toRealPath(Context context, MetaInfo metaInfo, String schemePath) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(metaInfo, "metaInfo");
            Intrinsics.checkNotNullParameter(schemePath, "schemePath");
            if (TextUtils.isEmpty(schemePath)) {
                return getDirPath(context, metaInfo, DirType.DIR_CODE_ROOT);
            }
            if (PathUtil.isPathEqualsOrStartsWithPrefix(schemePath, "ttfile://user")) {
                return getRealFilePath(schemePath, getDirPath(context, metaInfo, DirType.DIR_USER), "ttfile://user");
            }
            if (PathUtil.isPathEqualsOrStartsWithPrefix(schemePath, "ttfile://temp")) {
                return getRealFilePath(schemePath, getDirPath(context, metaInfo, DirType.DIR_TEMP), "ttfile://temp");
            }
            if (StringsKt__StringsJVMKt.startsWith$default(schemePath, "http", false, 2, null)) {
                return schemePath;
            }
            DirType dirType = DirType.DIR_CODE_ROOT;
            if (StringsKt__StringsJVMKt.startsWith$default(schemePath, getDirPath(context, metaInfo, dirType), false, 2, null) || StringsKt__StringsJVMKt.startsWith$default(schemePath, getDirPath(context, metaInfo, DirType.DIR_USER), false, 2, null) || StringsKt__StringsJVMKt.startsWith$default(schemePath, getDirPath(context, metaInfo, DirType.DIR_TEMP), false, 2, null) || StringsKt__StringsJVMKt.startsWith$default(schemePath, getDirPath(context, metaInfo, DirType.DIR_SDCARD_ROOT), false, 2, null)) {
                return schemePath;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(getDirPath(context, metaInfo, dirType));
            sb.append(File.separator);
            sb.append(schemePath);
            return StringBuilderCache.release(sb);
        }
    }
}
