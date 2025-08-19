package com.bytedance.oscar.common.utils.app;

import X.C0G0J;
import X.C0WE2;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes3.dex */
public final class AppUtils {
    public static final /* synthetic */ KProperty[] LIZ;
    public static PackageManager LIZIZ;
    public static PackageInfo LIZJ;
    public static final Lazy LIZLLL;
    public static final Lazy LJ;
    public static final Lazy LJFF;
    public static final Lazy LJI;
    public static final AppUtils LJII;

    public static String LIZ() {
        String str;
        List listSplit$default;
        String str2;
        PackageInfo packageInfoLIZIZ = LIZIZ();
        if (packageInfoLIZIZ != null && (str = packageInfoLIZIZ.versionName) != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"@"}, false, 0, 6, (Object) null)) != null && (str2 = (String) listSplit$default.get(0)) != null) {
            return StringsKt__StringsJVMKt.replace$default(str2, ".0", ".", false, 4, (Object) null);
        }
        return null;
    }

    public static PackageManager LIZJ() {
        PackageManager packageManager;
        PackageManager packageManager2 = LIZIZ;
        if (packageManager2 == null) {
            Object obj = null;
            try {
                Context context = C0WE2.LIZIZ;
                if (context != null) {
                    packageManager = context.getPackageManager();
                } else {
                    packageManager = null;
                }
                LIZIZ = packageManager;
                return packageManager;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.os.com.ut.ap.app93", "getPackageMgr", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                if (!Result.m1872isFailureimpl(objCreateFailure)) {
                    obj = objCreateFailure;
                }
                return (PackageManager) obj;
            }
        }
        return packageManager2;
    }

    public static PackageInfo LIZIZ() {
        PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo;
        String packageName;
        PackageInfo packageInfo = LIZJ;
        if (packageInfo == null) {
            Object obj = null;
            try {
                PackageManager packageManagerLIZJ = LIZJ();
                if (packageManagerLIZJ != null) {
                    Context context = C0WE2.LIZIZ;
                    if (context != null) {
                        packageName = context.getPackageName();
                    } else {
                        packageName = null;
                    }
                    if (packageName == null) {
                        packageName = "";
                    }
                    packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(packageManagerLIZJ, packageName, 0);
                } else {
                    packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = null;
                }
                LIZJ = packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo;
                return packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.os.com.ut.ap.app93", "gpaci", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                if (!Result.m1872isFailureimpl(objCreateFailure)) {
                    obj = objCreateFailure;
                }
                return (PackageInfo) obj;
            }
        }
        return packageInfo;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(AppUtils.class), "firstInstallTime", "getFirstInstallTime()Ljava/lang/Long;");
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(AppUtils.class), "lastUpdateTime", "getLastUpdateTime()Ljava/lang/Long;");
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(AppUtils.class), "appVersionOri", "getAppVersionOri()Ljava/lang/String;");
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(AppUtils.class), "isFreshInstall", "isFreshInstall()Z");
        Reflection.property1(propertyReference1Impl4);
        LIZ = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
        LJII = new AppUtils();
        LIZLLL = C0G0J.LIZ(AFLambdaS306S0000000_10.get$arr$(90));
        LJ = C0G0J.LIZ(AFLambdaS306S0000000_10.get$arr$(92));
        LJFF = C0G0J.LIZ(AFLambdaS306S0000000_10.get$arr$(89));
        LJI = C0G0J.LIZ(AFLambdaS306S0000000_10.get$arr$(91));
    }
}
