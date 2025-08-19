package com.ss.android.ugc.aweme.im.share.sharelist.viewholder.incentive;

import android.animation.AnimatorSet;
import android.view.View;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class IncentiveIconAnimation {
    public static final List<IncentiveIconAnimation> LIZLLL = new ArrayList();
    public final View LIZ;
    public AnimatorSet LIZIZ;
    public Function0<Unit> LIZJ;

    public final void LIZ() {
        this.LIZJ.invoke();
        this.LIZJ = AFLambdaS322S0000000_24.get$arr$(532);
        this.LIZ.setScaleX(1.0f);
        this.LIZ.setScaleY(1.0f);
        this.LIZ.setRotation(0.0f);
        this.LIZIZ = null;
    }

    public IncentiveIconAnimation(View targetView) {
        Intrinsics.checkNotNullParameter(targetView, "targetView");
        this.LIZ = targetView;
        this.LIZJ = AFLambdaS322S0000000_24.get$arr$(533);
    }
}
