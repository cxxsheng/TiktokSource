package com.ss.android.ugc.aweme.opt.profileinstall.profile;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.google.common.util.concurrent.SettableFuture;

/* loaded from: classes21.dex */
public final class ProfileVerifier {
    public static final SettableFuture<CompilationStatus> LIZ = new SettableFuture<>();
    public static final Object LIZIZ = new Object();
    public static CompilationStatus LIZJ = null;

    public static class CompilationStatus {
    }

    public static long LIZ(PackageInfo packageInfo) {
        if (HeliosOptimize.shouldSkip(101326, packageInfo)) {
            return packageInfo.lastUpdateTime;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101326, packageInfo, objArr)) {
            return packageInfo.lastUpdateTime;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "J");
        extraInfo.setHashTokenValue(-1518433246);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(101326, "android/content/pm/PackageInfo", "lastUpdateTime", packageInfo, objArr, "long", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101326, "android/content/pm/PackageInfo", "lastUpdateTime", packageInfo, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Long) resultPreInvoke.getReturnValue()).longValue();
        }
        long j = packageInfo.lastUpdateTime;
        heliosApiHook.postInvoke(101326, "android/content/pm/PackageInfo", "lastUpdateTime", packageInfo, objArr, Long.valueOf(j), extraInfo, true);
        return j;
    }

    public static long LIZIZ(Context context) {
        PackageManager packageManager = context.getApplicationContext().getPackageManager();
        if (Build.VERSION.SDK_INT >= 33) {
            return LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(packageManager, context.getPackageName(), 0));
        }
        return LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(packageManager, context.getPackageName(), 0));
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZLLL(android.content.Context r21, boolean r22) {
        /*
            Method dump skipped, instructions count: 338
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.opt.profileinstall.profile.ProfileVerifier.LIZLLL(android.content.Context, boolean):void");
    }

    public static CompilationStatus LIZJ(int i, boolean z, boolean z2, boolean z3) {
        CompilationStatus compilationStatus = new CompilationStatus();
        LIZJ = compilationStatus;
        LIZ.LJIIJJI(compilationStatus);
        return LIZJ;
    }
}
