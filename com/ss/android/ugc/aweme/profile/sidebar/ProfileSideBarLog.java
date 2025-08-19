package com.ss.android.ugc.aweme.profile.sidebar;

import X.C0XP8;
import com.ss.android.agilelogger.ALog;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public abstract class ProfileSideBarLog {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 633));

    public static void LIZLLL(String scene, String msg) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    public abstract String LJ();

    public final void LIZ(String scene, String msg) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(msg, "msg");
        ALog.isInitSuccess();
        ((C0XP8) this.LIZ.getValue()).e(scene, msg, null);
    }

    public final void LIZJ(String scene, String msg) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(msg, "msg");
        ALog.isInitSuccess();
        ((C0XP8) this.LIZ.getValue()).i(scene, msg);
    }

    public final void LIZIZ(String scene, String msg, Throwable th) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(msg, "msg");
        ALog.isInitSuccess();
        ((C0XP8) this.LIZ.getValue()).e(scene, msg, th);
    }
}
