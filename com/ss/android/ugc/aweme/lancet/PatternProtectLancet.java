package com.ss.android.ugc.aweme.lancet;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.regex.Pattern;
import me.ele.lancet.base.Origin;

/* loaded from: classes14.dex */
public class PatternProtectLancet {
    public static Pattern compile(String str) {
        try {
            return (Pattern) Origin.call();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.la.pat5", "com4", "java/lang/Throwable", ProfileManager.VERSION);
            removeLancet(th);
            Ensure.ensureNotReachHereWithLogType("TYPE_CRASH_PROTECT", th, "PATTERN_PROTECT_THROWABLE");
            return (Pattern) Origin.call();
        }
    }

    public static Throwable removeLancet(Throwable th) {
        if (th != null && th.getStackTrace() != null && th.getStackTrace().length != 0) {
            StackTraceElement[] stackTrace = th.getStackTrace();
            ArrayList arrayList = new ArrayList();
            for (StackTraceElement stackTraceElement : stackTrace) {
                if (stackTraceElement != null && stackTraceElement.getMethodName() != null && !stackTraceElement.getMethodName().contains("_PatternProtectLancet_")) {
                    arrayList.add(stackTraceElement);
                }
            }
            th.setStackTrace((StackTraceElement[]) arrayList.toArray(new StackTraceElement[0]));
        }
        return th;
    }

    public static Pattern compile(String str, int i) {
        try {
            return (Pattern) Origin.call();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.la.pat5", "com4", "java/lang/Throwable", ProfileManager.VERSION);
            removeLancet(th);
            Ensure.ensureNotReachHereWithLogType("TYPE_CRASH_PROTECT", th, "PATTERN_PROTECT_THROWABLE");
            return (Pattern) Origin.call();
        }
    }
}
