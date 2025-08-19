package com.ss.android.ugc.aweme.search.voice.panel;

import X.AbstractViewOnTouchListenerC1173270gWo;
import android.view.MotionEvent;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;

/* loaded from: classes20.dex */
public final class FullPanel$interactionTouchListener$1 extends AbstractViewOnTouchListenerC1173270gWo {
    public final Lazy i;
    public final /* synthetic */ FullPanel j;

    public FullPanel$interactionTouchListener$1(FullPanel fullPanel) {
        this.j = fullPanel;
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(fullPanel, 1099));
    }

    public final boolean LIZIZ(MotionEvent motionEvent) {
        if (this.j.LJIIJ.getVisibility() == 0 && motionEvent.getX() >= this.j.LJIIJ.getLeft() && motionEvent.getX() <= this.j.LJIIJ.getRight() && motionEvent.getY() >= this.j.LJIIJ.getTop() && motionEvent.getY() <= this.j.LJIIJ.getBottom()) {
            return true;
        }
        return false;
    }

    public final boolean LIZJ(MotionEvent motionEvent) {
        int bottom = (this.j.LJIIJ.getBottom() + this.j.LJIIJ.getTop()) / 2;
        if (motionEvent.getY() >= bottom - (((Number) this.i.getValue()).intValue() / 2) && motionEvent.getY() <= bottom + (((Number) this.i.getValue()).intValue() / 2)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
    
        if (r2 != 6) goto L9;
     */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouch(android.view.View r8, android.view.MotionEvent r9) {
        /*
            Method dump skipped, instructions count: 477
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.voice.panel.FullPanel$interactionTouchListener$1.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }
}
