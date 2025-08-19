package com.ss.android.ugc.aweme.lancet;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.os.SystemClock;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import me.ele.lancet.base.Origin;

/* loaded from: classes14.dex */
public class PackageManagerLancet {
    public static long time() {
        return SystemClock.elapsedRealtimeNanos();
    }

    public static long cost(long j) {
        return (SystemClock.elapsedRealtimeNanos() - j) / 1000;
    }

    public ApplicationInfo getApplicationInfo(String str, int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        sb.append(i);
        String strRelease = StringBuilderCache.release(sb);
        time();
        ApplicationInfo applicationInfo = PackageManagerLancetOpt2.get(str, strRelease);
        if (applicationInfo != null) {
            return applicationInfo;
        }
        ApplicationInfo applicationInfo2 = (ApplicationInfo) Origin.call();
        PackageManagerLancetOpt2.store(strRelease, applicationInfo2);
        return applicationInfo2;
    }

    public PackageInfo getPackageInfo(String str, int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        sb.append(i);
        String strRelease = StringBuilderCache.release(sb);
        time();
        PackageInfo packageInfo = PackageManagerLancetOpt.get(str, strRelease);
        if (packageInfo != null) {
            return packageInfo;
        }
        PackageInfo packageInfo2 = (PackageInfo) Origin.call();
        PackageManagerLancetOpt.store(strRelease, packageInfo2);
        return packageInfo2;
    }
}
