package com.ss.android.ugc.aweme.miniapp.webviewpage.independent.file;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.base.path.DirType;
import com.tt.miniapp.base.path.PathUtil;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes4.dex */
public final class PathHelper {
    public final Context LIZ;
    public final String LIZIZ;
    public final ConcurrentHashMap<DirType, String> LIZJ;

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] LIZ;

        static {
            int[] iArr = new int[DirType.values().length];
            try {
                iArr[DirType.DIR_TEMP.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.m.web5.ind.fil.PathHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[DirType.DIR_USER.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.m.web5.ind.fil.PathHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[DirType.DIR_CODE_ROOT.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.m.web5.ind.fil.PathHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[DirType.DIR_SDCARD_ROOT.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
                CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.m.web5.ind.fil.PathHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            LIZ = iArr;
        }
    }

    static {
        new Companion(0);
    }

    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        public Companion() {
        }
    }

    public final String LIZ(DirType dirType) {
        File appTempDir;
        boolean zExists;
        String str = this.LIZJ.get(dirType);
        if (str != null) {
            return str;
        }
        synchronized (this) {
            String canonicalPath = this.LIZJ.get(dirType);
            if (canonicalPath == null) {
                Context context = this.LIZ;
                String str2 = this.LIZIZ;
                int i = WhenMappings.LIZ[dirType.ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i == 4) {
                                appTempDir = PathUtil.getExternalSDCardRootDir(context);
                            } else {
                                throw new NoWhenBranchMatchedException();
                            }
                        } else {
                            appTempDir = PathUtil.getAppTempDir(context, str2);
                        }
                    } else {
                        appTempDir = PathUtil.getAppUserDir(context, str2);
                    }
                } else {
                    appTempDir = PathUtil.getAppTempDir(context, str2);
                }
                if (appTempDir == null) {
                    return "";
                }
                try {
                    canonicalPath = appTempDir.getCanonicalPath();
                    if (!appTempDir.exists()) {
                        appTempDir.mkdirs();
                        zExists = appTempDir.exists();
                    } else {
                        zExists = true;
                    }
                    if (zExists) {
                        this.LIZJ.put(dirType, canonicalPath);
                    } else {
                        DebugUtil.outputError("PathTransfer", "dir not exist", dirType.getValue(), canonicalPath);
                    }
                } catch (IOException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.m.web5.ind.fil.pat3", "gdirpat", "java/io/IOException", ProfileManager.VERSION);
                    BdpLogger.printStacktrace(e);
                    return "";
                }
            }
            if (canonicalPath == null) {
                canonicalPath = "";
            }
            return canonicalPath;
        }
    }

    public final String LIZJ(String absolutePath) {
        Intrinsics.checkNotNullParameter(absolutePath, "absolutePath");
        try {
            if (TextUtils.isEmpty(absolutePath)) {
                return "";
            }
            String strLIZ = LIZ(DirType.DIR_USER);
            if (StringsKt__StringsJVMKt.startsWith$default(absolutePath, strLIZ, false, 2, null)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ttfile://user");
                String strSubstring = absolutePath.substring(strLIZ.length());
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                sb.append(strSubstring);
                return StringBuilderCache.release(sb);
            }
            String strLIZ2 = LIZ(DirType.DIR_TEMP);
            if (StringsKt__StringsJVMKt.startsWith$default(absolutePath, strLIZ2, false, 2, null)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("ttfile://temp");
                String strSubstring2 = absolutePath.substring(strLIZ2.length());
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                sb2.append(strSubstring2);
                return StringBuilderCache.release(sb2);
            }
            String strLIZ3 = LIZ(DirType.DIR_CODE_ROOT);
            if (StringsKt__StringsJVMKt.startsWith$default(absolutePath, strLIZ3, false, 2, null)) {
                if (absolutePath.length() - strLIZ3.length() > 0) {
                    String strSubstring3 = absolutePath.substring(strLIZ3.length() + 1);
                    Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
                    return strSubstring3;
                }
                String strSubstring4 = absolutePath.substring(strLIZ3.length());
                Intrinsics.checkNotNullExpressionValue(strSubstring4, "substring(...)");
                return strSubstring4;
            }
            return absolutePath;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.m.web5.ind.fil.pat3", "tschpat", "java/lang/Throwable", ProfileManager.VERSION);
            BdpLogger.printStacktrace(th);
            return "";
        }
    }

    public PathHelper(Context context, String mAppId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mAppId, "mAppId");
        this.LIZ = context;
        this.LIZIZ = mAppId;
        this.LIZJ = new ConcurrentHashMap<>();
        LIZ(DirType.DIR_TEMP);
        LIZ(DirType.DIR_USER);
        LIZ(DirType.DIR_CODE_ROOT);
        LIZ(DirType.DIR_SDCARD_ROOT);
    }

    public static String LIZIZ(String str, String str2, String str3) {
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
}
