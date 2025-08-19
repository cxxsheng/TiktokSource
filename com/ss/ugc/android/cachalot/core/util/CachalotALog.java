package com.ss.ugc.android.cachalot.core.util;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.net.UnknownHostException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class CachalotALog {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(1015));

    @JvmStatic
    public static final void LIZLLL(String tag, String desc) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(desc, "desc");
        LJ(tag, desc);
    }

    public static void LJI(Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        LIZJ("RequestParamsCollector", "", throwable);
    }

    @JvmStatic
    public static final void LIZIZ(String tag, String desc) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(desc, "desc");
        LJFF(3, tag, desc);
    }

    public static void LJ(String tag, String desc) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(desc, "desc");
        LJFF(4, tag, desc);
    }

    public static String LIZ(String str, Throwable th) {
        String string;
        if (th != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append('\n');
            Throwable cause = th;
            while (true) {
                if (cause != null) {
                    if (cause instanceof UnknownHostException) {
                        string = "ALOG:UnknownHostException";
                        break;
                    }
                    cause = cause.getCause();
                } else {
                    StringWriter stringWriter = new StringWriter();
                    PrintWriter printWriter = new PrintWriter(stringWriter);
                    try {
                        th.printStackTrace(printWriter);
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.s.u.a.cac.co.uti.cac23", "gsta4tra1str", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                    printWriter.flush();
                    string = stringWriter.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    break;
                }
            }
            sb.append(string);
            return StringBuilderCache.release(sb);
        }
        return str;
    }

    @JvmStatic
    public static final void LIZJ(String tag, String desc, Throwable th) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(desc, "desc");
        LJFF(6, tag, LIZ(desc, th));
    }

    @JvmStatic
    public static final void LJFF(int i, String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CA_");
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        if (i >= 4) {
            CrashlyticsWrapper.log(i, strRelease, str2);
        }
    }

    @JvmStatic
    public static final void LJII(String tag, String desc, Throwable th) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(desc, "desc");
        LJFF(5, tag, LIZ(desc, th));
    }
}
