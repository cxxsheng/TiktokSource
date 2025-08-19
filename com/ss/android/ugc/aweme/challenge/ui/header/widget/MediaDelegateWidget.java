package com.ss.android.ugc.aweme.challenge.ui.header.widget;

import X.C282360AvH;
import Y.AObjectS165S0100000_28;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class MediaDelegateWidget extends CommonWidget {
    public final MutableLiveData<Unit> l;

    @Override // com.ss.android.ugc.aweme.challenge.ui.header.widget.CommonWidget
    public final void LJIJJ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.header.widget.CommonWidget, X.AbstractC1330370kcC, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public MediaDelegateWidget() {
        super(0);
        this.l = new MutableLiveData<>();
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.header.widget.CommonWidget, X.AbstractC1330370kcC
    public final void LJIJ(View view) {
        C282360AvH.LIZJ(Transformations.map(LJIJI().j, new ALambdaS912S0100000_28(this, 23))).observe(getLifecycleOwner(), new AObjectS165S0100000_28(this, 21));
    }
}
