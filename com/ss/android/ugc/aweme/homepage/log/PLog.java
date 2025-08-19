package com.ss.android.ugc.aweme.homepage.log;

import X.InterfaceC1240890iHs;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.log.ab.HpHomeLogPerformanceOptExp;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public abstract class PLog {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 761));

    public static void LIZJ(String scene, String msg) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    public static void LJFF(String scene, String msg) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    public abstract String LJI();

    public abstract void LJII();

    public static void LJ(String scene, String msg) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (!HpHomeLogPerformanceOptExp.LIZ()) {
            LJFF(scene, msg);
        }
    }

    public final void LIZ(String scene, String msg) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(msg, "msg");
        ALog.isInitSuccess();
        ((InterfaceC1240890iHs) this.LIZ.getValue()).e(scene, msg, null);
    }

    public final void LIZLLL(String scene, String msg) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(msg, "msg");
        ALog.isInitSuccess();
        ((InterfaceC1240890iHs) this.LIZ.getValue()).i(scene, msg);
    }

    public final void LJIIIIZZ(String scene, String msg) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(msg, "msg");
        ALog.isInitSuccess();
        ((InterfaceC1240890iHs) this.LIZ.getValue()).e(scene, msg, null);
    }

    public final void LIZIZ(String scene, String msg, Throwable th) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(msg, "msg");
        ALog.isInitSuccess();
        ((InterfaceC1240890iHs) this.LIZ.getValue()).e(scene, msg, th);
    }
}
