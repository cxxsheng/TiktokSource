package com.bytedance.oscar.common.launch;

import X.C0WE2;
import X.C2220861BpJ;
import X.C23447090o;
import X.C440030H7e;
import X.C827690WSe;
import X.C856840Xcd;
import X.C856890Xci;
import X.C856950Xco;
import X.C857000Xct;
import X.C857040Xcx;
import X.C857660Xdx;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.net.Uri;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.expore.ExploreServiceImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.oscar.common.device.DeviceUtils;
import com.bytedance.oscar.common.launch.LaunchTimeProvider;
import com.bytedance.oscar.common.net.NetMgr;
import com.bytedance.oscar.common.utils.app.AppUtils;
import com.bytedance.oscar.logger.LLog;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes14.dex */
public final class LaunchTimeProvider extends ContentProvider {
    public static final C827690WSe Companion = new Object() { // from class: X.0WSe
    };
    public static boolean IS_LAUNCHING = true;
    public static long LAUNCH_UPTIME_MILLS;

    public int com_bytedance_oscar_common_launch_LaunchTimeProvider__delete$___twin___(Uri uri, String str, String[] strArr) {
        return 0;
    }

    public String com_bytedance_oscar_common_launch_LaunchTimeProvider__getType$___twin___(Uri uri) {
        return null;
    }

    public Uri com_bytedance_oscar_common_launch_LaunchTimeProvider__insert$___twin___(Uri uri, ContentValues contentValues) {
        return null;
    }

    public Cursor com_bytedance_oscar_common_launch_LaunchTimeProvider__query$___twin___(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return null;
    }

    public int com_bytedance_oscar_common_launch_LaunchTimeProvider__update$___twin___(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return com_bytedance_oscar_common_launch_LaunchTimeProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_delete(this, uri, str, strArr);
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return com_bytedance_oscar_common_launch_LaunchTimeProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_getType(this, uri);
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        return com_bytedance_oscar_common_launch_LaunchTimeProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_insert(this, uri, contentValues);
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        return false;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return com_bytedance_oscar_common_launch_LaunchTimeProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_query(this, uri, strArr, str, strArr2, str2);
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return com_bytedance_oscar_common_launch_LaunchTimeProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_update(this, uri, contentValues, str, strArr);
    }

    public static String com_bytedance_oscar_common_launch_LaunchTimeProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_getType(LaunchTimeProvider launchTimeProvider, Uri uri) {
        ExploreServiceImpl.LJIIJ().onProviderCall("getType", uri, launchTimeProvider.getClass().getCanonicalName());
        return launchTimeProvider.com_bytedance_oscar_common_launch_LaunchTimeProvider__getType$___twin___(uri);
    }

    @Override // android.content.ContentProvider
    public void attachInfo(Context context, ProviderInfo providerInfo) {
        String packageName;
        super.attachInfo(context, providerInfo);
        LLog.LJIIIZ.getClass();
        LLog.LIZ = true;
        LLog.LIZIZ = context;
        LLog.LJII(null, null);
        C0WE2.LIZIZ = context;
        if (!C440030H7e.LIZ(context)) {
            return;
        }
        AppUtils.LJII.getClass();
        Context context2 = C0WE2.LIZIZ;
        if (context2 != null) {
            packageName = context2.getPackageName();
        } else {
            packageName = null;
        }
        if (StringsKt__StringsJVMKt.equals$default(packageName, "com.ss.android.ugc.aweme", false, 2, null) && KevaSpAopHook.getSharedPreferences(context, "oscar_sp_file", 0).getBoolean("oscar_on", false)) {
            C856950Xco.LIZ(context);
            try {
                try {
                    C856890Xci.LIZ();
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.os.com.lau.LaunchTimeProvider", "atti", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                }
                LAUNCH_UPTIME_MILLS = SystemClock.uptimeMillis();
                LLog.LJIIIZ.getClass();
                LLog.LJIIIIZZ("LaunchTimeProvider", "LaunchTimeProvider attachInfo start " + LAUNCH_UPTIME_MILLS, new Object[0]);
                C857660Xdx.LIZJ = true;
                C2220861BpJ.LIZ(context);
                NetMgr.LIZLLL.getClass();
                Lazy lazy = NetMgr.LIZJ;
                KProperty[] kPropertyArr = NetMgr.LIZ;
                ((C857000Xct) lazy.getValue()).LIZ();
                C23447090o.LIZ(new Runnable() { // from class: X.0WSc
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        LaunchTimeProvider.Companion.getClass();
                        LaunchTimeProvider.IS_LAUNCHING = false;
                    }
                });
                C857040Xcx.e.LJI();
                if (!Intrinsics.areEqual("com.bytedance.oscar.common.launchProvider", providerInfo.authority)) {
                    DeviceUtils.LJI.getClass();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context, C856840Xcd.LIZIZ, C856840Xcd.LIZ);
                    return;
                } else {
                    "Incorrect provider authority in manifest. Most likely due to a missing applicationId variable in application's build.gradle.".toString();
                    throw new IllegalStateException("Incorrect provider authority in manifest. Most likely due to a missing applicationId variable in application's build.gradle.");
                }
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.os.com.lau.LaunchTimeProvider", "atti", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
                return;
            }
        }
        LLog.LIZJ("LaunchTimeProvider", "抖音app需要讲oscar开关开启才能生效", new Object[0]);
    }

    public static Uri com_bytedance_oscar_common_launch_LaunchTimeProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_insert(LaunchTimeProvider launchTimeProvider, Uri uri, ContentValues contentValues) {
        ExploreServiceImpl.LJIIJ().onProviderCall("insert", uri, launchTimeProvider.getClass().getCanonicalName());
        return launchTimeProvider.com_bytedance_oscar_common_launch_LaunchTimeProvider__insert$___twin___(uri, contentValues);
    }

    public static int com_bytedance_oscar_common_launch_LaunchTimeProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_delete(LaunchTimeProvider launchTimeProvider, Uri uri, String str, String[] strArr) {
        ExploreServiceImpl.LJIIJ().onProviderCall("delete", uri, launchTimeProvider.getClass().getCanonicalName());
        return launchTimeProvider.com_bytedance_oscar_common_launch_LaunchTimeProvider__delete$___twin___(uri, str, strArr);
    }

    public static int com_bytedance_oscar_common_launch_LaunchTimeProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_update(LaunchTimeProvider launchTimeProvider, Uri uri, ContentValues contentValues, String str, String[] strArr) {
        ExploreServiceImpl.LJIIJ().onProviderCall("update", uri, launchTimeProvider.getClass().getCanonicalName());
        return launchTimeProvider.com_bytedance_oscar_common_launch_LaunchTimeProvider__update$___twin___(uri, contentValues, str, strArr);
    }

    public static Cursor com_bytedance_oscar_common_launch_LaunchTimeProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_query(LaunchTimeProvider launchTimeProvider, Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        ExploreServiceImpl.LJIIJ().onProviderCall("query", uri, launchTimeProvider.getClass().getCanonicalName());
        return launchTimeProvider.com_bytedance_oscar_common_launch_LaunchTimeProvider__query$___twin___(uri, strArr, str, strArr2, str2);
    }
}
