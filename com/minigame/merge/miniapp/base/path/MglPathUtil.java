package com.minigame.merge.miniapp.base.path;

import android.content.Context;
import com.bytedance.bdp.bdpbase.util.MglStorageUtils;
import java.io.File;
import java.io.IOException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes4.dex */
public final class MglPathUtil {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(320));

    /* JADX WARN: Removed duplicated region for block: B:21:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0071  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String LIZ() {
        /*
            java.lang.String r1 = "vivo"
            java.lang.String r0 = android.os.Build.BRAND
            boolean r0 = r1.equalsIgnoreCase(r0)
            if (r0 == 0) goto L8f
            java.lang.String r10 = "java/lang/Exception"
            java.lang.String r9 = "java/lang/ClassNotFoundException"
            java.lang.String r8 = "c.mi.me.m.sto1.videoSaveToPhotosAlbum.uti4"
            java.lang.String r7 = "1"
            boolean r0 = X.C0IO3.LIZ
            if (r0 != 0) goto L6d
            java.lang.String r3 = "gromve"
            r12 = 0
            java.lang.String r2 = "android.os.FtBuild"
            java.lang.String r1 = "getRomVersion"
            java.lang.Object[] r0 = new java.lang.Object[r12]     // Catch: java.lang.Exception -> L2b java.lang.ClassNotFoundException -> L30
            java.lang.Object r0 = X.C0IO3.LIZ(r2, r1, r0)     // Catch: java.lang.Exception -> L2b java.lang.ClassNotFoundException -> L30
            java.lang.Float r0 = (java.lang.Float) r0     // Catch: java.lang.Exception -> L2b java.lang.ClassNotFoundException -> L30
            float r11 = r0.floatValue()     // Catch: java.lang.Exception -> L2b java.lang.ClassNotFoundException -> L30
            goto L36
        L2b:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r8, r3, r10, r7)
            goto L34
        L30:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r8, r3, r9, r7)
        L34:
            r11 = 1075838976(0x40200000, float:2.5)
        L36:
            java.lang.String r6 = "isexp16"
            java.lang.String r5 = "no"
            r4 = 1
            java.lang.String r3 = "android.os.SystemProperties"
            java.lang.String r2 = "get"
            r0 = 2
            java.lang.Object[] r1 = new java.lang.Object[r0]     // Catch: java.lang.ClassNotFoundException -> L50 java.lang.Exception -> L55
            java.lang.String r0 = "ro.vivo.product.overseas"
            r1[r12] = r0     // Catch: java.lang.ClassNotFoundException -> L50 java.lang.Exception -> L55
            r1[r4] = r5     // Catch: java.lang.ClassNotFoundException -> L50 java.lang.Exception -> L55
            java.lang.Object r0 = X.C0IO3.LIZ(r3, r2, r1)     // Catch: java.lang.ClassNotFoundException -> L50 java.lang.Exception -> L55
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.ClassNotFoundException -> L50 java.lang.Exception -> L55
            r5 = r0
            goto L59
        L50:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r8, r6, r9, r7)
            goto L59
        L55:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r8, r6, r10, r7)
        L59:
            java.lang.String r0 = "yes"
            boolean r0 = r0.equals(r5)
            if (r0 != 0) goto L69
            r0 = 1080452710(0x40666666, float:3.6)
            int r0 = (r11 > r0 ? 1 : (r11 == r0 ? 0 : -1))
            if (r0 < 0) goto L6b
        L69:
            X.C0IO3.LIZIZ = r4
        L6b:
            X.C0IO3.LIZ = r4
        L6d:
            boolean r0 = X.C0IO3.LIZIZ
            if (r0 != 0) goto L8f
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.io.File r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory()
            r2.append(r0)
            java.lang.String r1 = java.io.File.separator
            r2.append(r1)
            java.lang.String r0 = "相机"
            r2.append(r0)
            r2.append(r1)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            return r0
        L8f:
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.io.File r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory()
            r2.append(r0)
            java.lang.String r1 = java.io.File.separator
            r2.append(r1)
            java.lang.String r0 = "DCIM"
            r2.append(r0)
            r2.append(r1)
            java.lang.String r0 = "Camera"
            r2.append(r0)
            r2.append(r1)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.minigame.merge.miniapp.base.path.MglPathUtil.LIZ():java.lang.String");
    }

    @JvmStatic
    public static final boolean LIZJ(String str) {
        if (str != null) {
            if (StringsKt__StringsJVMKt.startsWith$default(str, "ttfile://", false, 2, null) || StringsKt__StringsJVMKt.startsWith$default(str, "scfile://", false, 2, null)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LIZIZ(String schemePath) {
        Intrinsics.checkNotNullParameter(schemePath, "schemePath");
        if ((StringsKt__StringsJVMKt.startsWith$default(schemePath, "ttfile://", false, 2, null) || StringsKt__StringsJVMKt.startsWith$default(schemePath, "scfile://", false, 2, null)) && ((Boolean) LIZ.getValue()).booleanValue() && StringsKt__StringsKt.contains$default((CharSequence) schemePath, (CharSequence) "../", false, 2, (Object) null)) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LIZLLL(Context context, String str) throws IOException {
        Intrinsics.checkNotNullParameter(context, "context");
        if (str == null) {
            return false;
        }
        File extScCacheDir = MglStorageUtils.getExtScCacheDir(context, "StarkContainer");
        if (!extScCacheDir.exists()) {
            extScCacheDir.mkdirs();
        }
        String canonicalPath = extScCacheDir.getCanonicalPath();
        Intrinsics.checkNotNullExpressionValue(canonicalPath, "getScExternalCacheDir(context).canonicalPath");
        return StringsKt__StringsJVMKt.startsWith$default(str, canonicalPath, false, 2, null);
    }

    @JvmStatic
    public static final boolean LJ(Context context, String str) throws IOException {
        Intrinsics.checkNotNullParameter(context, "context");
        if (str == null) {
            return false;
        }
        File extScFilesDir = MglStorageUtils.getExtScFilesDir(context, "StarkContainer");
        if (!extScFilesDir.exists()) {
            extScFilesDir.mkdirs();
        }
        String canonicalPath = extScFilesDir.getCanonicalPath();
        Intrinsics.checkNotNullExpressionValue(canonicalPath, "getScExternalFileDir(context).canonicalPath");
        return StringsKt__StringsJVMKt.startsWith$default(str, canonicalPath, false, 2, null);
    }
}
