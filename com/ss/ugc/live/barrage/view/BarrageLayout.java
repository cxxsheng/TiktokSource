package com.ss.ugc.live.barrage.view;

import X.InterfaceC1908507Su;
import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import com.ss.ugc.live.barrage.controller.AbsBarrageController;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes14.dex */
public final class BarrageLayout extends View implements InterfaceC1908507Su {
    public final ArrayList<AbsBarrageController> a;
    public AbsBarrageController b;
    public boolean c;

    public BarrageLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4);
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Iterator<AbsBarrageController> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().LJIIL();
        }
    }

    @Override // X.InterfaceC1908507Su
    public void setEnableTouch(boolean z) {
        this.c = z;
    }

    @Override // X.InterfaceC1908507Su
    public final void LIZ(AbsBarrageController absBarrageController) {
        if (absBarrageController != null) {
            this.a.remove(absBarrageController);
        }
    }

    @Override // X.InterfaceC1908507Su
    public final void LIZIZ(AbsBarrageController absBarrageController) {
        int size = this.a.size();
        if (absBarrageController != null) {
            this.a.add(size, absBarrageController);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int size = this.a.size();
        for (int i = 0; i < size; i++) {
            AbsBarrageController absBarrageController = this.a.get(i);
            absBarrageController.LIZLLL(canvas);
            absBarrageController.LIZJ(canvas);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0013  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            boolean r0 = r6.c
            if (r0 == 0) goto L52
            int r1 = r7.getAction()
            r3 = 1
            if (r1 == 0) goto L37
            if (r1 == r3) goto L2b
            r0 = 2
            if (r1 == r0) goto L22
            r0 = 3
            if (r1 == r0) goto L22
        L13:
            boolean r3 = super.onTouchEvent(r7)
        L17:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r3)
            if (r0 == 0) goto L76
            boolean r5 = r0.booleanValue()
            goto L57
        L22:
            com.ss.ugc.live.barrage.controller.AbsBarrageController r0 = r6.b
            if (r0 == 0) goto L13
            boolean r3 = r0.LJIIJ(r7)
            goto L17
        L2b:
            com.ss.ugc.live.barrage.controller.AbsBarrageController r0 = r6.b
            if (r0 == 0) goto L13
            r1 = 0
            boolean r3 = r0.LJIIJ(r7)     // Catch: java.lang.Throwable -> L7e
            r6.b = r1
            goto L17
        L37:
            java.util.ArrayList<com.ss.ugc.live.barrage.controller.AbsBarrageController> r0 = r6.a
            java.util.Iterator r2 = r0.iterator()
        L3d:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L13
            java.lang.Object r1 = r2.next()
            com.ss.ugc.live.barrage.controller.AbsBarrageController r1 = (com.ss.ugc.live.barrage.controller.AbsBarrageController) r1
            boolean r0 = r1.LJIIJ(r7)
            if (r0 == 0) goto L3d
            r6.b = r1
            goto L17
        L52:
            boolean r3 = super.onTouchEvent(r7)
            goto L17
        L57:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L69
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L69
            if (r0 == 0) goto L75
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L69
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L69
            if (r0 == 0) goto L75
            defpackage.v2.LIZJ(r5, r7, r6)     // Catch: java.lang.Exception -> L69
            return r5
        L69:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.u.l.bar.v.BarrageLayout"
            java.lang.String r0 = "com_ss_ugc_live_barrage_view_BarrageLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L75:
            return r5
        L76:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        L7e:
            r0 = move-exception
            r6.b = r1
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ugc.live.barrage.view.BarrageLayout.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public BarrageLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, (i & 2) != 0 ? null : attributeSet, 0);
        this.a = new ArrayList<>();
        this.c = true;
    }
}
