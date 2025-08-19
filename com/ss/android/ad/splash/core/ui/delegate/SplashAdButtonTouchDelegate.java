package com.ss.android.ad.splash.core.ui.delegate;

import X.C21355518b0;
import X.C21369918dK;
import X.C847440X6d;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public abstract class SplashAdButtonTouchDelegate implements View.OnTouchListener {
    public static final /* synthetic */ int g = 0;
    public final View a;
    public final Rect b;
    public final C21355518b0 c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;

    public abstract void LIZ(float f, float f2);

    public abstract void LIZIZ(float f, float f2);

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View v, MotionEvent event) {
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(event, "event");
        C21369918dK c21369918dK = (C21369918dK) this.f.getValue();
        C21355518b0 c21355518b0 = this.c;
        if (c21355518b0 != null && c21355518b0.LIZ && c21369918dK != null) {
            c21369918dK.LIZIZ(event);
            return true;
        }
        if (event.getAction() != 1) {
            return true;
        }
        Rect rectLIZ = C847440X6d.LIZ(this.b, this.a);
        if (rectLIZ == null) {
            return true;
        }
        if (rectLIZ.contains((int) event.getRawX(), (int) event.getRawY())) {
            LIZ(event.getRawX(), event.getRawY());
            return true;
        }
        LIZIZ(event.getRawX(), event.getRawY());
        return true;
    }

    public SplashAdButtonTouchDelegate(View baseView, Rect scaleArea, C21355518b0 c21355518b0) {
        Intrinsics.checkNotNullParameter(baseView, "baseView");
        Intrinsics.checkNotNullParameter(scaleArea, "scaleArea");
        this.a = baseView;
        this.b = scaleArea;
        this.c = c21355518b0;
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 49));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 51));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 50));
    }
}
