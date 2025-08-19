package com.ss.android.ugc.aweme.challenge.ui.header.widget;

import X.C282360AvH;
import Y.AObjectS66S0200000_4;
import android.os.SystemClock;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Transformations;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.AFLambdaS386S0000000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class SimilarChallengeExposedWidget extends CommonWidget {
    @Override // X.AbstractC1330370kcC
    public final int LJIILLIIL() {
        return R.layout.__res_0x7f0d0644;
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.header.widget.CommonWidget, X.AbstractC1330370kcC, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public SimilarChallengeExposedWidget() {
        super(String.valueOf(SystemClock.elapsedRealtime()));
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.header.widget.CommonWidget
    public final void LJIJJ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        C282360AvH.LIZJ(Transformations.map(LJIJI().j, AFLambdaS386S0000000_28.get$arr$(20))).observe(getLifecycleOwner(), new AObjectS66S0200000_4(this, view, 5));
    }
}
