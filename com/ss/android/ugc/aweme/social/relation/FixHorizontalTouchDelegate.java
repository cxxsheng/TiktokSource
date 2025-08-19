package com.ss.android.ugc.aweme.social.relation;

import android.graphics.PointF;
import android.view.View;
import android.view.ViewConfiguration;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS417S0000000_4;

/* loaded from: classes52.dex */
public final class FixHorizontalTouchDelegate {
    public final View LIZ;
    public final int LIZIZ;
    public final float LIZJ;
    public int LIZLLL;
    public final PointF LJ;
    public Function2<? super View, ? super Boolean, Unit> LJFF;

    public FixHorizontalTouchDelegate(View view) {
        int scaledTouchSlop;
        this.LIZ = view;
        if (view != null) {
            scaledTouchSlop = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        } else {
            scaledTouchSlop = 1;
        }
        this.LIZIZ = scaledTouchSlop;
        this.LIZJ = 1.2f;
        this.LJ = new PointF();
        this.LJFF = AFLambdaS417S0000000_4.get$arr$(111);
    }
}
