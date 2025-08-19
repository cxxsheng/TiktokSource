package com.ss.android.ugc.aweme.challenge.ui.header;

import X.AbstractC1330370kcC;
import android.view.View;
import android.widget.LinearLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.WidgetManager;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.ALambdaS859S0100000_28;

/* loaded from: classes22.dex */
public final class LiveHeaderWidget extends ChallengeHeaderWidget {
    public final Lazy y = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(86));
    public final Lazy z = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(87));
    public final Lazy A = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 54));

    @Override // com.ss.android.ugc.aweme.challenge.ui.header.ChallengeHeaderWidget, X.AbstractC1330370kcC
    public final int LJIILLIIL() {
        return R.layout.__res_0x7f0d0642;
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.header.ChallengeHeaderWidget, X.AbstractC1330370kcC, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.header.ChallengeHeaderWidget
    public final LiveData LJIJJ() {
        return new MutableLiveData();
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.header.ChallengeHeaderWidget
    public final void LJJI(float f) {
        LinearLayout linearLayout = this.h;
        if (linearLayout != null) {
            linearLayout.setAlpha(1 - f);
        }
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.header.ChallengeHeaderWidget, X.AbstractC1330370kcC
    public final void LJIJ(View view) {
        if (view == null) {
            return;
        }
        WidgetManager widgetManagerLJIIZILJ = LJIIZILJ();
        widgetManagerLJIIZILJ.load(R.id.blk, (AbstractC1330370kcC) this.y.getValue());
        widgetManagerLJIIZILJ.load(R.id.bqm, (AbstractC1330370kcC) this.z.getValue());
        widgetManagerLJIIZILJ.load(R.id.fv_, (AbstractC1330370kcC) this.A.getValue());
        this.h = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lv7);
        new MutableLiveData().setValue(Unit.INSTANCE);
    }
}
