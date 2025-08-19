package com.bytedance.security.android.polaris;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes30.dex */
public final class PolarisFile {
    public static final PolarisFile LIZ = new PolarisFile();

    public static boolean LIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("..");
        sb.append(File.separator);
        return StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) StringBuilderCache.release(sb), false, 2, (Object) null);
    }

    public static File LIZIZ(File file) throws IOException {
        File canonicalFile = file.getCanonicalFile();
        Intrinsics.checkExpressionValueIsNotNull(canonicalFile, "file.canonicalFile");
        File canonicalFile2 = canonicalFile.getCanonicalFile();
        Intrinsics.checkExpressionValueIsNotNull(canonicalFile2, "file.canonicalFile.canonicalFile");
        return canonicalFile2;
    }

    @JvmStatic
    public static final File LIZJ(String str, String str2) {
        File file = new File(str);
        File file2 = new File(str2);
        try {
            LIZ.getClass();
            File fileLIZIZ = LIZIZ(file);
            if (LJFF(fileLIZIZ, LIZIZ(file2))) {
                return fileLIZIZ;
            }
            return null;
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.sec.a.pol.PolarisFile", "getSafeFileOrNullUnderAllowedFolder", "java/io/IOException", ProfileManager.VERSION);
            return null;
        }
    }

    @JvmStatic
    public static final FileOutputStream LIZLLL(String str, String str2) throws IOException {
        File file = new File(str2);
        PolarisFile polarisFile = LIZ;
        File file2 = new File(str);
        polarisFile.getClass();
        File fileLIZIZ = LIZIZ(file2);
        if (!LIZ(str) && LJFF(fileLIZIZ, LIZIZ(file))) {
            return new FileOutputStream(fileLIZIZ, false);
        }
        throw new FileNotFoundException("Malicious file path");
    }

    public static boolean LJFF(File file, File file2) {
        try {
            return (!Intrinsics.areEqual(file, file2)) & FilesKt__UtilsKt.startsWith(file, new File(file2, "/"));
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.sec.a.pol.PolarisFile", "isFileInTargetDir$polaris_release", "java/io/IOException", ProfileManager.VERSION);
            return false;
        }
    }

    @JvmStatic
    public static final boolean LJ(Context context, String str) throws IOException {
        File file = new File(str);
        try {
            File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(context, null);
            if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir == null) {
                Intrinsics.throwNpe();
            }
            Intrinsics.checkExpressionValueIsNotNull(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir, "context.getExternalFilesDir(null)!!");
            String parent = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir.getParent();
            if (parent == null) {
                Intrinsics.throwNpe();
            }
            String externalSandBoxPath = new File(parent).getCanonicalPath();
            String internalSandBoxPath = new File(context.getApplicationInfo().dataDir).getCanonicalPath();
            LIZ.getClass();
            String fileAbsPath = LIZIZ(file).getCanonicalPath();
            Intrinsics.checkExpressionValueIsNotNull(fileAbsPath, "fileAbsPath");
            Intrinsics.checkExpressionValueIsNotNull(externalSandBoxPath, "externalSandBoxPath");
            boolean zStartsWith$default = StringsKt__StringsJVMKt.startsWith$default(fileAbsPath, externalSandBoxPath, false, 2, null);
            Intrinsics.checkExpressionValueIsNotNull(internalSandBoxPath, "internalSandBoxPath");
            return StringsKt__StringsJVMKt.startsWith$default(fileAbsPath, internalSandBoxPath, false, 2, null) | zStartsWith$default;
        } catch (NullPointerException e) {
            CatcherTrace.reportThrowable(e, "c.b.sec.a.pol.PolarisFile", "isFileInAppSandbox", "java/lang/NullPointerException", ProfileManager.VERSION);
            throw e;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x000b  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.io.File getSafeFileOrNull(java.lang.String r6, java.lang.String r7) {
        /*
            r5 = 0
            if (r6 == 0) goto Lb
            int r0 = r6.length()     // Catch: java.io.IOException -> L4a
            if (r0 == 0) goto Lb
            r0 = 0
            goto Lc
        Lb:
            r0 = 1
        Lc:
            if (r0 == 0) goto L1d
            com.bytedance.security.android.polaris.PolarisFile r1 = com.bytedance.security.android.polaris.PolarisFile.LIZ     // Catch: java.io.IOException -> L4a
            java.io.File r0 = new java.io.File     // Catch: java.io.IOException -> L4a
            r0.<init>(r6, r7)     // Catch: java.io.IOException -> L4a
            r1.getClass()     // Catch: java.io.IOException -> L4a
            java.io.File r0 = LIZIZ(r0)     // Catch: java.io.IOException -> L4a
            return r0
        L1d:
            com.bytedance.security.android.polaris.PolarisFile r0 = com.bytedance.security.android.polaris.PolarisFile.LIZ     // Catch: java.io.IOException -> L4a
            r0.getClass()     // Catch: java.io.IOException -> L4a
            boolean r0 = LIZ(r6)     // Catch: java.io.IOException -> L4a
            if (r0 == 0) goto L29
            return r5
        L29:
            boolean r0 = LIZ(r7)     // Catch: java.io.IOException -> L4a
            if (r0 == 0) goto L30
            return r5
        L30:
            java.io.File r0 = new java.io.File     // Catch: java.io.IOException -> L4a
            r0.<init>(r6, r7)     // Catch: java.io.IOException -> L4a
            java.io.File r1 = LIZIZ(r0)     // Catch: java.io.IOException -> L4a
            java.io.File r0 = new java.io.File     // Catch: java.io.IOException -> L4a
            r0.<init>(r6)     // Catch: java.io.IOException -> L4a
            java.io.File r0 = LIZIZ(r0)     // Catch: java.io.IOException -> L4a
            boolean r0 = LJFF(r1, r0)     // Catch: java.io.IOException -> L4a
            if (r0 == 0) goto L49
            return r1
        L49:
            return r5
        L4a:
            r4 = move-exception
            java.lang.String r3 = "c.b.sec.a.pol.PolarisFile"
            java.lang.String r2 = "getSafeFileOrNull"
            java.lang.String r1 = "java/io/IOException"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.security.android.polaris.PolarisFile.getSafeFileOrNull(java.lang.String, java.lang.String):java.io.File");
    }
}
