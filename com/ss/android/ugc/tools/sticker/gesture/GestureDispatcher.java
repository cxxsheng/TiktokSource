package com.ss.android.ugc.tools.sticker.gesture;

import O.O;
import X.AbstractC732600Shj;
import X.C1FYK;
import X.C1FYP;
import X.C1IGN;
import X.C731880SgZ;
import X.C732610Shk;
import X.C734770SlE;
import X.C736370Sno;
import X.C737430SpW;
import X.InterfaceC734430Skg;
import X.InterfaceC734820SlJ;
import android.graphics.PointF;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.tools.sticker.ab.FixRecordStickerRotation;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS8S0100002_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public class GestureDispatcher extends AbstractC732600Shj {
    public final InterfaceC734430Skg a;
    public final C736370Sno b;
    public ViewGroup c;
    public int d;
    public final List<InterfaceC734820SlJ> e;
    public BaseSticker f;
    public boolean g;
    public boolean h;
    public Function1<? super BaseSticker, Unit> i;
    public Function1<? super BaseSticker, Unit> j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f14091m;
    public boolean n;
    public long o;
    public boolean p;
    public final List<BaseSticker> q;
    public final List<BaseSticker> r;

    public boolean LJFF(BaseSticker sticker) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        return false;
    }

    public final boolean LIZIZ() {
        if (!this.l && !this.n && !this.f14091m) {
            return false;
        }
        return true;
    }

    public final void LJ() {
        ((ArrayList) this.q).clear();
        ((ArrayList) this.r).clear();
        for (BaseSticker baseSticker : CollectionsKt___CollectionsKt.reversed(this.a.LJLLI())) {
            if (LJFF(baseSticker)) {
                ((ArrayList) this.r).add(baseSticker);
            } else {
                ((ArrayList) this.q).add(baseSticker);
            }
        }
    }

    @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
    public boolean onDoubleClick(MotionEvent motionEvent) {
        if (!this.g) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[GestureDispatcher:onDoubleClick] target: ");
        sb.append(this.f);
        C737430SpW.LIZ(StringBuilderCache.release(sb));
        BaseSticker baseSticker = this.f;
        if (baseSticker != null) {
            baseSticker.LJLJLJ(null);
            return true;
        }
        return this.p;
    }

    @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
    public boolean onSingleTapConfirmed(MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        if (!this.g) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[GestureDispatcher:onSingleTapConfirmed] target: ");
        sb.append(this.f);
        C737430SpW.LIZ(StringBuilderCache.release(sb));
        BaseSticker baseSticker = this.f;
        if (baseSticker != null) {
            return baseSticker.LJLJJLL();
        }
        return this.p;
    }

    public final float LIZ(float f) {
        ViewGroup.LayoutParams layoutParams;
        try {
            ViewGroup viewGroup = this.c;
            ViewGroup.LayoutParams layoutParams2 = null;
            if (viewGroup != null) {
                layoutParams = viewGroup.getLayoutParams();
            } else {
                layoutParams = null;
            }
            if (layoutParams instanceof FrameLayout.LayoutParams) {
                ViewGroup viewGroup2 = this.c;
                if (viewGroup2 != null) {
                    layoutParams2 = viewGroup2.getLayoutParams();
                }
                Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                f -= ((FrameLayout.LayoutParams) layoutParams2).topMargin;
                return f;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.t.st.ges.GestureDispatcher", "calculateRealYInContainer", "java/lang/Exception", ProfileManager.VERSION);
            C737430SpW.LIZIZ(O.C("calculateRealYInContainer failed: ", e.getMessage()));
        }
        return C734770SlE.LJFF(f, this.c);
    }

    @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
    public boolean onRotation(float f) {
        BaseSticker baseSticker;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[GestureDispatcher:onRotation] target: ");
        sb.append(this.f);
        sb.append(", isInRotate: ");
        sb.append(this.n);
        sb.append(", deltaAngle: ");
        sb.append(f);
        C737430SpW.LIZ(StringBuilderCache.release(sb));
        if (!this.n || (baseSticker = this.f) == null || !baseSticker.n) {
            return false;
        }
        if (this.h) {
            Iterator it = ((ArrayList) this.e).iterator();
            while (it.hasNext()) {
                ((InterfaceC734820SlJ) it.next()).LJIIIIZZ(baseSticker);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[GestureDispatcher:onRotation] target: ");
            sb2.append(this.f);
            sb2.append(", intercept: ");
            sb2.append(false);
            C737430SpW.LIZ(StringBuilderCache.release(sb2));
        }
        this.k = true;
        baseSticker.LJLLILLLL(f);
        return true;
    }

    @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
    public final boolean onDown(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!this.g) {
            return false;
        }
        this.f = null;
        this.p = false;
        float fLIZJ = C734770SlE.LIZJ(event.getRawX(), this.c);
        float fLIZ = LIZ(event.getRawY());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[GestureDispatcher:onDown] realX: ");
        sb.append(fLIZJ);
        sb.append(", realY: ");
        sb.append(fLIZ);
        sb.append(", rawX: ");
        sb.append(event.getRawX());
        sb.append(", rawY: ");
        sb.append(event.getRawY());
        C737430SpW.LIZ(StringBuilderCache.release(sb));
        boolean zLJIILJJIL = this.a.LJIILJJIL(null);
        BaseSticker baseStickerLIZLLL = LIZLLL(fLIZJ, fLIZ);
        if (baseStickerLIZLLL != null) {
            baseStickerLIZLLL.LJLL(fLIZJ, fLIZ);
            LJI(baseStickerLIZLLL, fLIZJ, fLIZ);
            LIZJ(baseStickerLIZLLL, new ALambdaS8S0100002_17(baseStickerLIZLLL, fLIZJ, fLIZ, 5));
            this.l = true;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[GestureDispatcher:onDown] raw: ");
            sb2.append(event.getX());
            sb2.append(", ");
            sb2.append(event.getY());
            sb2.append(", real: ");
            sb2.append(fLIZJ);
            sb2.append(", ");
            sb2.append(fLIZ);
            sb2.append(", isInMove: ");
            sb2.append(this.l);
            sb2.append(", target: ");
            sb2.append(baseStickerLIZLLL);
            C737430SpW.LIZ(StringBuilderCache.release(sb2));
            return true;
        }
        this.p = zLJIILJJIL;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("[GestureDispatcher:onDown] helpBoxResult: ");
        sb3.append(this.p);
        C737430SpW.LIZ(StringBuilderCache.release(sb3));
        if (!this.p && !(this instanceof C732610Shk)) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
    public boolean onMove(C1FYK detector) {
        BaseSticker baseSticker;
        float x;
        Intrinsics.checkNotNullParameter(detector, "detector");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[GestureDispatcher:onMove] target: ");
        sb.append(this.f);
        sb.append(", canMove: ");
        sb.append(LIZIZ());
        sb.append(", deltaX: ");
        sb.append(detector.LJIIJ.x);
        sb.append(", deltaY: ");
        sb.append(detector.LJIIJ.y);
        C737430SpW.LIZ(StringBuilderCache.release(sb));
        boolean z = false;
        if (!LIZIZ() || (baseSticker = this.f) == null) {
            return false;
        }
        MotionEvent motionEvent = detector.LIZJ;
        float y = -1.0f;
        if (motionEvent == null) {
            x = -1.0f;
        } else {
            x = motionEvent.getX();
        }
        float fLIZJ = C734770SlE.LIZJ(x, this.c);
        MotionEvent motionEvent2 = detector.LIZJ;
        if (motionEvent2 != null) {
            y = motionEvent2.getY();
        }
        float fLJFF = C734770SlE.LJFF(y, this.c);
        if (this.h) {
            Iterator it = ((ArrayList) this.e).iterator();
            while (it.hasNext()) {
                InterfaceC734820SlJ interfaceC734820SlJ = (InterfaceC734820SlJ) it.next();
                PointF pointF = detector.LJIIJ;
                if (interfaceC734820SlJ.LIZJ(baseSticker, pointF.x, pointF.y, fLIZJ, fLJFF)) {
                    z = true;
                }
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[GestureDispatcher:onMove] target: ");
            sb2.append(this.f);
            sb2.append(", intercept: ");
            sb2.append(z);
            C737430SpW.LIZ(StringBuilderCache.release(sb2));
            if (z) {
                return true;
            }
        }
        this.k = true;
        PointF pointF2 = detector.LJIIJ;
        return baseSticker.LJLLI(pointF2.x, pointF2.y);
    }

    @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
    public final boolean onRotationBegin(C1FYP detector) {
        float fLJFF;
        Intrinsics.checkNotNullParameter(detector, "detector");
        boolean zLJJLIL = false;
        if (!this.g) {
            return false;
        }
        float fLIZJ = C734770SlE.LIZJ(detector.LJIILJJIL, this.c);
        if (((Boolean) FixRecordStickerRotation.LIZ.getValue()).booleanValue()) {
            fLJFF = LIZ(detector.LJIILL);
        } else {
            fLJFF = C734770SlE.LJFF(detector.LJIILL, this.c);
        }
        BaseSticker baseSticker = this.f;
        if (baseSticker != null) {
            zLJJLIL = baseSticker.LJJLIL(fLIZJ, fLJFF);
        }
        if (zLJJLIL) {
            this.n = true;
            BaseSticker baseSticker2 = this.f;
            if (baseSticker2 != null) {
                LIZJ(baseSticker2, new ALambdaS901S0100000_17(baseSticker2, 955));
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[GestureDispatcher:onRotationBegin:checkTouchTarget] raw: ");
            sb.append(detector.LJIILJJIL);
            sb.append(", ");
            sb.append(detector.LJIILL);
            sb.append(", real: ");
            sb.append(fLIZJ);
            sb.append(", ");
            sb.append(fLJFF);
            sb.append(", isInRotate: ");
            sb.append(this.n);
            sb.append(", target: ");
            sb.append(this.f);
            C737430SpW.LIZ(StringBuilderCache.release(sb));
            return true;
        }
        BaseSticker baseStickerLIZLLL = LIZLLL(fLIZJ, fLJFF);
        if (baseStickerLIZLLL != null) {
            baseStickerLIZLLL.LJLL(fLIZJ, fLJFF);
            LJI(baseStickerLIZLLL, fLIZJ, fLJFF);
            this.n = true;
            LIZJ(baseStickerLIZLLL, new ALambdaS901S0100000_17(baseStickerLIZLLL, 956));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[GestureDispatcher:onRotationBegin] raw: ");
            sb2.append(detector.LJIILJJIL);
            sb2.append(", ");
            sb2.append(detector.LJIILL);
            sb2.append(", real: ");
            sb2.append(fLIZJ);
            sb2.append(", ");
            sb2.append(fLJFF);
            sb2.append(", isInRotate: ");
            sb2.append(this.n);
            sb2.append(", target: ");
            sb2.append(baseStickerLIZLLL);
            C737430SpW.LIZ(StringBuilderCache.release(sb2));
            return true;
        }
        return this instanceof C731880SgZ;
    }

    @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
    public boolean onScale(ScaleGestureDetector scaleFactor) {
        BaseSticker baseSticker;
        Intrinsics.checkNotNullParameter(scaleFactor, "scaleFactor");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[GestureDispatcher:onScale] target: ");
        sb.append(this.f);
        sb.append(", isInScale: ");
        sb.append(this.f14091m);
        sb.append(", deltaScale: ");
        sb.append(scaleFactor.getScaleFactor());
        C737430SpW.LIZ(StringBuilderCache.release(sb));
        if (!this.f14091m || (baseSticker = this.f) == null) {
            return false;
        }
        if (this.h) {
            Iterator it = ((ArrayList) this.e).iterator();
            while (it.hasNext()) {
                InterfaceC734820SlJ interfaceC734820SlJ = (InterfaceC734820SlJ) it.next();
                scaleFactor.getScaleFactor();
                interfaceC734820SlJ.LJIIZILJ(baseSticker);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[GestureDispatcher:onScale]  target: ");
            sb2.append(this.f);
            sb2.append(", intercept: ");
            sb2.append(false);
            C737430SpW.LIZ(StringBuilderCache.release(sb2));
        }
        this.k = true;
        baseSticker.LJLLL(scaleFactor.getScaleFactor());
        return true;
    }

    @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
    public boolean onUp(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!this.g) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[GestureDispatcher:onUp] helpBoxResult: ");
        sb.append(this.p);
        sb.append(", target: ");
        sb.append(this.f);
        C737430SpW.LIZ(StringBuilderCache.release(sb));
        BaseSticker baseSticker = this.f;
        if (baseSticker == null) {
            return this.p;
        }
        if (this.l) {
            this.o = System.currentTimeMillis();
        }
        float fLIZJ = C734770SlE.LIZJ(event.getRawX(), this.c);
        float fLJFF = C734770SlE.LJFF(event.getRawY(), this.c);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[GestureDispatcher:onUp] target: ");
        sb2.append(this.f);
        sb2.append(", raw: ");
        sb2.append(event.getX());
        sb2.append(", ");
        sb2.append(event.getY());
        sb2.append(", real: ");
        sb2.append(fLIZJ);
        sb2.append(", ");
        sb2.append(fLJFF);
        C737430SpW.LIZ(StringBuilderCache.release(sb2));
        if (this.h) {
            Iterator it = ((ArrayList) this.e).iterator();
            while (it.hasNext()) {
                ((InterfaceC734820SlJ) it.next()).LJFF(baseSticker, fLIZJ, fLJFF);
            }
        }
        baseSticker.LJZI(fLIZJ, fLJFF);
        this.l = false;
        this.f14091m = false;
        this.n = false;
        return true;
    }

    @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
    public final boolean onScaleBegin(ScaleGestureDetector scaleFactor) {
        float fLJFF;
        Intrinsics.checkNotNullParameter(scaleFactor, "scaleFactor");
        boolean zLJJLIL = false;
        if (!this.g) {
            return false;
        }
        if (System.currentTimeMillis() - this.o < 300) {
            this.o = System.currentTimeMillis();
            return false;
        }
        float fLIZJ = C734770SlE.LIZJ(scaleFactor.getFocusX(), this.c);
        if (((Boolean) FixRecordStickerRotation.LIZ.getValue()).booleanValue()) {
            fLJFF = LIZ(scaleFactor.getFocusY());
        } else {
            fLJFF = C734770SlE.LJFF(scaleFactor.getFocusY(), this.c);
        }
        BaseSticker baseSticker = this.f;
        if (baseSticker != null) {
            zLJJLIL = baseSticker.LJJLIL(fLIZJ, fLJFF);
        }
        if (zLJJLIL) {
            this.f14091m = true;
            BaseSticker baseSticker2 = this.f;
            if (baseSticker2 != null) {
                LIZJ(baseSticker2, new ALambdaS901S0100000_17(baseSticker2, 957));
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[GestureDispatcher:onScaleBegin:checkTouchTarget] raw: ");
            sb.append(scaleFactor.getFocusX());
            sb.append(", ");
            sb.append(scaleFactor.getFocusY());
            sb.append(", real: ");
            sb.append(fLIZJ);
            sb.append(", ");
            sb.append(fLJFF);
            sb.append(", isInScale: ");
            sb.append(this.f14091m);
            sb.append(", target: ");
            sb.append(this.f);
            C737430SpW.LIZ(StringBuilderCache.release(sb));
            return true;
        }
        BaseSticker baseStickerLIZLLL = LIZLLL(fLIZJ, fLJFF);
        if (baseStickerLIZLLL != null) {
            baseStickerLIZLLL.LJLL(fLIZJ, fLJFF);
            LJI(baseStickerLIZLLL, fLIZJ, fLJFF);
            this.f14091m = true;
            LIZJ(baseStickerLIZLLL, new ALambdaS901S0100000_17(baseStickerLIZLLL, 958));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[GestureDispatcher:onScaleBegin] raw: ");
            sb2.append(scaleFactor.getFocusX());
            sb2.append(", ");
            sb2.append(scaleFactor.getFocusY());
            sb2.append(", real: ");
            sb2.append(fLIZJ);
            sb2.append(", ");
            sb2.append(fLJFF);
            sb2.append(", isInScale: ");
            sb2.append(this.f14091m);
            sb2.append(", target: ");
            sb2.append(baseStickerLIZLLL);
            C737430SpW.LIZ(StringBuilderCache.release(sb2));
            return true;
        }
        return this instanceof C1IGN;
    }

    public final void LIZJ(BaseSticker sticker, Function1<? super InterfaceC734820SlJ, Unit> block) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        Intrinsics.checkNotNullParameter(block, "block");
        if (!this.h) {
            return;
        }
        Iterator it = ((ArrayList) this.e).iterator();
        while (it.hasNext()) {
            InterfaceC734820SlJ interfaceC734820SlJ = (InterfaceC734820SlJ) it.next();
            if (interfaceC734820SlJ != null && !interfaceC734820SlJ.LJIIJJI(sticker)) {
                block.invoke(interfaceC734820SlJ);
            }
        }
    }

    public final BaseSticker LIZLLL(float f, float f2) {
        int iIntValue;
        boolean z;
        Function0<Integer> function0 = this.b.LJI;
        if (function0 != null) {
            iIntValue = function0.invoke().intValue();
        } else {
            iIntValue = -1;
        }
        Iterator<T> it = this.a.LJLLI().iterator();
        while (true) {
            RectF rectFInvoke = null;
            if (!it.hasNext()) {
                return null;
            }
            BaseSticker baseSticker = (BaseSticker) it.next();
            if (baseSticker.LJLI() && baseSticker.LJLJJI(iIntValue)) {
                z = true;
            } else {
                z = false;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[GestureDispatcher:findTarget] sticker: ");
            sb.append(baseSticker);
            sb.append(", isStickerTimeInvalid: ");
            sb.append(z);
            sb.append(", curTime: ");
            sb.append(iIntValue);
            sb.append(", startTime: ");
            sb.append(baseSticker.LJJJLZIJ());
            sb.append(", endTime: ");
            sb.append(baseSticker.LJJIIZI());
            sb.append(", uiStartTime: ");
            sb.append(baseSticker.LJJLIIIJ());
            sb.append(", uiEndTime: ");
            sb.append(baseSticker.LJJLIIIIJ());
            C737430SpW.LIZ(StringBuilderCache.release(sb));
            if (iIntValue < 0 || !z) {
                Function2<BaseSticker, Integer, RectF> function2 = this.b.LJIIIIZZ;
                if (function2 != null) {
                    rectFInvoke = function2.invoke(baseSticker, Integer.valueOf(iIntValue));
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[GestureDispatcher:findTarget] sticker: ");
                sb2.append(baseSticker);
                sb2.append(", realX: ");
                sb2.append(f);
                sb2.append(", realY: ");
                sb2.append(f2);
                sb2.append(", rect: ");
                sb2.append(rectFInvoke);
                C737430SpW.LIZ(StringBuilderCache.release(sb2));
                if (rectFInvoke != null) {
                    if (baseSticker.LJJLJLI(f, f2, rectFInvoke)) {
                        return baseSticker;
                    }
                } else if (baseSticker.LJJLIL(f, f2)) {
                    return baseSticker;
                }
            }
        }
    }

    public GestureDispatcher(InterfaceC734430Skg stickerManager, C736370Sno config, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(stickerManager, "stickerManager");
        Intrinsics.checkNotNullParameter(config, "config");
        this.a = stickerManager;
        this.b = config;
        this.c = viewGroup;
        this.d = -1;
        ArrayList arrayList = new ArrayList();
        this.e = arrayList;
        this.g = true;
        this.h = true;
        this.i = config.LIZJ;
        this.q = new ArrayList();
        this.r = new ArrayList();
        List<InterfaceC734820SlJ> list = config.LIZ;
        if (list != null) {
            arrayList.addAll(list);
        }
    }

    public final void LJI(BaseSticker baseSticker, float f, float f2) {
        this.a.LJIILIIL(baseSticker);
        Function1<? super BaseSticker, Unit> function1 = this.i;
        if (function1 != null) {
            function1.invoke(baseSticker);
        }
        this.f = baseSticker;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[GestureDispatcher:onStickerStart] touchTarget: ");
        sb.append(this.f);
        sb.append(", enableInterceptor: ");
        sb.append(this.h);
        sb.append(", x: ");
        sb.append(f);
        sb.append(", y: ");
        sb.append(f2);
        C737430SpW.LIZ(StringBuilderCache.release(sb));
    }

    @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
    public final boolean onMoveBegin(C1FYK detector, float f, float f2) {
        Intrinsics.checkNotNullParameter(detector, "detector");
        if (!this.g) {
            return false;
        }
        boolean zLIZIZ = LIZIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[GestureDispatcher:onMoveBegin] isInMove: ");
        sb.append(this.l);
        sb.append(", canMove: ");
        sb.append(zLIZIZ);
        sb.append(", target: ");
        sb.append(this.f);
        C737430SpW.LIZ(StringBuilderCache.release(sb));
        BaseSticker baseSticker = this.f;
        if (baseSticker != null && zLIZIZ) {
            LIZJ(baseSticker, new ALambdaS901S0100000_17(baseSticker, 954));
        }
        return zLIZIZ;
    }
}
