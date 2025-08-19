package com.bytedance.minigame.webglgame.service.path;

import android.app.Application;
import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.appbase.service.protocol.path.PathService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.base.path.MglPathUtil;
import com.tt.miniapp.base.path.PathUtil;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes4.dex */
public final class NativePathServiceImpl extends PathService {
    public static final Companion Companion = new Companion();
    public final ConcurrentHashMap<com.tt.miniapp.base.path.DirType, String> mPathMap;

    public static final class Companion {
    }

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[com.tt.miniapp.base.path.DirType.values().length];
            try {
                iArr[com.tt.miniapp.base.path.DirType.DIR_TEMP.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.mi.web4.se.pat.NativePathServiceImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[com.tt.miniapp.base.path.DirType.DIR_USER.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.mi.web4.se.pat.NativePathServiceImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[com.tt.miniapp.base.path.DirType.DIR_CODE_ROOT.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.b.mi.web4.se.pat.NativePathServiceImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[com.tt.miniapp.base.path.DirType.DIR_SDCARD_ROOT.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
                CatcherTrace.reportThrowable(e4, "c.b.mi.web4.se.pat.NativePathServiceImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private final boolean doubleCheckDir(File file) {
        return true;
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.path.PathService
    public boolean getUserDirStrategy() {
        return false;
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.path.PathService
    public boolean isSchemaFile(String str) {
        return false;
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.path.PathService
    public String toSchemePath(String absolutePath) {
        Intrinsics.checkNotNullParameter(absolutePath, "absolutePath");
        return absolutePath;
    }

    private final IAppInfo getAppInfo() {
        return getAppContext().getAppInfo();
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.path.PathService
    public File getCurrentContextInstallDir() {
        File file = new File(getDirPath(com.tt.miniapp.base.path.DirType.DIR_CODE_ROOT));
        doubleCheckDir(file);
        return file;
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.path.PathService
    public File getCurrentContextTempDir() {
        File file = new File(getDirPath(com.tt.miniapp.base.path.DirType.DIR_TEMP));
        doubleCheckDir(file);
        return file;
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.path.PathService
    public File getCurrentContextUserDir() {
        File file = new File(getDirPath(com.tt.miniapp.base.path.DirType.DIR_USER));
        doubleCheckDir(file);
        return file;
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.path.PathService
    public void preHot() {
        getDirPath(com.tt.miniapp.base.path.DirType.DIR_TEMP);
        getDirPath(com.tt.miniapp.base.path.DirType.DIR_USER);
        getDirPath(com.tt.miniapp.base.path.DirType.DIR_CODE_ROOT);
        getDirPath(com.tt.miniapp.base.path.DirType.DIR_SDCARD_ROOT);
    }

    private final boolean checkCodeRootDirValid() {
        try {
            IAppInfo appInfo = getAppInfo();
            String str = this.mPathMap.get(com.tt.miniapp.base.path.DirType.DIR_CODE_ROOT);
            Application applicationContext = getAppContext().getApplicationContext();
            String appId = appInfo.getAppId();
            Intrinsics.checkNotNull(appId);
            return Intrinsics.areEqual(str, PathUtil.getAppInstallDir(applicationContext, appId, appInfo.getVersionCode()).getCanonicalPath());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.web4.se.pat.nat8", "chcodroodirval", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("PathServiceImpl", "checkCodeRootDirValid error", e);
            return false;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NativePathServiceImpl(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.mPathMap = new ConcurrentHashMap<>();
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.path.PathService
    public boolean isDirCodeRootPath(String schemePath) {
        Intrinsics.checkNotNullParameter(schemePath, "schemePath");
        return PathUtil.isPathEqualsOrStartsWithPrefix(toRealPath(schemePath), getDirPath(com.tt.miniapp.base.path.DirType.DIR_CODE_ROOT));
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
    public boolean isReadable(String schemePath) {
        Intrinsics.checkNotNullParameter(schemePath, "schemePath");
        return isReadable(new File(toRealPath(schemePath)));
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.path.PathService
    public boolean isWritable(String schemePath) {
        Intrinsics.checkNotNullParameter(schemePath, "schemePath");
        return isWritable(new File(toRealPath(schemePath)));
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.path.PathService
    public String toRealPath(String schemePath) {
        Intrinsics.checkNotNullParameter(schemePath, "schemePath");
        if (StringsKt__StringsJVMKt.startsWith$default(schemePath, "scfile://temp", false, 2, null)) {
            String strSubstring = schemePath.substring(13);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return strSubstring;
        }
        if (StringsKt__StringsJVMKt.startsWith$default(schemePath, "scfile://user", false, 2, null)) {
            String strSubstring2 = schemePath.substring(13);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            return strSubstring2;
        }
        if (StringsKt__StringsJVMKt.startsWith$default(schemePath, "scfile://pkg", false, 2, null)) {
            String strSubstring3 = schemePath.substring(12);
            Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
            return strSubstring3;
        }
        if (StringsKt__StringsJVMKt.startsWith$default(schemePath, "ttfile://sc", false, 2, null)) {
            String strSubstring4 = schemePath.substring(11);
            Intrinsics.checkNotNullExpressionValue(strSubstring4, "substring(...)");
            return strSubstring4;
        }
        return schemePath;
    }

    private final String getDirPath(com.tt.miniapp.base.path.DirType dirType) {
        String canonicalPath;
        File appTempDir;
        String str = "";
        String str2 = this.mPathMap.get(dirType);
        if (str2 != null) {
            if (dirType == com.tt.miniapp.base.path.DirType.DIR_CODE_ROOT && !checkCodeRootDirValid()) {
                this.mPathMap.remove(dirType);
                str = "";
            } else {
                str = str2;
            }
        }
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        synchronized (this) {
            canonicalPath = this.mPathMap.get(dirType);
            if (canonicalPath == null) {
                IAppInfo appInfo = getAppInfo();
                int i = WhenMappings.$EnumSwitchMapping$0[dirType.ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i == 4) {
                                appTempDir = PathUtil.getExternalSDCardRootDir(getAppContext().getApplicationContext());
                            } else {
                                throw new NoWhenBranchMatchedException();
                            }
                        } else {
                            Application applicationContext = getAppContext().getApplicationContext();
                            String appId = appInfo.getAppId();
                            Intrinsics.checkNotNull(appId);
                            appTempDir = PathUtil.getAppInstallDir(applicationContext, appId, appInfo.getVersionCode());
                        }
                    } else {
                        Application applicationContext2 = getAppContext().getApplicationContext();
                        String appId2 = appInfo.getAppId();
                        Intrinsics.checkNotNull(appId2);
                        appTempDir = PathUtil.getAppUserDir(applicationContext2, appId2);
                    }
                } else {
                    Application applicationContext3 = getAppContext().getApplicationContext();
                    String appId3 = appInfo.getAppId();
                    Intrinsics.checkNotNull(appId3);
                    appTempDir = PathUtil.getAppTempDir(applicationContext3, appId3);
                }
                try {
                    canonicalPath = appTempDir.getCanonicalPath();
                    if (doubleCheckDir(appTempDir)) {
                        this.mPathMap.put(dirType, canonicalPath);
                    } else {
                        BdpLogger.e("PathServiceImpl", "dir not exist", dirType.getValue(), canonicalPath);
                    }
                } catch (IOException e) {
                    CatcherTrace.reportThrowable(e, "c.b.mi.web4.se.pat.nat8", "gdirpat", "java/io/IOException", ProfileManager.VERSION);
                    BdpLogger.e("PathServiceImpl", e);
                    return "";
                }
            }
            if (canonicalPath == null) {
                canonicalPath = "";
            }
        }
        return canonicalPath;
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.path.PathService
    public boolean isReadable(File localFile) throws IOException {
        String schemeToAbsolutePath;
        Intrinsics.checkNotNullParameter(localFile, "localFile");
        try {
            schemeToAbsolutePath = localFile.getCanonicalPath();
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.web4.se.pat.nat8", "isrea4", "java/io/IOException", ProfileManager.VERSION);
            BdpLogger.e("PathServiceImpl", e);
        }
        if (TextUtils.isEmpty(schemeToAbsolutePath)) {
            return false;
        }
        com.tt.miniapp.base.path.DirType dirType = com.tt.miniapp.base.path.DirType.DIR_USER;
        if (!TextUtils.equals(schemeToAbsolutePath, getDirPath(dirType))) {
            Intrinsics.checkNotNullExpressionValue(schemeToAbsolutePath, "schemeToAbsolutePath");
            StringBuilder sb = StringBuilderCache.get();
            sb.append(getDirPath(dirType));
            String str = File.separator;
            sb.append(str);
            if (!StringsKt__StringsJVMKt.startsWith$default(schemeToAbsolutePath, StringBuilderCache.release(sb), false, 2, null)) {
                com.tt.miniapp.base.path.DirType dirType2 = com.tt.miniapp.base.path.DirType.DIR_TEMP;
                if (!TextUtils.equals(schemeToAbsolutePath, getDirPath(dirType2))) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(getDirPath(dirType2));
                    sb2.append(str);
                    if (!StringsKt__StringsJVMKt.startsWith$default(schemeToAbsolutePath, StringBuilderCache.release(sb2), false, 2, null)) {
                        com.tt.miniapp.base.path.DirType dirType3 = com.tt.miniapp.base.path.DirType.DIR_CODE_ROOT;
                        if (!TextUtils.equals(schemeToAbsolutePath, getDirPath(dirType3))) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append(getDirPath(dirType3));
                            sb3.append(str);
                            if (StringsKt__StringsJVMKt.startsWith$default(schemeToAbsolutePath, StringBuilderCache.release(sb3), false, 2, null) || (localFile.exists() && localFile.canRead() && MglPathUtil.LIZLLL(getAppContext().getApplicationContext(), schemeToAbsolutePath))) {
                                return true;
                            }
                            if (localFile.exists() && localFile.canRead()) {
                                if (MglPathUtil.LJ(getAppContext().getApplicationContext(), schemeToAbsolutePath)) {
                                }
                            }
                            return false;
                        }
                    }
                }
            }
        }
        return true;
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.path.PathService
    public boolean isWritable(File localFile) throws IOException {
        String schemeToAbsolutePath;
        Intrinsics.checkNotNullParameter(localFile, "localFile");
        try {
            schemeToAbsolutePath = localFile.getCanonicalPath();
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.web4.se.pat.nat8", "iswri", "java/io/IOException", ProfileManager.VERSION);
            BdpLogger.e("PathServiceImpl", e);
        }
        if (TextUtils.isEmpty(schemeToAbsolutePath)) {
            return false;
        }
        com.tt.miniapp.base.path.DirType dirType = com.tt.miniapp.base.path.DirType.DIR_USER;
        if (!TextUtils.equals(schemeToAbsolutePath, getDirPath(dirType))) {
            Intrinsics.checkNotNullExpressionValue(schemeToAbsolutePath, "schemeToAbsolutePath");
            StringBuilder sb = StringBuilderCache.get();
            sb.append(getDirPath(dirType));
            String str = File.separator;
            sb.append(str);
            if (!StringsKt__StringsJVMKt.startsWith$default(schemeToAbsolutePath, StringBuilderCache.release(sb), false, 2, null)) {
                com.tt.miniapp.base.path.DirType dirType2 = com.tt.miniapp.base.path.DirType.DIR_TEMP;
                if (!TextUtils.equals(schemeToAbsolutePath, getDirPath(dirType2))) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(getDirPath(dirType2));
                    sb2.append(str);
                    if (!StringsKt__StringsJVMKt.startsWith$default(schemeToAbsolutePath, StringBuilderCache.release(sb2), false, 2, null)) {
                        com.tt.miniapp.base.path.DirType dirType3 = com.tt.miniapp.base.path.DirType.DIR_CODE_ROOT;
                        if (!TextUtils.equals(schemeToAbsolutePath, getDirPath(dirType3))) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append(getDirPath(dirType3));
                            sb3.append(str);
                            if (StringsKt__StringsJVMKt.startsWith$default(schemeToAbsolutePath, StringBuilderCache.release(sb3), false, 2, null) || (localFile.exists() && localFile.canRead() && MglPathUtil.LIZLLL(getAppContext().getApplicationContext(), schemeToAbsolutePath))) {
                                return true;
                            }
                            if (localFile.exists() && localFile.canRead()) {
                                if (MglPathUtil.LJ(getAppContext().getApplicationContext(), schemeToAbsolutePath)) {
                                }
                            }
                            return false;
                        }
                    }
                }
            }
        }
        return true;
    }
}
