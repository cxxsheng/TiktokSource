package com.ss.android.ugc.aweme.common.circle;

import X.C12NW;
import X.C12NX;
import com.bytedance.apm.util.ThreadUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.circle.experiment.AbFilterLabelUseServerTimeSettings;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class AbFilterTimeUtils {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(503));

    public static long LIZ() {
        if (((Boolean) AbFilterLabelUseServerTimeSettings.LIZ.getValue()).booleanValue()) {
            C12NW c12nw = C12NX.LIZ;
            if (c12nw != null) {
                return c12nw.LJ.invoke().longValue();
            }
            return 0L;
        }
        return System.currentTimeMillis();
    }

    public static boolean LIZLLL(String key) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(key, "key");
        if (key.length() == 8) {
            try {
                objCreateFailure = Long.valueOf(Long.parseLong(key));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com.ci.abf2", "iskfor", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1873isSuccessimpl(objCreateFailure)) {
                ((Number) objCreateFailure).longValue();
                return true;
            }
            return false;
        }
        return false;
    }

    public static long LIZIZ(String dateString) {
        Object objCreateFailure;
        SimpleDateFormat simpleDateFormat;
        Intrinsics.checkNotNullParameter(dateString, "dateString");
        try {
            if (ThreadUtils.isMainThread()) {
                simpleDateFormat = (SimpleDateFormat) LIZ.getValue();
            } else {
                simpleDateFormat = new SimpleDateFormat("yyyyMMdd", Locale.CHINA);
            }
            objCreateFailure = simpleDateFormat.parse(dateString);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com.ci.abf2", "dattimil", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        Date date = (Date) objCreateFailure;
        if (date == null) {
            return 0L;
        }
        return date.getTime();
    }

    public static String LIZJ(int i, String dateString) {
        DateFormat simpleDateFormat;
        Intrinsics.checkNotNullParameter(dateString, "dateString");
        if (i == 0) {
            return dateString;
        }
        long jLIZIZ = LIZIZ(dateString);
        if (jLIZIZ == 0) {
            return "";
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(jLIZIZ);
        calendar.add(5, i);
        Date date = new Date(calendar.getTimeInMillis());
        if (ThreadUtils.isMainThread()) {
            simpleDateFormat = (DateFormat) LIZ.getValue();
        } else {
            simpleDateFormat = new SimpleDateFormat("yyyyMMdd", Locale.CHINA);
        }
        String str = simpleDateFormat.format(date);
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }
}
