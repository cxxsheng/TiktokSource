package com.ss.android.ugc.aweme.shortvideo.edit.nlehelper.timeline;

import X.C08H5;
import X.C0XNL;
import X.C1EV9;
import X.C1EVR;
import X.C1EVS;
import X.C1EVT;
import X.C1EVV;
import X.C1EVX;
import X.C1EVZ;
import X.C2194108bw;
import X.C2286541EVd;
import X.InterfaceC1109650esC;
import X.InterfaceC2286511EVa;
import X.InterfaceC2286641EVn;
import android.content.Context;
import android.graphics.Canvas;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.edit.nlehelper.timeline.TouchEvent;
import com.ss.android.ugc.aweme.shortvideo.edit.nlehelper.timeline.bean.TrackBean;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.v2;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class NLETimeLine extends C1EV9 {
    public long A;
    public float B;
    public long C;
    public final Lazy D;
    public C1EVT u;
    public C1EVV v;
    public final C1EVX w;
    public C1EVS x;
    public C1EVR y;
    public long z;

    @Override // X.C1EV9
    public final void LJFF() {
    }

    @Override // X.C1EV9
    public final void LJIIIIZZ() {
    }

    @Override // X.C1EV9
    public final void LJIIIZ() {
    }

    @Override // X.C1EV9
    public final void LJIIJJI() {
    }

    @Override // X.C1EV9
    public final void LJIIL() {
    }

    public final InterfaceC2286511EVa getProgressListener() {
        return null;
    }

    public final C1EVZ getTimeListener() {
        return null;
    }

    public final void setProgressListener(InterfaceC2286511EVa interfaceC2286511EVa) {
    }

    public final void setTimeListener(C1EVZ c1evz) {
    }

    public final C1EVV getClipListener() {
        return this.v;
    }

    @Override // X.C1EV9
    public int getChildTotalWidth() {
        return ((int) (this.A / this.B)) + getWidth();
    }

    public final C1EVT getRulerLevel() {
        C1EVT c1evt = this.u;
        if (c1evt != null) {
            return c1evt;
        }
        Intrinsics.throwUninitializedPropertyAccessException("rulerLevel");
        return null;
    }

    @Override // X.C1EV9
    public int getScrollRange() {
        return Math.max(0, getChildTotalWidth() - getWidth());
    }

    public final InterfaceC1109650esC getTrackApi() {
        return (InterfaceC1109650esC) this.D.getValue();
    }

    @Override // X.C1EV9
    public final void LJIIJ() {
        this.C = (long) (getScrollX() * this.B);
        if (getScrollX() == getChildTotalWidth() - getWidth()) {
            long j = this.z;
            long j2 = this.C;
            if (j <= j2) {
                j = j2;
            }
            this.C = j;
        }
        getTouchBlockEvent();
        TouchEvent.TouchBlock touchBlock = TouchEvent.TouchBlock.Sort;
    }

    @Override // X.C1EV9
    public final void LJI() {
        C1EVS c1evs = this.x;
        C1EVR c1evr = null;
        if (c1evs == null) {
            Intrinsics.throwUninitializedPropertyAccessException("trackLayer");
            c1evs = null;
        }
        Iterator<TrackBean> it = c1evs.LIZIZ.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            TrackBean next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            C2286541EVd c2286541EVd = c1evs.LIZJ.get(next);
            if (c2286541EVd != null) {
                float x = c2286541EVd.getX() - c1evs.LIZLLL.getScrollX();
                long j = c1evs.LIZLLL.C;
                c2286541EVd.f = x;
                c2286541EVd.h = j;
            }
        }
        C1EVR c1evr2 = this.y;
        if (c1evr2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rulerLayer");
        } else {
            c1evr = c1evr2;
        }
        C2194108bw c2194108bw = c1evr.LIZ;
        float x2 = c2194108bw.getX() - c1evr.LIZIZ.getScrollX();
        long j2 = c1evr.LIZIZ.C;
        c2194108bw.f = x2;
        c2194108bw.h = j2;
        c2194108bw.LIZLLL(false);
    }

    public final void setClipListener(C1EVV c1evv) {
        this.v = c1evv;
    }

    public final void setScaleRuler(float f) {
        this.B = f;
    }

    @Override // X.C1EV9
    public final void LIZLLL(MotionEvent motionEvent) {
        if (motionEvent != null) {
            motionEvent.getX();
        }
    }

    public final void setRulerLevel(C1EVT c1evt) {
        Intrinsics.checkNotNullParameter(c1evt, "<set-?>");
        this.u = c1evt;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
    }

    @Override // X.C1EV9
    public void setTouchBlock(TouchEvent.TouchBlock touchBlock) {
        Intrinsics.checkNotNullParameter(touchBlock, "touchBlock");
        super.setTouchBlock(touchBlock);
        getTrackX();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.dispatchDraw(canvas);
        C1EVR c1evr = this.y;
        if (c1evr == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rulerLayer");
            c1evr = null;
        }
        c1evr.getClass();
    }

    @Override // X.C1EV9
    public final void LIZ(boolean z) {
        if (z) {
            LIZJ((int) (getScrollX() - 10.0f));
        } else {
            LIZJ((int) (getScrollX() + 10.0f));
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        LIZLLL(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 2, getTrackX(), getTrackY(), 0));
    }

    @Override // X.C1EV9, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.nlehelper.ti.NLETimeLine", "com_ss_android_ugc_aweme_shortvideo_edit_nlehelper_timeline_NLETimeLine_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setMainEnd(long j) {
        long j2 = this.A;
        long j3 = this.z;
        if (j2 != j3 || j3 != j) {
            this.z = j;
            this.A = j;
            LJIILIIL(this.B, true);
            C1EVR c1evr = this.y;
            if (c1evr == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rulerLayer");
                c1evr = null;
            }
            c1evr.LIZ.setTotalProgress(c1evr.LIZIZ.A);
            c1evr.LIZ.LIZJ();
            c1evr.LIZIZ.requestLayout();
        }
    }

    @Override // X.C1EV9
    public final void LJ(double d, double d2) {
        C1EVR c1evr = this.y;
        C1EVR c1evr2 = null;
        if (c1evr == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rulerLayer");
            c1evr = null;
        }
        c1evr.LIZIZ.getRulerLevel();
        LJIILIIL((float) (this.B * (d / d2)), false);
        C1EVR c1evr3 = this.y;
        if (c1evr3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rulerLayer");
        } else {
            c1evr2 = c1evr3;
        }
        c1evr2.LIZIZ.getRulerLevel();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v0, types: [X.1EVX] */
    public NLETimeLine(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNull(context);
        this.w = new InterfaceC2286641EVn() { // from class: X.1EVX
            @Override // X.InterfaceC2286641EVn
            public final long E() {
                return this.LIZ.A;
            }

            @Override // X.InterfaceC2286641EVn
            public final long F() {
                return this.LIZ.z;
            }
        };
        this.z = Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;
        this.A = Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;
        this.B = 1.0f;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        C08H5.LIZ(50.0f, context2);
        this.D = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 207));
        Context context3 = getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        setRulerLevel(new C1EVT(this.B, context3));
        this.x = new C1EVS(this);
        this.y = new C1EVR(this);
        Context context4 = getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        this.B = 1500 / C08H5.LIZ(50.0f, context4);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        C1EVS c1evs = this.x;
        C1EVR c1evr = null;
        if (c1evs == null) {
            Intrinsics.throwUninitializedPropertyAccessException("trackLayer");
            c1evs = null;
        }
        Iterator<TrackBean> it = c1evs.LIZIZ.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            TrackBean next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            C2286541EVd c2286541EVd = c1evs.LIZJ.get(next);
            if (c2286541EVd != null) {
                c2286541EVd.measure(i, i2);
            }
        }
        C1EVR c1evr2 = this.y;
        if (c1evr2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rulerLayer");
        } else {
            c1evr = c1evr2;
        }
        c1evr.LIZ.measure(i, i2);
    }

    public final void LJIILIIL(float f, boolean z) {
        if (this.B == f && !z) {
            return;
        }
        this.B = Math.min(f, (this.A * 1.0f) / (getWidth() / 3));
        getRulerLevel().LIZ(this.B);
        C1EVS c1evs = this.x;
        C1EVR c1evr = null;
        if (c1evs == null) {
            Intrinsics.throwUninitializedPropertyAccessException("trackLayer");
            c1evs = null;
        }
        Iterator<TrackBean> it = c1evs.LIZIZ.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            TrackBean next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            C2286541EVd c2286541EVd = c1evs.LIZJ.get(next);
            if (c2286541EVd != null) {
                NLETimeLine nLETimeLine = c1evs.LIZLLL;
                c2286541EVd.LIZLLL(nLETimeLine.B, nLETimeLine.getRulerLevel().LIZIZ);
            }
        }
        C1EVR c1evr2 = this.y;
        if (c1evr2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rulerLayer");
        } else {
            c1evr = c1evr2;
        }
        C2194108bw c2194108bw = c1evr.LIZ;
        NLETimeLine nLETimeLine2 = c1evr.LIZIZ;
        float f2 = nLETimeLine2.B;
        long j = nLETimeLine2.getRulerLevel().LIZIZ;
        c2194108bw.d = f2;
        c2194108bw.e = j;
        c2194108bw.LIZJ();
        c2194108bw.invalidate();
        LIZJ((int) (this.C / f));
        requestLayout();
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        C1EVS c1evs = this.x;
        C1EVR c1evr = null;
        if (c1evs == null) {
            Intrinsics.throwUninitializedPropertyAccessException("trackLayer");
            c1evs = null;
        }
        Iterator<TrackBean> it = c1evs.LIZIZ.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            TrackBean next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            C2286541EVd c2286541EVd = c1evs.LIZJ.get(next);
            if (c2286541EVd != null) {
                c2286541EVd.setParentWidth(c1evs.LIZLLL.getWidth());
            }
        }
        C1EVR c1evr2 = this.y;
        if (c1evr2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rulerLayer");
        } else {
            c1evr = c1evr2;
        }
        c1evr.LIZ.setParentWidth(c1evr.LIZIZ.getWidth());
    }

    @Override // X.C1EV9, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        C1EVR c1evr = this.y;
        C1EVS c1evs = null;
        if (c1evr == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rulerLayer");
            c1evr = null;
        }
        c1evr.LIZ.layout((c1evr.LIZIZ.getWidth() / 2) + c1evr.LIZ.getXOffset(), 0, (int) ((c1evr.LIZIZ.getWidth() / 2) + c1evr.LIZ.getXOffset() + c1evr.LIZ.getHopeWidth()), (int) c1evr.LIZ.getHopeHeight());
        C1EVS c1evs2 = this.x;
        if (c1evs2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("trackLayer");
        } else {
            c1evs = c1evs2;
        }
        Iterator<TrackBean> it = c1evs.LIZIZ.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            TrackBean next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            C2286541EVd c2286541EVd = c1evs.LIZJ.get(next);
            if (c2286541EVd != null) {
                int xOffset = c2286541EVd.getXOffset();
                int xOffset2 = (int) (c2286541EVd.getXOffset() + c2286541EVd.getHopeWidth());
                int hopeHeight = (int) (c1evs.LIZ + (r2.LIZIZ * (c2286541EVd.getHopeHeight() + 2)));
                c2286541EVd.layout(xOffset, hopeHeight, xOffset2, (int) (hopeHeight + c2286541EVd.getHopeHeight()));
            }
        }
    }
}
