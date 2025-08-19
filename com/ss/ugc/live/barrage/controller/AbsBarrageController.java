package com.ss.ugc.live.barrage.controller;

import X.AbstractC1610800ruV;
import X.C07T4;
import X.C1607210roi;
import X.C1607220roj;
import X.C1907707Sm;
import X.ChoreographerFrameCallbackC1610810ruW;
import X.InterfaceC1607230rok;
import X.SurfaceHolderCallbackC849240XDb;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.view.Choreographer;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import android.view.View;
import com.ss.ugc.live.barrage.barrage.AbsBarrage;
import com.ss.ugc.live.barrage.util.UtilsKt;
import com.xiaomi.push.BuildConfig;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes27.dex */
public abstract class AbsBarrageController {
    public static final /* synthetic */ KProperty[] LJIIJJI;
    public static boolean LJIIL;
    public AbsBarrage LIZLLL;
    public float LJ;
    public boolean LJII;
    public C07T4 LJIIIZ;
    public final View LJIIJ;
    public final C1607210roi LIZ = new C1607210roi(new InterfaceC1607230rok() { // from class: X.07Sa
        @Override // X.InterfaceC1607230rok
        public final void LIZ() {
        }

        @Override // X.InterfaceC1607230rok
        public final void LIZIZ(AbsBarrage absBarrage) {
            C07T4 c07t4 = this.LIZ.LJIIIZ;
            if (c07t4 != null) {
                C1907707Sm c1907707Sm = (C1907707Sm) c07t4;
                if (absBarrage instanceof C1908407St) {
                    ((HashSet) c1907707Sm.LIZ.g).remove(absBarrage);
                }
                c1907707Sm.LIZ.f1257t.LIZJ();
                c1907707Sm.LIZ.s.LIZJ();
            }
        }
    }, new ArrayList());
    public final Deque<AbsBarrage> LIZIZ = new LinkedList();
    public final Deque<AbsBarrage> LIZJ = new LinkedList();
    public final Lazy LJFF = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS834S0100000_3(this, 541));
    public boolean LJI = true;
    public final Lazy LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, 389));

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(AbsBarrageController.class), "valueAnimator", "getValueAnimator()Landroid/animation/ValueAnimator;");
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(AbsBarrageController.class), "frameAnimator", "getFrameAnimator()Lcom/ss/ugc/live/barrage/util/FrameAnimator;");
        Reflection.property1(propertyReference1Impl2);
        LJIIJJI = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    public void LIZLLL(Canvas canvas) {
    }

    public final AbstractC1610800ruV LJ() {
        Lazy lazy = this.LJIIIIZZ;
        KProperty[] kPropertyArr = LJIIJJI;
        return (AbstractC1610800ruV) lazy.getValue();
    }

    public final ValueAnimator LJFF() {
        Lazy lazy = this.LJFF;
        KProperty[] kPropertyArr = LJIIJJI;
        return (ValueAnimator) lazy.getValue();
    }

    public abstract void LJIIIZ(float f, C1607210roi c1607210roi);

    public final boolean LJIILLIIL() {
        if (!this.LJII) {
            if (this.LJI && LJIIL) {
                return true;
            }
            return false;
        }
        return true;
    }

    public void LIZIZ() {
        UtilsKt.LIZ();
        C07T4 c07t4 = this.LJIIIZ;
        if (c07t4 != null) {
            ((C1907707Sm) c07t4).LIZ("clearLists");
        }
        ((LinkedList) this.LIZIZ).clear();
        ((LinkedList) this.LIZJ).clear();
    }

    public final AbsBarrage LJI() {
        Iterator<AbsBarrage> it = this.LIZJ.iterator();
        Intrinsics.checkExpressionValueIsNotNull(it, "preparingList.iterator()");
        while (it.hasNext()) {
            AbsBarrage next = it.next();
            if (next.LIZIZ) {
                it.remove();
                LJII();
                return next;
            }
        }
        return null;
    }

    public final void LJII() {
        while (((LinkedList) this.LIZJ).size() <= 8 && ((LinkedList) this.LIZIZ).size() != 0) {
            AbsBarrage absBarrage = (AbsBarrage) ((LinkedList) this.LIZIZ).removeFirst();
            absBarrage.LJIILL(AbsBarrage.State.PREPARING);
            if (absBarrage.LJ) {
                ((LinkedList) this.LIZJ).addFirst(absBarrage);
            } else {
                ((LinkedList) this.LIZJ).add(absBarrage);
            }
        }
    }

    public final void LJIILIIL() {
        UtilsKt.LIZ();
        C07T4 c07t4 = this.LJIIIZ;
        if (c07t4 != null) {
            ((C1907707Sm) c07t4).LIZ("resume");
        }
        if (LJIILLIIL()) {
            if (LJ().LIZ == null) {
                LJ().LIZJ();
            }
        } else {
            if (!LJFF().isPaused()) {
                return;
            }
            LJFF().resume();
        }
    }

    public final void LJIILJJIL() {
        UtilsKt.LIZ();
        if (LJIILLIIL()) {
            if (LJ().LIZ == null) {
                LJ().LIZJ();
            }
        } else if (!LJFF().isRunning()) {
            LJFF().start();
        }
        LJII();
    }

    public final void LJIIJJI() {
        UtilsKt.LIZ();
        C07T4 c07t4 = this.LJIIIZ;
        if (c07t4 != null) {
            ((C1907707Sm) c07t4).LIZ("pause");
        }
        if (LJIILLIIL()) {
            if (LJ().LIZ != null) {
                AbstractC1610800ruV abstractC1610800ruVLJ = LJ();
                abstractC1610800ruVLJ.getClass();
                abstractC1610800ruVLJ.LIZLLL = System.currentTimeMillis() - abstractC1610800ruVLJ.LIZJ;
                abstractC1610800ruVLJ.LJ = true;
                ChoreographerFrameCallbackC1610810ruW choreographerFrameCallbackC1610810ruW = abstractC1610800ruVLJ.LIZ;
                if (choreographerFrameCallbackC1610810ruW != null) {
                    Choreographer.getInstance().removeFrameCallback(choreographerFrameCallbackC1610810ruW);
                    abstractC1610800ruVLJ.LIZ = null;
                    return;
                }
                return;
            }
            return;
        }
        if (LJFF().isPaused() || !LJFF().isRunning()) {
            return;
        }
        LJFF().pause();
    }

    public void LJIIL() {
        SurfaceHolderCallbackC849240XDb surfaceHolderCallbackC849240XDb;
        SurfaceHolder surfaceHolder;
        Canvas canvasLockCanvas;
        UtilsKt.LIZ();
        C07T4 c07t4 = this.LJIIIZ;
        if (c07t4 != null) {
            ((C1907707Sm) c07t4).LIZ(BuildConfig.BUILD_TYPE);
        }
        if (LJIILLIIL()) {
            AbstractC1610800ruV abstractC1610800ruVLJ = LJ();
            abstractC1610800ruVLJ.getClass();
            abstractC1610800ruVLJ.LIZLLL = System.currentTimeMillis() - abstractC1610800ruVLJ.LIZJ;
            abstractC1610800ruVLJ.LJ = true;
            ChoreographerFrameCallbackC1610810ruW choreographerFrameCallbackC1610810ruW = abstractC1610800ruVLJ.LIZ;
            if (choreographerFrameCallbackC1610810ruW != null) {
                Choreographer.getInstance().removeFrameCallback(choreographerFrameCallbackC1610810ruW);
                abstractC1610800ruVLJ.LIZ = null;
            }
        }
        LJFF().cancel();
        ((LinkedList) this.LIZIZ).clear();
        ((LinkedList) this.LIZJ).clear();
        this.LIZ.clear();
        this.LJIIJ.invalidate();
        View view = this.LJIIJ;
        if ((view instanceof SurfaceHolderCallbackC849240XDb) && (surfaceHolder = (surfaceHolderCallbackC849240XDb = (SurfaceHolderCallbackC849240XDb) view).d) != null && (canvasLockCanvas = surfaceHolder.lockCanvas()) != null) {
            canvasLockCanvas.drawColor(0, PorterDuff.Mode.CLEAR);
            SurfaceHolder surfaceHolder2 = surfaceHolderCallbackC849240XDb.d;
            if (surfaceHolder2 != null) {
                surfaceHolder2.unlockCanvasAndPost(canvasLockCanvas);
            }
        }
    }

    public final void LJIILL() {
        SurfaceHolderCallbackC849240XDb surfaceHolderCallbackC849240XDb;
        SurfaceHolder surfaceHolder;
        Canvas canvasLockCanvas;
        UtilsKt.LIZ();
        C07T4 c07t4 = this.LJIIIZ;
        if (c07t4 != null) {
            ((C1907707Sm) c07t4).LIZ("stop");
        }
        if (LJIILLIIL()) {
            if (LJ().LIZ != null) {
                AbstractC1610800ruV abstractC1610800ruVLJ = LJ();
                abstractC1610800ruVLJ.getClass();
                abstractC1610800ruVLJ.LIZLLL = System.currentTimeMillis() - abstractC1610800ruVLJ.LIZJ;
                abstractC1610800ruVLJ.LJ = true;
                ChoreographerFrameCallbackC1610810ruW choreographerFrameCallbackC1610810ruW = abstractC1610800ruVLJ.LIZ;
                if (choreographerFrameCallbackC1610810ruW != null) {
                    Choreographer.getInstance().removeFrameCallback(choreographerFrameCallbackC1610810ruW);
                    abstractC1610800ruVLJ.LIZ = null;
                }
            }
        } else if (LJFF().isRunning()) {
            LJFF().cancel();
        }
        this.LJIIJ.invalidate();
        View view = this.LJIIJ;
        if ((view instanceof SurfaceHolderCallbackC849240XDb) && (surfaceHolder = (surfaceHolderCallbackC849240XDb = (SurfaceHolderCallbackC849240XDb) view).d) != null && (canvasLockCanvas = surfaceHolder.lockCanvas()) != null) {
            canvasLockCanvas.drawColor(0, PorterDuff.Mode.CLEAR);
            SurfaceHolder surfaceHolder2 = surfaceHolderCallbackC849240XDb.d;
            if (surfaceHolder2 != null) {
                surfaceHolder2.unlockCanvasAndPost(canvasLockCanvas);
            }
        }
    }

    public void LJIIIIZZ(AbsBarrage absBarrage) {
        absBarrage.LJIILL(AbsBarrage.State.ADDED);
        LJIILJJIL();
    }

    public void LIZJ(Canvas canvas) {
        int size = this.LIZ.size();
        for (int i = 0; i < size; i++) {
            ((AbsBarrage) this.LIZ.get(i)).LJI(canvas);
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.07Sa] */
    public AbsBarrageController(View view) {
        this.LJIIJ = view;
    }

    public boolean LJIIJ(MotionEvent motionEvent) {
        RectF rectF;
        AbsBarrage absBarrage;
        AbsBarrage absBarrage2;
        RectF rectF2;
        AbsBarrage absBarrage3;
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if ((action != 2 && action != 3) || (absBarrage2 = this.LIZLLL) == null || (rectF2 = absBarrage2.LJFF) == null || !rectF2.contains(motionEvent.getX(), motionEvent.getY()) || (absBarrage3 = this.LIZLLL) == null) {
                    return false;
                }
                return absBarrage3.LJIIJJI(motionEvent, this.LJIIJ);
            }
            AbsBarrage absBarrage4 = this.LIZLLL;
            if (absBarrage4 == null || (rectF = absBarrage4.LJFF) == null || !rectF.contains(motionEvent.getX(), motionEvent.getY()) || (absBarrage = this.LIZLLL) == null) {
                return false;
            }
            return absBarrage.LJIIJJI(motionEvent, this.LJIIJ);
        }
        Iterator<AbsBarrage> it = this.LIZ.iterator();
        while (true) {
            C1607220roj c1607220roj = (C1607220roj) it;
            if (!c1607220roj.hasNext()) {
                break;
            }
            AbsBarrage absBarrage5 = (AbsBarrage) c1607220roj.next();
            if (absBarrage5.LJFF.contains(motionEvent.getX(), motionEvent.getY()) && absBarrage5.LJIIJJI(motionEvent, this.LJIIJ)) {
                this.LIZLLL = absBarrage5;
                return true;
            }
        }
        return false;
    }

    public final void LIZ(AbsBarrage absBarrage, boolean z) {
        UtilsKt.LIZ();
        if (z) {
            ((LinkedList) this.LIZIZ).addFirst(absBarrage);
        } else {
            ((LinkedList) this.LIZIZ).add(absBarrage);
        }
        LJIIIIZZ(absBarrage);
    }
}
