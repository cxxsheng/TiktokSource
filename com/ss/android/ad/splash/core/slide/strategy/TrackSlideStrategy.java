package com.ss.android.ad.splash.core.slide.strategy;

import X.C0X7D;
import X.C21365118cY;
import X.C21369718dI;
import X.C21369818dJ;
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
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.AFLambdaS384S0000000_26;
import kotlin.jvm.internal.ALambdaS928S0100000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class TrackSlideStrategy implements InterfaceC21363318cG {
    public final Context a;
    public final C21369718dI b;
    public final C21369818dJ c;
    public final PointF d;
    public InterfaceC21372218dh e;
    public Function0<? extends RectF> f;
    public final boolean g;
    public final List<RectF> h;
    public final float i;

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
        ((ArrayList) this.h).add(clickRect);
    }

    @Override // X.InterfaceC21363318cG
    public final boolean onTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        int i = this.b.LIZ;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    LIZ(ev, AFLambdaS384S0000000_26.get$arr$(6));
                }
                return true;
            }
            LIZ(ev, new ALambdaS928S0100000_44(this, 29));
            return true;
        }
        LIZ(ev, new ALambdaS928S0100000_44(this, 28));
        return true;
    }

    public TrackSlideStrategy(Context context, C21369718dI slideModel) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(slideModel, "slideModel");
        this.a = context;
        this.b = slideModel;
        this.c = new C21369818dJ();
        this.d = new PointF();
        this.f = AFLambdaS342S0000000_44.get$arr$(101);
        this.g = slideModel.LIZIZ;
        this.h = new ArrayList();
        float f = slideModel.LIZLLL;
        this.i = f <= 0.0f ? 120.0f : f;
    }

    public final void LIZ(MotionEvent motionEvent, Function1<? super MotionEvent, Boolean> function1) {
        this.c.onTouchEvent(motionEvent);
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 3) {
                    C21369818dJ c21369818dJ = this.c;
                    float f = c21369818dJ.LIZIZ;
                    c21369818dJ.LIZIZ = 0.0f;
                    c21369818dJ.LIZ.set(0.0f, 0.0f);
                    InterfaceC21372218dh interfaceC21372218dh = this.e;
                    if (interfaceC21372218dh != null) {
                        PointF pointF = this.d;
                        interfaceC21372218dh.LIZLLL(new C21365118cY(false, pointF.x, pointF.y, motionEvent.getRawX(), motionEvent.getRawY(), SlideStrategyType.SLIDE_STRATEGY_TRACK, f));
                        return;
                    }
                    return;
                }
                return;
            }
            Iterator it = ((ArrayList) this.h).iterator();
            while (it.hasNext()) {
                RectF rectF = (RectF) it.next();
                PointF pointF2 = this.d;
                if (rectF.contains(pointF2.x, pointF2.y) && rectF.contains(motionEvent.getRawX(), motionEvent.getRawY())) {
                    InterfaceC21372218dh interfaceC21372218dh2 = this.e;
                    if (interfaceC21372218dh2 != null) {
                        PointF pointF3 = this.d;
                        interfaceC21372218dh2.LIZ(pointF3.x, pointF3.y);
                        return;
                    }
                    return;
                }
            }
            if (this.g) {
                RectF rectFInvoke = this.f.invoke();
                PointF pointF4 = this.d;
                if (!rectFInvoke.contains(pointF4.x, pointF4.y)) {
                    InterfaceC21372218dh interfaceC21372218dh3 = this.e;
                    if (interfaceC21372218dh3 != null) {
                        PointF pointF5 = this.d;
                        interfaceC21372218dh3.LIZLLL(new C21365118cY(false, pointF5.x, pointF5.y, motionEvent.getRawX(), motionEvent.getRawY(), SlideStrategyType.SLIDE_STRATEGY_TRACK, 0.0f));
                        return;
                    }
                    return;
                }
            }
            if (!function1.invoke(motionEvent).booleanValue()) {
                InterfaceC21372218dh interfaceC21372218dh4 = this.e;
                if (interfaceC21372218dh4 != null) {
                    PointF pointF6 = this.d;
                    interfaceC21372218dh4.LIZLLL(new C21365118cY(false, pointF6.x, pointF6.y, motionEvent.getRawX(), motionEvent.getRawY(), SlideStrategyType.SLIDE_STRATEGY_TRACK, 0.0f));
                    return;
                }
                return;
            }
            float f2 = this.c.LIZIZ;
            if (f2 >= C0X7D.LIZJ(this.a, this.i)) {
                InterfaceC21372218dh interfaceC21372218dh5 = this.e;
                if (interfaceC21372218dh5 != null) {
                    PointF pointF7 = this.d;
                    interfaceC21372218dh5.LIZLLL(new C21365118cY(true, pointF7.x, pointF7.y, motionEvent.getRawX(), motionEvent.getRawY(), SlideStrategyType.SLIDE_STRATEGY_TRACK, C2198208cb.LIZLLL(f2, this.a)));
                }
            } else {
                InterfaceC21372218dh interfaceC21372218dh6 = this.e;
                if (interfaceC21372218dh6 != null) {
                    PointF pointF8 = this.d;
                    interfaceC21372218dh6.LIZLLL(new C21365118cY(false, pointF8.x, pointF8.y, motionEvent.getRawX(), motionEvent.getRawY(), SlideStrategyType.SLIDE_STRATEGY_TRACK, C2198208cb.LIZLLL(f2, this.a)));
                }
            }
            C21369818dJ c21369818dJ2 = this.c;
            c21369818dJ2.LIZIZ = 0.0f;
            c21369818dJ2.LIZ.set(0.0f, 0.0f);
            return;
        }
        this.d.set(motionEvent.getRawX(), motionEvent.getRawY());
    }
}
