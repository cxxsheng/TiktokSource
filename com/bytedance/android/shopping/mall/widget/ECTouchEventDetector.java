package com.bytedance.android.shopping.mall.widget;

import X.C0N9L;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.bytedance.qmi.handler.base.QmiHandler;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public abstract class ECTouchEventDetector {
    public final int LIZ = ViewConfiguration.getTapTimeout();
    public final int LIZIZ = ViewConfiguration.getLongPressTimeout();
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 346));
    public long LIZLLL = Long.MAX_VALUE;
    public int LJ = -1;
    public int LJFF = -1;
    public final C0N9L LJI = new C0N9L(this);

    public abstract void LIZ();

    public abstract void LIZIZ();

    public abstract void LIZJ(int i, int i2, int i3, int i4);

    public final void onReceiveTouchEvent(View view, MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(motionEvent, "motionEvent");
        int left = view.getLeft();
        int right = view.getRight();
        int rawX = (int) motionEvent.getRawX();
        if (left <= rawX && rawX <= right) {
            int top = view.getTop();
            int bottom = view.getBottom();
            int rawY = (int) motionEvent.getRawY();
            if (top <= rawY && rawY <= bottom) {
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked != 0) {
                    if (actionMasked != 1) {
                        if (actionMasked != 2 && actionMasked != 3) {
                            return;
                        }
                        int rawX2 = (int) motionEvent.getRawX();
                        int rawY2 = (int) motionEvent.getRawY();
                        if (Math.abs(rawX2 - this.LJ) > ((Number) this.LIZJ.getValue()).intValue() || Math.abs(rawY2 - this.LJFF) > ((Number) this.LIZJ.getValue()).intValue()) {
                            C0N9L c0n9l = this.LJI;
                            QmiHandler.removeCallbacks2(c0n9l.a, c0n9l);
                        }
                        if (System.currentTimeMillis() - this.LIZLLL > this.LIZ) {
                            return;
                        }
                        this.LIZLLL = Long.MAX_VALUE;
                        return;
                    }
                    long jCurrentTimeMillis = System.currentTimeMillis() - this.LIZLLL;
                    if (0 <= jCurrentTimeMillis && jCurrentTimeMillis < this.LIZIZ) {
                        LIZ();
                    } else {
                        int rawX3 = (int) motionEvent.getRawX();
                        int rawY3 = (int) motionEvent.getRawY();
                        int iAbs = Math.abs(rawX3 - this.LJ);
                        int iAbs2 = Math.abs(rawY3 - this.LJFF);
                        if (iAbs > ((Number) this.LIZJ.getValue()).intValue() * 7 && iAbs2 < iAbs / 2) {
                            LIZJ(this.LJ, this.LJFF, rawX3, rawY3);
                        }
                    }
                    C0N9L c0n9l2 = this.LJI;
                    QmiHandler.removeCallbacks2(c0n9l2.a, c0n9l2);
                    this.LIZLLL = Long.MAX_VALUE;
                    return;
                }
                this.LIZLLL = System.currentTimeMillis();
                this.LJ = (int) motionEvent.getRawX();
                this.LJFF = (int) motionEvent.getRawY();
                C0N9L c0n9l3 = this.LJI;
                c0n9l3.a.postDelayed(c0n9l3, c0n9l3.b.LIZIZ);
            }
        }
    }
}
