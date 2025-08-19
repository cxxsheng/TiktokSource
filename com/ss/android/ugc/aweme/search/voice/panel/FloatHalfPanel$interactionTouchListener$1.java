package com.ss.android.ugc.aweme.search.voice.panel;

import X.AbstractViewOnTouchListenerC1173270gWo;
import android.view.MotionEvent;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;

/* loaded from: classes20.dex */
public final class FloatHalfPanel$interactionTouchListener$1 extends AbstractViewOnTouchListenerC1173270gWo {
    public final Lazy i = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(839));
    public final /* synthetic */ FloatHalfPanel j;

    public FloatHalfPanel$interactionTouchListener$1(FloatHalfPanel floatHalfPanel) {
        this.j = floatHalfPanel;
    }

    public final boolean LIZIZ(MotionEvent motionEvent) {
        float x = motionEvent.getX() - this.j.LJ.getX();
        float y = motionEvent.getY() - this.j.LJ.getY();
        int bottom = (this.j.LJIIIIZZ.getBottom() + this.j.LJIIIIZZ.getTop()) / 2;
        if (x >= 0.0f && x <= this.j.LJ.getWidth() && y >= bottom - (((Number) this.i.getValue()).intValue() / 2) && y <= bottom + (((Number) this.i.getValue()).intValue() / 2)) {
            return true;
        }
        return false;
    }

    public final boolean LIZJ(MotionEvent motionEvent) {
        float x = motionEvent.getX() - this.j.LJ.getX();
        float y = motionEvent.getY() - this.j.LJ.getY();
        if (this.j.LJIIIIZZ.getVisibility() == 0 && x >= this.j.LJIIIIZZ.getLeft() && x <= this.j.LJIIIIZZ.getRight() && y >= this.j.LJIIIIZZ.getTop() && y <= this.j.LJIIIIZZ.getBottom()) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.voice.panel.FloatHalfPanel$interactionTouchListener$1.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }
}
