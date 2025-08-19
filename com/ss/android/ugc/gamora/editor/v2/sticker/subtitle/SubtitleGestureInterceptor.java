package com.ss.android.ugc.gamora.editor.v2.sticker.subtitle;

import X.AbstractC732600Shj;
import X.C1FYK;
import X.C1FYP;
import X.C732820Si5;
import X.C733480Sj9;
import X.C736350Snm;
import X.C736370Sno;
import X.InterfaceC731890Sga;
import X.InterfaceC732430ShS;
import X.InterfaceC733950Sju;
import android.graphics.PointF;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class SubtitleGestureInterceptor extends AbstractC732600Shj implements InterfaceC732430ShS<BaseSticker> {
    public final Function0<InterfaceC733950Sju> a;
    public final int b;
    public final InterfaceC731890Sga c;
    public C733480Sj9 d;
    public int e;
    public int f;
    public float g;
    public boolean h;
    public final Lazy i;

    @Override // X.InterfaceC732430ShS
    public final void LJII() {
    }

    @Override // X.InterfaceC732430ShS
    public final void LJIIIZ() {
    }

    @Override // X.InterfaceC732430ShS
    public final void LJIIL() {
    }

    @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
    public final boolean onDoubleClick(MotionEvent motionEvent) {
        return true;
    }

    @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        return true;
    }

    @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
    public final boolean onMoveBegin(C1FYK c1fyk, float f, float f2) {
        return true;
    }

    @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
    public final void onMoveEnd(C1FYK c1fyk) {
    }

    @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
    public final void onMultiPointerDown(MotionEvent motionEvent, int[] iArr) {
    }

    @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
    public final void onMultiPointerMove(MotionEvent motionEvent, int[] iArr) {
    }

    @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
    public final void onMultiPointerSingleTapDown(MotionEvent motionEvent, int[] iArr) {
    }

    @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
    public final void onMultiPointerSingleTapUp(MotionEvent motionEvent, int[] iArr) {
    }

    @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
    public final void onMultiPointerUp(MotionEvent motionEvent, int[] iArr) {
    }

    @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
    public final boolean onPointerDown() {
        return true;
    }

    @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
    public final boolean onPointerUp() {
        return true;
    }

    @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
    public final boolean onRotation(float f) {
        return true;
    }

    @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
    public final boolean onRotationBegin(C1FYP c1fyp) {
        return true;
    }

    @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
    public final boolean onRotationEnd(float f) {
        return true;
    }

    @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
    public final boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        return true;
    }

    @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
    public final boolean onScaleEnd(float f) {
        return true;
    }

    @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        return true;
    }

    @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
    public final boolean onSingleTapUp(MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        return true;
    }

    @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
    public final boolean onUp(MotionEvent motionEvent) {
        return true;
    }

    public final void LIZ() {
        if (this.h) {
            return;
        }
        this.h = true;
        int[] iArr = this.a.invoke().LJJ().LIZJ;
        this.e = iArr[0];
        this.f = iArr[1];
        float f = this.b;
        C736350Snm.LIZ.getClass();
        this.g = f / C736350Snm.LJII(null);
    }

    @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
    public final boolean onSingleTapConfirmed(MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        C733480Sj9 c733480Sj9 = this.d;
        if (c733480Sj9 != null) {
            this.c.LIZ(c733480Sj9);
            return true;
        }
        return true;
    }

    @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
    public final boolean onMove(C1FYK detector) {
        Intrinsics.checkNotNullParameter(detector, "detector");
        C733480Sj9 c733480Sj9 = this.d;
        if (c733480Sj9 != null) {
            PointF pointF = detector.LJIIJ;
            c733480Sj9.LJLLI(pointF.x, pointF.y);
            return true;
        }
        return true;
    }

    @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
    public final boolean onScale(ScaleGestureDetector scaleFactor) {
        Intrinsics.checkNotNullParameter(scaleFactor, "scaleFactor");
        C733480Sj9 c733480Sj9 = this.d;
        if (c733480Sj9 != null) {
            c733480Sj9.LJLLL(scaleFactor.getScaleFactor());
            return true;
        }
        return true;
    }

    @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
    public final boolean onDown(MotionEvent event) {
        C736370Sno config;
        Function2<BaseSticker, Integer, RectF> function2;
        int iIntValue;
        Intrinsics.checkNotNullParameter(event, "event");
        LIZ();
        float rawX = event.getRawX() - this.e;
        float rawY = event.getRawY() - this.f;
        for (BaseSticker baseSticker : this.a.invoke().LJLLI()) {
            if ((baseSticker instanceof C733480Sj9) && C732820Si5.LJ((C733480Sj9) baseSticker) && (function2 = (config = this.a.invoke().getConfig()).LJIIIIZZ) != null) {
                Function0<Integer> function0 = config.LJI;
                if (function0 != null) {
                    iIntValue = function0.invoke().intValue();
                } else {
                    iIntValue = -1;
                }
                RectF rectFInvoke = function2.invoke(baseSticker, Integer.valueOf(iIntValue));
                if (rectFInvoke != null) {
                    float f = rectFInvoke.left;
                    float f2 = this.g;
                    if (baseSticker.LJJLJLI(rawX, rawY, new RectF(f * f2, rectFInvoke.top * f2, rectFInvoke.right * f2, rectFInvoke.bottom * f2))) {
                        C733480Sj9 c733480Sj9 = (C733480Sj9) baseSticker;
                        c733480Sj9.LJLL(rawX, rawY);
                        this.d = c733480Sj9;
                        return true;
                    }
                } else {
                    continue;
                }
            }
        }
        this.c.onClick();
        this.d = null;
        return true;
    }

    @Override // X.InterfaceC732430ShS
    public final /* bridge */ /* synthetic */ void LJIILL(BaseSticker baseSticker, float f, float f2) {
    }

    @Override // X.InterfaceC732430ShS
    public final boolean LJIIJJI(Object target, float f, float f2) {
        Intrinsics.checkNotNullParameter(target, "target");
        C733480Sj9 c733480Sj9 = this.d;
        if (c733480Sj9 != null) {
            this.c.LIZ(c733480Sj9);
            return true;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SubtitleGestureInterceptor(Function0<? extends InterfaceC733950Sju> stickerService, int i, InterfaceC731890Sga gestureInterceptListener) {
        Intrinsics.checkNotNullParameter(stickerService, "stickerService");
        Intrinsics.checkNotNullParameter(gestureInterceptListener, "gestureInterceptListener");
        this.a = stickerService;
        this.b = i;
        this.c = gestureInterceptListener;
        this.g = 1.0f;
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1296));
    }

    public final boolean LIZIZ(BaseSticker target, View touchLayer, float f, float f2) {
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(touchLayer, "touchLayer");
        C733480Sj9 c733480Sj9 = this.d;
        if (c733480Sj9 == null || !C732820Si5.LJ(c733480Sj9)) {
            return true;
        }
        c733480Sj9.LJLLI(f * touchLayer.getWidth(), f2 * touchLayer.getHeight());
        return true;
    }

    @Override // X.InterfaceC732430ShS
    public final /* bridge */ /* synthetic */ void LJIIIIZZ(BaseSticker baseSticker, float f, float f2, float f3, float f4) {
    }

    @Override // X.InterfaceC732430ShS
    public final BaseSticker LJIIJ(int i, int i2, float f, float f2, Function2 function2) {
        C736370Sno config;
        Function2<BaseSticker, Integer, RectF> function22;
        int iIntValue;
        LIZ();
        float f3 = f - this.e;
        float f4 = f2 - this.f;
        for (BaseSticker baseSticker : this.a.invoke().LJLLI()) {
            if ((baseSticker instanceof C733480Sj9) && C732820Si5.LJ((C733480Sj9) baseSticker) && (function22 = (config = this.a.invoke().getConfig()).LJIIIIZZ) != null) {
                Function0<Integer> function0 = config.LJI;
                if (function0 != null) {
                    iIntValue = function0.invoke().intValue();
                } else {
                    iIntValue = -1;
                }
                RectF rectFInvoke = function22.invoke(baseSticker, Integer.valueOf(iIntValue));
                if (rectFInvoke != null) {
                    float f5 = rectFInvoke.left;
                    float f6 = this.g;
                    if (baseSticker.LJJLJLI(f3, f4, new RectF(f5 * f6, rectFInvoke.top * f6, rectFInvoke.right * f6, rectFInvoke.bottom * f6))) {
                        C733480Sj9 c733480Sj9 = (C733480Sj9) baseSticker;
                        c733480Sj9.LJLL(f3, f4);
                        this.d = c733480Sj9;
                        return c733480Sj9;
                    }
                } else {
                    continue;
                }
            }
        }
        this.c.onClick();
        this.d = null;
        return (BaseSticker) this.i.getValue();
    }

    @Override // X.InterfaceC732430ShS
    public final boolean LJIILIIL(BaseSticker baseSticker, View touchLayer, float f, float f2, float f3, float f4, float f5, float f6, boolean z) {
        BaseSticker target = baseSticker;
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(touchLayer, "touchLayer");
        LIZIZ(target, touchLayer, f3, f4);
        return true;
    }

    @Override // X.InterfaceC732430ShS
    public final /* bridge */ /* synthetic */ boolean LJIILJJIL(BaseSticker baseSticker, View view, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, boolean z) {
        LIZIZ(baseSticker, view, f5, f6);
        return true;
    }
}
