package com.ss.ugc.live.barrage.controller;

import X.C07T6;
import X.C1607220roj;
import X.C1609620rsb;
import X.C1609660rsf;
import X.C1609670rsg;
import X.C1609730rsm;
import X.C1907407Sj;
import X.C837680Wmp;
import X.InterfaceC1609690rsi;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.ugc.live.barrage.barrage.AbsBarrage;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.Random;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.TypeCastException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import t.TimonTransmit;

/* loaded from: classes27.dex */
public final class ScrollBarrageController extends AbsBarrageController {
    public static final /* synthetic */ KProperty[] LJJIJIIJIL;
    public boolean LJIILIIL;
    public final Lazy LJIILJJIL;
    public C1609660rsf LJIILL;
    public final Deque<AbsBarrage> LJIILLIIL;
    public final Deque<C1609670rsg> LJIIZILJ;
    public final C837680Wmp LJIJ;
    public final C1609730rsm LJIJI;
    public final Random LJIJJ;
    public final HashMap<Integer, AbsBarrage> LJIJJLI;
    public final ArrayList<Integer> LJIL;
    public final HashMap<AbsBarrage, C1609660rsf> LJJ;
    public final C1609620rsb LJJI;
    public final RectF LJJIFFI;
    public AbsBarrage LJJII;
    public final HashMap<AbsBarrage, RectF> LJJIII;
    public final HashSet<Animator> LJJIIJ;
    public final RectF LJJIIJZLJL;
    public boolean LJJIIZ;
    public final RectF LJJIIZI;
    public final View LJJIJ;
    public final C07T6 LJJIJIIJI;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(ScrollBarrageController.class), "danmakuLinePaint", "getDanmakuLinePaint()Landroid/graphics/Paint;");
        Reflection.property1(propertyReference1Impl);
        LJJIJIIJIL = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.ss.ugc.live.barrage.controller.AbsBarrageController
    public final void LIZIZ() {
        try {
            Iterator<Animator> it = this.LJJIIJ.iterator();
            while (it.hasNext()) {
                it.next().cancel();
            }
            this.LJJIIJ.clear();
            super.LIZIZ();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.u.l.bar.con2.ScrollBarrageController", "clearLists", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.ugc.live.barrage.controller.AbsBarrageController
    public final void LJIIL() {
        try {
            LJIILL();
            Iterator<Animator> it = this.LJJIIJ.iterator();
            while (it.hasNext()) {
                it.next().cancel();
            }
            this.LJJIIJ.clear();
            super.LJIIL();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.u.l.bar.con2.ScrollBarrageController", "rel", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final int LJIJI() {
        Context context = this.LJJIJ.getContext();
        Intrinsics.checkExpressionValueIsNotNull(context, "barrageLayout.context");
        Resources resources = context.getResources();
        Intrinsics.checkExpressionValueIsNotNull(resources, "context.resources");
        return (int) ((6.0f * resources.getDisplayMetrics().density) + 0.5f);
    }

    public final void LJIIZILJ() {
        float fLIZ;
        final AbsBarrage absBarrage = this.LJJII;
        if (absBarrage != null) {
            absBarrage.LJIIIIZZ().setAlpha(absBarrage.LJIIL.LIZ);
            if (!this.LJJIIZ) {
                final RectF rectF = new RectF(this.LJJIFFI);
                this.LJJIII.put(absBarrage, rectF);
                float f = rectF.left;
                final float f2 = rectF.top;
                C1609660rsf c1609660rsf = this.LJJ.get(absBarrage);
                if (c1609660rsf == null) {
                    c1609660rsf = this.LJIILL;
                }
                Intrinsics.checkExpressionValueIsNotNull(c1609660rsf, "barrageWithConfigs[barra… ?: internalDanmakuConfig");
                if (absBarrage instanceof InterfaceC1609690rsi) {
                    fLIZ = 0.0f;
                } else {
                    fLIZ = ((C1907407Sj) this.LJJIJIIJI).LIZ(absBarrage) * 300 * (this.LJJIJ.getWidth() / c1609660rsf.LJ);
                }
                ValueAnimator duration = ValueAnimator.ofFloat(f, absBarrage.LJFF.left - fLIZ).setDuration(300L);
                TimonTransmit.android_animation_Animator_addListener(duration, new AnimatorListenerAdapter() { // from class: X.0rsc
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        if (animator != null) {
                            this.LJJIIJ.remove(animator);
                        }
                        this.LJJIII.remove(absBarrage);
                        rectF.setEmpty();
                        this.LJJIJ.invalidate();
                    }
                });
                duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0rsd
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator animator) {
                        Intrinsics.checkExpressionValueIsNotNull(animator, "animator");
                        Object animatedValue = animator.getAnimatedValue();
                        if (animatedValue != null) {
                            rectF.offsetTo(((Float) animatedValue).floatValue(), f2);
                            this.LJJIJ.invalidate();
                            return;
                        }
                        throw new TypeCastException("null cannot be cast to non-null type kotlin.Float");
                    }
                });
                duration.start();
                this.LJJIIJ.add(duration);
            }
        }
        this.LJJII = null;
        this.LJJIFFI.setEmpty();
        this.LJJIJ.invalidate();
    }

    public final float LJIJ(int i) {
        RectF rectF;
        AbsBarrage absBarrage = this.LJIJJLI.get(Integer.valueOf(i));
        if (absBarrage != null && (rectF = absBarrage.LJFF) != null) {
            return rectF.right;
        }
        return 0.0f;
    }

    @Override // com.ss.ugc.live.barrage.controller.AbsBarrageController
    public final void LIZLLL(Canvas canvas) {
        if (this.LJIILIIL) {
            float width = this.LJJIJ.getWidth();
            C1609660rsf c1609660rsf = this.LJIILL;
            float f = c1609660rsf.LIZIZ;
            float f2 = c1609660rsf.LIZJ;
            int i = c1609660rsf.LIZ;
            float f3 = f2;
            for (int i2 = 0; i2 < i; i2++) {
                Lazy lazy = this.LJIILJJIL;
                KProperty[] kPropertyArr = LJJIJIIJIL;
                canvas.drawLine(0.0f, f3, width, f3, (Paint) lazy.getValue());
                float f4 = f3 + f;
                canvas.drawLine(0.0f, f4, width, f4, (Paint) this.LJIILJJIL.getValue());
                f3 = f4 + f2;
            }
        }
    }

    @Override // com.ss.ugc.live.barrage.controller.AbsBarrageController
    public final void LIZJ(Canvas canvas) {
        int size = this.LIZ.size();
        for (int i = 0; i < size; i++) {
            AbsBarrage absBarrage = (AbsBarrage) this.LIZ.get(i);
            if ((!Intrinsics.areEqual(absBarrage, this.LJJII)) && !this.LJJIII.containsKey(absBarrage)) {
                absBarrage.LJI(canvas);
            }
        }
        for (Map.Entry<AbsBarrage, RectF> entry : this.LJJIII.entrySet()) {
            AbsBarrage key = entry.getKey();
            key.LJFF.set(entry.getValue());
            key.LJI(canvas);
        }
        AbsBarrage absBarrage2 = this.LJJII;
        if (absBarrage2 != null) {
            this.LJJIIJZLJL.set(absBarrage2.LJFF);
            absBarrage2.LJFF.set(this.LJJIFFI);
            absBarrage2.LJI(canvas);
            absBarrage2.LJFF.set(this.LJJIIJZLJL);
        }
    }

    public final void LJIJJ(C1609660rsf c1609660rsf) {
        int[] iArr;
        if (c1609660rsf.LIZ != this.LJIILL.LIZ) {
            if (this.LJJIJ.getHeight() == c1609660rsf.LIZLLL) {
                iArr = new int[]{Math.max((c1609660rsf.LIZ / 2) - 1, 0), c1609660rsf.LIZ / 2};
            } else {
                iArr = new int[]{Math.max(c1609660rsf.LIZ - 2, 0), Math.max(c1609660rsf.LIZ - 1, 0)};
            }
            Iterator<C1609670rsg> it = this.LJIIZILJ.iterator();
            while (it.hasNext()) {
                it.next().LJIJJLI = iArr;
            }
        }
        this.LJIILL = c1609660rsf;
        this.LJJIJ.invalidate();
    }

    @Override // com.ss.ugc.live.barrage.controller.AbsBarrageController
    public final boolean LJIIJ(MotionEvent motionEvent) {
        AbsBarrage absBarrage;
        ALambdaS916S0100000_32 aLambdaS916S0100000_32 = new ALambdaS916S0100000_32(this, 999);
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if ((action != 2 && action != 3) || (absBarrage = this.LIZLLL) == null) {
                    return false;
                }
                aLambdaS916S0100000_32.invoke$0(absBarrage);
                if (!this.LJJIIZI.contains(motionEvent.getX(), motionEvent.getY())) {
                    return false;
                }
                return absBarrage.LJIIJJI(motionEvent, this.LJIIJ);
            }
            AbsBarrage absBarrage2 = this.LIZLLL;
            if (absBarrage2 == null) {
                return false;
            }
            aLambdaS916S0100000_32.invoke$0(absBarrage2);
            if (!this.LJJIIZI.contains(motionEvent.getX(), motionEvent.getY())) {
                return false;
            }
            return absBarrage2.LJIIJJI(motionEvent, this.LJIIJ);
        }
        ((ArrayList) this.LJIJ.LIZ).isEmpty();
        Iterator<AbsBarrage> it = this.LIZ.iterator();
        while (true) {
            C1607220roj c1607220roj = (C1607220roj) it;
            if (!c1607220roj.hasNext()) {
                return false;
            }
            AbsBarrage absBarrage3 = (AbsBarrage) c1607220roj.next();
            aLambdaS916S0100000_32.invoke$0(absBarrage3);
            if (this.LJJIIZI.contains(motionEvent.getX(), motionEvent.getY()) && absBarrage3.LJIIJJI(motionEvent, this.LJIIJ)) {
                this.LIZLLL = absBarrage3;
                return true;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0352  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x03e4  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0258 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v168, types: [X.07Sj] */
    /* JADX WARN: Type inference failed for: r0v180, types: [X.07Sj] */
    /* JADX WARN: Type inference failed for: r0v77, types: [X.07Sj] */
    /* JADX WARN: Type inference failed for: r13v23, types: [com.ss.ugc.live.barrage.barrage.AbsBarrage, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r21v0, types: [X.0roi] */
    /* JADX WARN: Type inference failed for: r4v2, types: [com.ss.ugc.live.barrage.barrage.AbsBarrage, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v14, types: [com.ss.ugc.live.barrage.barrage.AbsBarrage] */
    /* JADX WARN: Type inference failed for: r9v16, types: [com.ss.ugc.live.barrage.barrage.AbsBarrage] */
    /* JADX WARN: Type inference failed for: r9v19, types: [X.0rsg, com.ss.ugc.live.barrage.barrage.AbsBarrage] */
    /* JADX WARN: Type inference failed for: r9v20, types: [com.ss.ugc.live.barrage.barrage.AbsBarrage, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v22, types: [com.ss.ugc.live.barrage.barrage.AbsBarrage] */
    /* JADX WARN: Type inference failed for: r9v27 */
    /* JADX WARN: Type inference failed for: r9v28 */
    /* JADX WARN: Type inference failed for: r9v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v8 */
    @Override // com.ss.ugc.live.barrage.controller.AbsBarrageController
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIZ(float r20, X.C1607210roi r21) {
        /*
            Method dump skipped, instructions count: 1005
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ugc.live.barrage.controller.ScrollBarrageController.LJIIIZ(float, X.0roi):void");
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.0rsm] */
    public ScrollBarrageController(View view, C1609660rsf c1609660rsf, C1907407Sj c1907407Sj) {
        super(view);
        this.LJJIJ = view;
        this.LJJIJIIJI = c1907407Sj;
        this.LJIILJJIL = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS299S0000000_3.get$arr$(452));
        this.LJIILL = c1609660rsf;
        this.LJIILLIIL = new LinkedList();
        this.LJIIZILJ = new LinkedList();
        this.LJIJ = new C837680Wmp();
        this.LJIJI = new Object() { // from class: X.0rsm
        };
        this.LJIJJ = new Random();
        this.LJIJJLI = new HashMap<>();
        this.LJIL = new ArrayList<>();
        this.LJJ = new HashMap<>();
        this.LJJI = new C1609620rsb(this);
        this.LJJIFFI = new RectF();
        this.LJJIII = new HashMap<>();
        this.LJJIIJ = new HashSet<>();
        this.LJJIIJZLJL = new RectF();
        this.LJJIIZI = new RectF();
    }
}
