package com.ss.android.ugc.aweme.challenge.ui.header.widget.commerce;

import X.InterfaceC1329790kbG;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.challenge.ui.header.widget.CommonWidget;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class CommerceLiveCoverWidget extends CommonWidget implements InterfaceC1329790kbG {
    public ViewGroup l;

    @Override // X.AbstractC1330370kcC
    public final int LJIILLIIL() {
        return R.layout.__res_0x7f0d0665;
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.header.widget.CommonWidget, X.AbstractC1330370kcC, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public CommerceLiveCoverWidget() {
        super(0);
    }

    @Override // X.InterfaceC1329790kbG
    public final Function0<View> getLayout() {
        return new ALambdaS859S0100000_28(this, 66);
    }

    @Override // X.InterfaceC1329790kbG
    public final void dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        ViewGroup viewGroup = this.l;
        if (viewGroup != null) {
            viewGroup.dispatchTouchEvent(ev);
        }
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.header.widget.CommonWidget
    public final void LJIJJ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.l = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c___res_0x7f0a19bb);
    }
}
