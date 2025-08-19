package com.bytedance.android.xr.utils;

import X.AbstractC1817840xIR;
import X.C1824700xTV;
import X.InterfaceC1817040xH9;
import X.InterfaceC1819490xL6;
import X.InterfaceC1820380xMX;
import X.InterfaceC1837660xoP;
import android.content.Context;
import android.util.Log;
import com.bytedance.android.xferrari.network.utils.XQExceptionMonitor;
import com.bytedance.android.xr.business.event.XrRtcMonitorHelper;
import com.bytedance.android.xr.utils.XrHostUtils;
import com.bytedance.android.xrsdk.api.host.IXrtcHostService;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class XrHostUtils {
    public static InterfaceC1819490xL6 LIZ;
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(182));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(181));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(184));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(180));
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(183));
    public static volatile boolean LJI;
    public static volatile boolean LJII;

    public static IXrtcHostService LIZLLL() {
        Object value = LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (IXrtcHostService) value;
    }

    public static InterfaceC1817040xH9 LJ() {
        return (InterfaceC1817040xH9) LJFF.getValue();
    }

    public static void LJII() {
        if (LJI && LJII) {
            InterfaceC1819490xL6 interfaceC1819490xL6 = LIZ;
            if (interfaceC1819490xL6 != null) {
                interfaceC1819490xL6.onEnd();
            }
            LJI = false;
            LJII = false;
        }
    }

    public static Long LJFF(String secUid) {
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        InterfaceC1817040xH9 interfaceC1817040xH9LJ = LJ();
        if (interfaceC1817040xH9LJ != null) {
            return interfaceC1817040xH9LJ.LJJII(secUid);
        }
        return null;
    }

    public static Pair LJIIIIZZ(long j) {
        Pair<Boolean, String> pairLJI;
        InterfaceC1817040xH9 interfaceC1817040xH9LJ = LJ();
        if (interfaceC1817040xH9LJ == null || (pairLJI = interfaceC1817040xH9LJ.LJI(j)) == null) {
            return new Pair(Boolean.FALSE, null);
        }
        return pairLJI;
    }

    public static void LIZ(boolean z, Function0 onSuccess) {
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        LIZLLL().endWatchLiveForCall(z, onSuccess);
    }

    public static void LJIIIZ(final String str, final String secUid, final AbstractC1817840xIR callback) {
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        Intrinsics.checkNotNullParameter(callback, "callback");
        InterfaceC1817040xH9 interfaceC1817040xH9LJ = LJ();
        if (interfaceC1817040xH9LJ != null) {
            interfaceC1817040xH9LJ.LJIJJLI(str, secUid, new InterfaceC1837660xoP<C1824700xTV>() { // from class: X.0xIN
                @Override // X.InterfaceC1837660xoP
                public final void onError(Throwable throwable) {
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                    InterfaceC1819490xL6 interfaceC1819490xL6 = XrHostUtils.LIZ;
                    XrHostUtils.LJI(1, str, secUid, false);
                    callback.LIZ(throwable);
                }

                @Override // X.InterfaceC1837660xoP
                public final void onResult(C1824700xTV c1824700xTV) {
                    boolean z;
                    C1824700xTV c1824700xTV2 = c1824700xTV;
                    InterfaceC1819490xL6 interfaceC1819490xL6 = XrHostUtils.LIZ;
                    String str2 = str;
                    String str3 = secUid;
                    if (c1824700xTV2 != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    XrHostUtils.LJI(1, str2, str3, z);
                    callback.LIZIZ(c1824700xTV2);
                }
            });
        }
    }

    public static String LIZJ(Context context, String str, String str2, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        InterfaceC1817040xH9 interfaceC1817040xH9LJ = LJ();
        if (interfaceC1817040xH9LJ != null) {
            return interfaceC1817040xH9LJ.LJIJJ(context, str, str2, z);
        }
        return null;
    }

    public static void LJI(int i, String str, String str2, boolean z) {
        String stackTraceString;
        XrRtcMonitorHelper xrRtcMonitorHelper = XrRtcMonitorHelper.LIZ;
        if (z) {
            stackTraceString = null;
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("XrUserImpl, uid=");
            sb.append(str);
            sb.append(", secUid=");
            sb.append(str2);
            stackTraceString = Log.getStackTraceString(new IllegalArgumentException(StringBuilderCache.release(sb)));
        }
        XrRtcMonitorHelper.LJJIII(str, str2, 2, i, z ? 1 : 0, stackTraceString);
        if (!z) {
            XQExceptionMonitor.Module module = XQExceptionMonitor.Module.QUERY_USER_INFO;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("XrUserImpl query user info failed, uid=");
            sb2.append(str);
            sb2.append(", secUid=");
            sb2.append(str2);
            XQExceptionMonitor.LIZ("XrUserImpl query user info failed", module, new IllegalArgumentException(StringBuilderCache.release(sb2)));
        }
    }

    public static void LJIIJ(Context context, String str, String str2, boolean z, Function1 function1, int i) {
        Function1 function12 = function1;
        boolean z2 = z;
        if ((i & 8) != 0) {
            z2 = false;
        }
        if ((i & 16) != 0) {
            function12 = null;
        }
        Intrinsics.checkNotNullParameter(context, "context");
        InterfaceC1817040xH9 interfaceC1817040xH9LJ = LJ();
        if (interfaceC1817040xH9LJ != null) {
            interfaceC1817040xH9LJ.LJJIL(context, str, str2, function12, z2);
        }
    }

    public static void LIZIZ(Context context, String str, String str2, String followStatus, boolean z, String str3, InterfaceC1820380xMX interfaceC1820380xMX) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(followStatus, "followStatus");
        InterfaceC1817040xH9 interfaceC1817040xH9LJ = LJ();
        if (interfaceC1817040xH9LJ != null) {
            interfaceC1817040xH9LJ.LJJIJIIJIL(context, str, str2, followStatus, z, str3, interfaceC1820380xMX);
        }
    }
}
