package com.ss.android.ugc.aweme.account.log;

import X.InterfaceC1240890iHs;
import android.util.Log;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class AccountLog {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(163));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(399));

    @JvmStatic
    public static final void LIZIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        LIZ(4, "AwemeAccount", msg);
    }

    @JvmStatic
    public static final void LIZJ(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AwemeAccount-");
        sb.append(tag);
        LIZ(4, StringBuilderCache.release(sb), msg);
    }

    @JvmStatic
    public static final void LIZLLL(String tag, Throwable tr) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(tr, "tr");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AwemeAccount-");
        sb.append(tag);
        String strRelease = StringBuilderCache.release(sb);
        String stackTraceString = Log.getStackTraceString(tr);
        Intrinsics.checkNotNullExpressionValue(stackTraceString, "getStackTraceString(...)");
        LIZ(6, strRelease, stackTraceString);
    }

    @JvmStatic
    public static final void LIZ(int i, String where, String what) {
        Intrinsics.checkNotNullParameter(where, "where");
        Intrinsics.checkNotNullParameter(what, "what");
        if (!((Set) LIZ.getValue()).contains(Integer.valueOf(i))) {
            return;
        }
        if (i != 2 && i != 3) {
            if (i != 4) {
                if (i != 5 && i != 6) {
                    return;
                }
                ((InterfaceC1240890iHs) LIZIZ.getValue()).e(where, what, null);
                return;
            }
            ((InterfaceC1240890iHs) LIZIZ.getValue()).i(where, what);
            return;
        }
        ((InterfaceC1240890iHs) LIZIZ.getValue()).d(where, what);
    }
}
