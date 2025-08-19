package com.ss.android.ugc.aweme.homepage.dialog_monitor.ui;

import X.C0WQM;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class UserActionConsumer {
    public final C0WQM LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;
    public float LIZLLL;
    public float LJ;
    public Boolean LJFF;

    public final int LIZ() {
        return ((Number) this.LIZIZ.getValue()).intValue();
    }

    public final int LIZIZ() {
        return ((Number) this.LIZJ.getValue()).intValue();
    }

    public UserActionConsumer(C0WQM listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ = listener;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(485));
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(445));
    }

    public final void onKeyEvent(Window window, View rootView, KeyEvent event) {
        Intrinsics.checkNotNullParameter(window, "window");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.getKeyCode() == 4) {
            this.LIZ.onBackEvent(window, rootView);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0128  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onTouchEvent(float r11, float r12, android.view.Window r13, android.view.View r14, int r15, float r16, float r17) {
        /*
            Method dump skipped, instructions count: 313
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.dialog_monitor.ui.UserActionConsumer.onTouchEvent(float, float, android.view.Window, android.view.View, int, float, float):void");
    }
}
