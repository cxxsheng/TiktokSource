package com.ss.android.ugc.aweme.discover.commodity.kiwifruit;

import X.AbstractGestureDetectorOnGestureListenerC1217000hfL;
import X.C1216980hfJ;
import android.view.MotionEvent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class BasicFruitHandler$gestureListener$1 extends AbstractGestureDetectorOnGestureListenerC1217000hfL {
    public boolean isHitLynxView;
    public boolean oldDraggable;
    public final /* synthetic */ BasicFruitHandler this$0;

    public final void reset() {
        this.isHitLynxView = false;
        this.oldDraggable = false;
    }

    public BasicFruitHandler$gestureListener$1(BasicFruitHandler basicFruitHandler) {
        this.this$0 = basicFruitHandler;
    }

    @Override // X.AbstractGestureDetectorOnGestureListenerC1217000hfL
    public void onUpOrCancel(MotionEvent motionEvent) {
        if (this.isHitLynxView) {
            C1216980hfJ.LIZ(this.this$0.getBottomSheet()).g = this.oldDraggable;
        }
    }

    @Override // X.AbstractGestureDetectorOnGestureListenerC1217000hfL, android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        boolean zIsHitLynxView = this.this$0.isHitLynxView(e);
        this.isHitLynxView = zIsHitLynxView;
        if (zIsHitLynxView) {
            this.oldDraggable = C1216980hfJ.LIZ(this.this$0.getBottomSheet()).g;
            C1216980hfJ.LIZ(this.this$0.getBottomSheet()).g = false;
        }
        return false;
    }

    @Override // X.AbstractGestureDetectorOnGestureListenerC1217000hfL, android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
        Intrinsics.checkNotNullParameter(e2, "e2");
        if (Math.abs(f2) > Math.abs(f)) {
            this.this$0.getViewModel().closeTipTask();
            if (this.isHitLynxView && Math.abs(f2) > 10.0f) {
                this.this$0.getMBottomStateHandler().LJII(4, true);
                return false;
            }
            return false;
        }
        return false;
    }
}
