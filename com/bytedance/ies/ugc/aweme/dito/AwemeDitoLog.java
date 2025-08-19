package com.bytedance.ies.ugc.aweme.dito;

import X.InterfaceC1916680zrr;
import com.ss.android.agilelogger.ALog;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class AwemeDitoLog implements InterfaceC1916680zrr {
    public static final AwemeDitoLog LIZ = new AwemeDitoLog();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(115));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(114));

    public static int LIZ() {
        return ((Number) LIZJ.getValue()).intValue();
    }

    public static boolean LIZIZ() {
        return ((Boolean) LIZIZ.getValue()).booleanValue();
    }

    @Override // X.InterfaceC1916680zrr
    public final void d(String tag, Object obj) {
        String string;
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (LIZIZ() && 3 >= LIZ()) {
            if (obj == null || (string = obj.toString()) == null) {
                string = "";
            }
            ALog.d(tag, string);
        }
    }

    @Override // X.InterfaceC1916680zrr
    public final void i(String tag, Object obj) {
        String string;
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (LIZIZ() && 4 >= LIZ()) {
            if (obj == null || (string = obj.toString()) == null) {
                string = "";
            }
            ALog.i(tag, string);
        }
    }

    @Override // X.InterfaceC1916680zrr
    public final void w(String tag, Object obj) {
        String string;
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (LIZIZ() && 5 >= LIZ()) {
            if (obj == null || (string = obj.toString()) == null) {
                string = "";
            }
            ALog.w(tag, string);
        }
    }

    @Override // X.InterfaceC1916680zrr
    public final void e(String tag, Object obj) {
        String string;
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (LIZIZ() && 6 >= LIZ()) {
            if (obj == null || (string = obj.toString()) == null) {
                string = "";
            }
            ALog.e(tag, string);
            return;
        }
        if (obj == null) {
            return;
        }
        obj.toString();
    }
}
