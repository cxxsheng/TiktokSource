package com.ss.android.ugc.aweme.challenge.ui.header.widget;

import Y.AObjectS83S0200000_28;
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
public class NormalTitleWidget extends CommonWidget {
    @Override // X.AbstractC1330370kcC
    public int LJIILLIIL() {
        return R.layout.__res_0x7f0d0663;
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.header.widget.CommonWidget, X.AbstractC1330370kcC, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public NormalTitleWidget() {
        super(0);
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.header.widget.CommonWidget
    public void LJIJJ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        DmtTextView dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.title);
        if (dmtTextView != null) {
            Transformations.map(LJIJI().j, AFLambdaS386S0000000_28.get$arr$(18)).observe(getLifecycleOwner(), new AObjectS83S0200000_28(dmtTextView, this, 4));
        }
    }
}
