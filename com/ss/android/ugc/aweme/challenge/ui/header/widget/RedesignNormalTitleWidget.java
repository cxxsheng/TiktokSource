package com.ss.android.ugc.aweme.challenge.ui.header.widget;

import Y.AObjectS66S0200000_4;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Transformations;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.AFLambdaS386S0000000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class RedesignNormalTitleWidget extends NormalTitleWidget {
    @Override // com.ss.android.ugc.aweme.challenge.ui.header.widget.NormalTitleWidget, com.ss.android.ugc.aweme.challenge.ui.header.widget.CommonWidget, X.AbstractC1330370kcC, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.header.widget.NormalTitleWidget, com.ss.android.ugc.aweme.challenge.ui.header.widget.CommonWidget
    public final void LJIJJ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        DmtTextView dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.title);
        if (dmtTextView != null) {
            Transformations.map(LJIJI().j, AFLambdaS386S0000000_28.get$arr$(19)).observe(getLifecycleOwner(), new AObjectS66S0200000_4(dmtTextView, this, 4));
        }
    }
}
