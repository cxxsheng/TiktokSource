package com.ss.android.ugc.aweme.checkpoint;

import android.app.ActivityManager;
import android.app.ApplicationExitInfo;
import android.content.Context;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes3.dex */
public final class CheckPointExitInfoHelper {
    public static final CheckPointExitInfoHelper LIZ = new CheckPointExitInfoHelper();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(161));
    public static volatile Boolean LIZJ;

    public static Keva LIZJ() {
        return (Keva) LIZIZ.getValue();
    }

    public final boolean LIZ(Context context) {
        Boolean boolValueOf = LIZJ;
        if (boolValueOf == null) {
            synchronized (this) {
                boolValueOf = LIZJ;
                if (boolValueOf == null) {
                    boolValueOf = Boolean.valueOf(LIZIZ(context));
                    LIZJ = boolValueOf;
                }
            }
        }
        return boolValueOf.booleanValue();
    }

    public static boolean LIZIZ(Context context) {
        boolean z = false;
        if (!LIZJ().contains("exit_request_by_user")) {
            if (Build.VERSION.SDK_INT >= 30 && context != null) {
                try {
                    Object systemService = context.getSystemService("activity");
                    Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
                    List<ApplicationExitInfo> historicalProcessExitReasons = ((ActivityManager) systemService).getHistoricalProcessExitReasons(context.getPackageName(), 0, 1);
                    Intrinsics.checkNotNullExpressionValue(historicalProcessExitReasons, "getHistoricalProcessExitReasons(...)");
                    ApplicationExitInfo applicationExitInfo = (ApplicationExitInfo) CollectionsKt___CollectionsKt.firstOrNull((List) historicalProcessExitReasons);
                    if (applicationExitInfo != null && applicationExitInfo.getReason() == 10) {
                        z = true;
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.che2.che17", "glasapp2exii", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
        } else {
            z = LIZJ().getBoolean("exit_request_by_user", false);
        }
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new CheckPointExitInfoHelper$getExitInfoAndResetRepo$1(context, null), 2, null);
        return z;
    }
}
