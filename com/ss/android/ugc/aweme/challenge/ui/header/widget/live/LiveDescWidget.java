package com.ss.android.ugc.aweme.challenge.ui.header.widget.live;

import Y.AObjectS83S0200000_28;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.challenge.ui.header.widget.CommonWidget;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS386S0000000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class LiveDescWidget extends CommonWidget {
    public final MutableLiveData<Unit> l;

    /* renamed from: m, reason: collision with root package name */
    public DmtTextView f8879m;
    public ViewGroup n;
    public DmtTextView o;
    public ImageView p;

    @Override // X.AbstractC1330370kcC
    public final int LJIILLIIL() {
        return R.layout.__res_0x7f0d063e;
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.header.widget.CommonWidget, X.AbstractC1330370kcC, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveDescWidget(MutableLiveData<Unit> listener) {
        super(0);
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.l = listener;
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.header.widget.CommonWidget
    public final void LJIJJ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Transformations.map(LJIJI().j, AFLambdaS386S0000000_28.get$arr$(21)).observe(getLifecycleOwner(), new AObjectS83S0200000_28(this, view, 5));
    }
}
