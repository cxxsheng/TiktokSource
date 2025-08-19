package com.ss.android.ad.splash.parallax;

import X.C21355518b0;
import X.C21369918dK;
import android.content.Context;
import android.graphics.Region;
import android.view.MotionEvent;
import android.view.View;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public abstract class SplashParallaxHitProxy implements View.OnTouchListener {
    public final Context a;
    public final Region b;
    public final C21355518b0 c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;

    public abstract void LIZ();

    public abstract void LIZIZ();

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View v, MotionEvent event) {
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(event, "event");
        C21369918dK c21369918dK = (C21369918dK) this.f.getValue();
        C21355518b0 c21355518b0 = this.c;
        if (c21355518b0 == null || !c21355518b0.LIZ || c21369918dK == null) {
            return false;
        }
        c21369918dK.LIZIZ(event);
        return true;
    }

    public SplashParallaxHitProxy(Context context, Region region, C21355518b0 c21355518b0) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(region, "region");
        this.a = context;
        this.b = region;
        this.c = c21355518b0;
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 56));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 58));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 57));
    }
}
