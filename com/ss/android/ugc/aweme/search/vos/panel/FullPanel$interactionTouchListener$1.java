package com.ss.android.ugc.aweme.search.vos.panel;

import X.AbstractViewOnTouchListenerC1173960gXv;
import android.view.MotionEvent;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;

/* loaded from: classes20.dex */
public final class FullPanel$interactionTouchListener$1 extends AbstractViewOnTouchListenerC1173960gXv {
    public final Lazy i = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(841));
    public final /* synthetic */ FullPanel j;

    public FullPanel$interactionTouchListener$1(FullPanel fullPanel) {
        this.j = fullPanel;
    }

    public final boolean LIZ(MotionEvent motionEvent) {
        if (this.j.LJIIJ.getVisibility() == 0 && motionEvent.getX() >= this.j.LJIIJ.getLeft() && motionEvent.getX() <= this.j.LJIIJ.getRight() && motionEvent.getY() >= this.j.LJIIJ.getTop() && motionEvent.getY() <= this.j.LJIIJ.getBottom()) {
            return true;
        }
        return false;
    }

    public final boolean LIZIZ(MotionEvent motionEvent) {
        int bottom = (this.j.LJIIJ.getBottom() + this.j.LJIIJ.getTop()) / 2;
        if (motionEvent.getY() >= bottom - (((Number) this.i.getValue()).intValue() / 2) && motionEvent.getY() <= bottom + (((Number) this.i.getValue()).intValue() / 2)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
    
        if (r1 != 6) goto L9;
     */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouch(android.view.View r9, android.view.MotionEvent r10) {
        /*
            Method dump skipped, instructions count: 495
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.vos.panel.FullPanel$interactionTouchListener$1.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }
}
