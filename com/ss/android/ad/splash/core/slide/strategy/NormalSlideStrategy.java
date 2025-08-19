package com.ss.android.ad.splash.core.slide.strategy;

import X.C21365118cY;
import X.C21369718dI;
import X.C2198208cb;
import X.InterfaceC21363318cG;
import X.InterfaceC21372218dh;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.RectF;
import android.view.MotionEvent;
import com.ss.android.ad.splash.core.slide.SlideStrategyType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.AFLambdaS384S0000000_26;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.ALambdaS928S0100000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class NormalSlideStrategy implements InterfaceC21363318cG {
    public static final RectF h;
    public final Context a;
    public final C21369718dI b;
    public final PointF c;
    public final Lazy d;
    public InterfaceC21372218dh e;
    public Function0<? extends RectF> f;
    public final List<RectF> g;

    static {
        RectF rectF = new RectF();
        rectF.setEmpty();
        h = rectF;
    }

    @Override // X.InterfaceC21363318cG
    public final void LIZIZ(Function0<? extends RectF> rectGetter) {
        Intrinsics.checkNotNullParameter(rectGetter, "rectGetter");
        this.f = rectGetter;
    }

    @Override // X.InterfaceC21363318cG
    public final void LJ(InterfaceC21372218dh callBack) {
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        this.e = callBack;
    }

    @Override // X.InterfaceC21363318cG
    public final void LIZJ(RectF clickRect) {
        Intrinsics.checkNotNullParameter(clickRect, "clickRect");
        ((ArrayList) this.g).add(clickRect);
    }

    @Override // X.InterfaceC21363318cG
    public final boolean onTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        int i = this.b.LIZ;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    LIZ(ev, AFLambdaS384S0000000_26.get$arr$(5));
                }
                return true;
            }
            LIZ(ev, new ALambdaS928S0100000_44(this, 27));
            return true;
        }
        LIZ(ev, new ALambdaS928S0100000_44(this, 26));
        return true;
    }

    public NormalSlideStrategy(Context context, C21369718dI slideModel) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(slideModel, "slideModel");
        this.a = context;
        this.b = slideModel;
        this.c = new PointF();
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 48));
        this.f = AFLambdaS342S0000000_44.get$arr$(100);
        this.g = new ArrayList();
    }

    public final void LIZ(MotionEvent motionEvent, Function1<? super MotionEvent, Boolean> function1) {
        InterfaceC21372218dh interfaceC21372218dh;
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 3 && (interfaceC21372218dh = this.e) != null) {
                    PointF pointF = this.c;
                    interfaceC21372218dh.LIZLLL(new C21365118cY(false, pointF.x, pointF.y, motionEvent.getRawX(), motionEvent.getRawY(), SlideStrategyType.SLIDE_STRATEGY_NORMAL, 0.0f));
                    return;
                }
                return;
            }
            Iterator it = ((ArrayList) this.g).iterator();
            while (it.hasNext()) {
                RectF rectF = (RectF) it.next();
                PointF pointF2 = this.c;
                if (rectF.contains(pointF2.x, pointF2.y) && rectF.contains(motionEvent.getRawX(), motionEvent.getRawY())) {
                    InterfaceC21372218dh interfaceC21372218dh2 = this.e;
                    if (interfaceC21372218dh2 != null) {
                        PointF pointF3 = this.c;
                        interfaceC21372218dh2.LIZ(pointF3.x, pointF3.y);
                        return;
                    }
                    return;
                }
            }
            if (this.b.LIZIZ) {
                RectF rectFInvoke = this.f.invoke();
                PointF pointF4 = this.c;
                if (!rectFInvoke.contains(pointF4.x, pointF4.y)) {
                    InterfaceC21372218dh interfaceC21372218dh3 = this.e;
                    if (interfaceC21372218dh3 != null) {
                        PointF pointF5 = this.c;
                        interfaceC21372218dh3.LIZLLL(new C21365118cY(false, pointF5.x, pointF5.y, motionEvent.getRawX(), motionEvent.getRawY(), SlideStrategyType.SLIDE_STRATEGY_NORMAL, 0.0f));
                        return;
                    }
                    return;
                }
            }
            if (!function1.invoke(motionEvent).booleanValue()) {
                InterfaceC21372218dh interfaceC21372218dh4 = this.e;
                if (interfaceC21372218dh4 != null) {
                    PointF pointF6 = this.c;
                    interfaceC21372218dh4.LIZLLL(new C21365118cY(false, pointF6.x, pointF6.y, motionEvent.getRawX(), motionEvent.getRawY(), SlideStrategyType.SLIDE_STRATEGY_NORMAL, 0.0f));
                    return;
                }
                return;
            }
            double d = 2;
            float fPow = ((float) Math.pow(this.c.x - motionEvent.getRawX(), d)) + ((float) Math.pow(this.c.y - motionEvent.getRawY(), d));
            if (fPow >= ((float) Math.pow(((Number) this.d.getValue()).floatValue(), d))) {
                InterfaceC21372218dh interfaceC21372218dh5 = this.e;
                if (interfaceC21372218dh5 == null) {
                    return;
                }
                PointF pointF7 = this.c;
                interfaceC21372218dh5.LIZLLL(new C21365118cY(true, pointF7.x, pointF7.y, motionEvent.getRawX(), motionEvent.getRawY(), SlideStrategyType.SLIDE_STRATEGY_NORMAL, C2198208cb.LIZLLL((float) Math.sqrt(fPow), this.a)));
                return;
            }
            InterfaceC21372218dh interfaceC21372218dh6 = this.e;
            if (interfaceC21372218dh6 == null) {
                return;
            }
            PointF pointF8 = this.c;
            interfaceC21372218dh6.LIZLLL(new C21365118cY(false, pointF8.x, pointF8.y, motionEvent.getRawX(), motionEvent.getRawY(), SlideStrategyType.SLIDE_STRATEGY_NORMAL, C2198208cb.LIZLLL((float) Math.sqrt(fPow), this.a)));
            return;
        }
        this.c.x = motionEvent.getRawX();
        this.c.y = motionEvent.getRawY();
    }
}
