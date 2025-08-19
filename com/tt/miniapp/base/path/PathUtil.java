package com.tt.miniapp.base.path;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileManager;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.meta.impl.pkg.RequestType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapphost.util.StorageUtil;
import java.io.File;
import java.io.IOException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes4.dex */
public final class PathUtil {
    public static final PathUtil INSTANCE = new PathUtil();
    public static final Lazy enableSuperDirPath$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(517));

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DirType.values().length];
            try {
                iArr[DirType.DIR_TEMP.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.ba.pat.PathUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[DirType.DIR_USER.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.tt.m.ba.pat.PathUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[DirType.DIR_CODE_ROOT.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.tt.m.ba.pat.PathUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[DirType.DIR_SDCARD_ROOT.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
                CatcherTrace.reportThrowable(e4, "c.tt.m.ba.pat.PathUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public final boolean getEnableSuperDirPath() {
        return ((Boolean) enableSuperDirPath$delegate.getValue()).booleanValue();
    }

    @JvmStatic
    public static final File getExternalSDCardRootDir(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        File externalFilesDir = StorageUtil.getExternalFilesDir(context);
        Intrinsics.checkNotNullExpressionValue(externalFilesDir, "getExternalFilesDir(context)");
        return externalFilesDir;
    }

    @JvmStatic
    public static final boolean isLocalTTFileSchemePath(String str) {
        if (str == null) {
            return false;
        }
        return StringsKt__StringsJVMKt.startsWith$default(str, "ttfile", false, 2, null);
    }

    @JvmStatic
    public static final File getCookieDir(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context), "bdp/sandbox/cookie/");
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    @JvmStatic
    public static final File getDeprecatedUserDir(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new File(StorageUtil.getExternalCacheDir(context), "TT/sandbox/user/");
    }

    @JvmStatic
    public static final File getExternalCacheDir(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new File(StorageUtil.getExternalCacheDir(context), "bdp/sandbox");
    }

    @JvmStatic
    public static final File getMglUserDir(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context), "mgl/sandbox/user/");
    }

    @JvmStatic
    public static final File getTempDir(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        File file = new File(getExternalCacheDir(context), "temp/");
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    @JvmStatic
    public static final File getUserDir(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context), "bdp/sandbox/user/");
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    @JvmStatic
    public static final File getWebGLUser(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context), "StarkContainer/WebGL/");
    }

    @JvmStatic
    public static final boolean isSdcardFilePath(String str) {
        if (str != null && new File(str).exists()) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean isLegalTTFilePath(String schemePath) {
        Intrinsics.checkNotNullParameter(schemePath, "schemePath");
        if (StringsKt__StringsKt.contains$default((CharSequence) schemePath, (CharSequence) "..", false, 2, (Object) null) && !INSTANCE.getEnableSuperDirPath()) {
            return false;
        }
        if (!isPathEqualsOrStartsWithPrefix(schemePath, "ttfile://user") && !isPathEqualsOrStartsWithPrefix(schemePath, "ttfile://temp")) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final File getAppCookieDir(Context context, String appId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appId, "appId");
        File file = new File(getCookieDir(context), appId);
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    @JvmStatic
    public static final File getAppMglUserDir(Context context, String appId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appId, "appId");
        return new File(getMglUserDir(context), appId);
    }

    @JvmStatic
    public static final File getAppUserDir(Context context, String appId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appId, "appId");
        File file = new File(getUserDir(context), appId);
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    @JvmStatic
    public static final File getDeprecatedAppUserDir(Context context, String appId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appId, "appId");
        File file = new File(getDeprecatedUserDir(context), appId);
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    @JvmStatic
    public static final File getAppTempDir(Context context, String appId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appId, "appId");
        File externalCacheDir = getExternalCacheDir(context);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("temp/");
        sb.append(appId);
        File file = new File(externalCacheDir, StringBuilderCache.release(sb));
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    @JvmStatic
    public static final String getFeedbackLogBaseDir(Context context, int i) {
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        if (i == 7) {
            str = "StarkContainer/feedbacklog/";
        } else {
            str = "bdp/sandbox/feedbacklog/";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context));
        sb.append('/');
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    @JvmStatic
    public static final File getWebGLUserForAppId(Context context, String appId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appId, "appId");
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StarkContainer/WebGL//");
        sb.append(appId);
        sb.append("/current/user");
        return new File(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir, StringBuilderCache.release(sb));
    }

    @JvmStatic
    public static final boolean isPathEqualsOrStartsWithPrefix(String path, String prefix) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        if (path.length() < prefix.length() || !StringsKt__StringsJVMKt.startsWith$default(path, prefix, false, 2, null)) {
            return false;
        }
        if (path.length() > prefix.length() && path.charAt(prefix.length()) != File.separatorChar) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final File getAppInstallDir(Context context, String appId, long j) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appId, "appId");
        return new File(MiniAppFileManager.getAppVerDir(context, appId, j, RequestType.normal), "install");
    }

    @JvmStatic
    public static final File getFeedbackLogFiles(Context context, String appId, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appId, "appId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getFeedbackLogBaseDir(context, i));
        sb.append(appId);
        return new File(StringBuilderCache.release(sb));
    }

    @JvmStatic
    public static final String getRealFilePath(String str, String str2, String str3) {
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
    public static final String getDirPath(Context context, MetaInfo metaInfo, DirType dirType) throws IOException {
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
                        appTempDir = getExternalSDCardRootDir(context);
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    appTempDir = getAppInstallDir(context, str, metaInfo.versionCode);
                }
            } else {
                appTempDir = getAppUserDir(context, str);
            }
        } else {
            appTempDir = getAppTempDir(context, str);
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
                CatcherTrace.reportThrowable(e, "c.tt.m.ba.pat.pat10", "gdirpat", "java/io/IOException", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("error:");
                sb.append(Log.getStackTraceString(e));
                BdpLogger.e("getDirPath", StringBuilderCache.release(sb));
            }
        }
        return "";
    }

    @JvmStatic
    public static final String toRealPath(Context context, MetaInfo metaInfo, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(metaInfo, "metaInfo");
        if (str != null && str.length() != 0) {
            if (isPathEqualsOrStartsWithPrefix(str, "ttfile://user")) {
                return getRealFilePath(str, getDirPath(context, metaInfo, DirType.DIR_USER), "ttfile://user");
            }
            if (isPathEqualsOrStartsWithPrefix(str, "ttfile://temp")) {
                return getRealFilePath(str, getDirPath(context, metaInfo, DirType.DIR_TEMP), "ttfile://temp");
            }
            if (StringsKt__StringsJVMKt.startsWith$default(str, "http", false, 2, null)) {
                return str;
            }
            DirType dirType = DirType.DIR_CODE_ROOT;
            if (StringsKt__StringsJVMKt.startsWith$default(str, getDirPath(context, metaInfo, dirType), false, 2, null) || StringsKt__StringsJVMKt.startsWith$default(str, getDirPath(context, metaInfo, DirType.DIR_USER), false, 2, null) || StringsKt__StringsJVMKt.startsWith$default(str, getDirPath(context, metaInfo, DirType.DIR_TEMP), false, 2, null) || StringsKt__StringsJVMKt.startsWith$default(str, getDirPath(context, metaInfo, DirType.DIR_SDCARD_ROOT), false, 2, null)) {
                return str;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(getDirPath(context, metaInfo, dirType));
            sb.append(File.separator);
            sb.append(str);
            return StringBuilderCache.release(sb);
        }
        return getDirPath(context, metaInfo, DirType.DIR_CODE_ROOT);
    }
}
