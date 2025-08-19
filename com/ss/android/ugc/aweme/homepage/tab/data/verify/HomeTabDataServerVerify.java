package com.ss.android.ugc.aweme.homepage.tab.data.verify;

import X.C1BON;
import X.C1BOO;
import X.C806920VeJ;
import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.homepage.log.PLog;
import com.ss.android.ugc.aweme.homepage.tab.data.verify.spi.HomeTabDataVerifyResult;
import com.ss.android.ugc.aweme.log.ab.HpHomeLogPerformanceOptExp;
import com.ss.android.ugc.aweme.miniapp_api.MicroConstants;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class HomeTabDataServerVerify {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(331));

    public static HomeTabDataVerifyResult LIZ(C1BOO data) {
        Object objCreateFailure;
        HomeTabDataVerifyResult homeTabDataVerifyResultLIZIZ;
        Intrinsics.checkNotNullParameter(data, "data");
        for (C1BON c1bon : (List) LIZ.getValue()) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            try {
                homeTabDataVerifyResultLIZIZ = c1bon.LIZIZ(data);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ho.tab.dat.ver.hom58", MicroConstants.Key.VERSION, "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (homeTabDataVerifyResultLIZIZ != HomeTabDataVerifyResult.SUCCESS) {
                C806920VeJ c806920VeJ = C806920VeJ.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(c1bon.getClass().getSimpleName());
                sb.append(" verify failed.");
                c806920VeJ.LIZLLL("HomeDataServerValidHandler", StringBuilderCache.release(sb));
                return homeTabDataVerifyResultLIZIZ;
            }
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                C806920VeJ c806920VeJ2 = C806920VeJ.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(c1bon.getClass().getSimpleName());
                sb2.append(" verify error. ");
                sb2.append(thM1869exceptionOrNullimpl.getMessage());
                c806920VeJ2.LIZ("HomeDataServerValidHandler", StringBuilderCache.release(sb2));
                HomeTabDataVerifyResult homeTabDataVerifyResult = HomeTabDataVerifyResult.ERROR;
                String message = thM1869exceptionOrNullimpl.getMessage();
                if (message == null) {
                    message = "unknown";
                }
                homeTabDataVerifyResult.setMessage(message);
                return homeTabDataVerifyResult;
            }
            C806920VeJ c806920VeJ3 = C806920VeJ.LIZIZ;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(c1bon.getClass().getSimpleName());
            sb3.append(' ');
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            sb3.append(objCreateFailure);
            sb3.append(" consume ");
            sb3.append(SystemClock.elapsedRealtime() - jElapsedRealtime);
            sb3.append("ms");
            String strRelease = StringBuilderCache.release(sb3);
            if (!HpHomeLogPerformanceOptExp.LIZ()) {
                c806920VeJ3.getClass();
                PLog.LJFF("HomeDataServerValidHandler", strRelease);
            }
        }
        return HomeTabDataVerifyResult.SUCCESS;
    }
}
