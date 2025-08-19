package com.ss.android.ugc.aweme.challenge.ui.header.widget;

import X.C03L2;
import X.C282360AvH;
import Y.AObjectS66S0200000_4;
import android.animation.AnimatorSet;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.challenge.ui.header.ChallengeFilterBlock;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS227S0300000_4;
import kotlin.jvm.internal.ALambdaS242S0300000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes45.dex */
public final class FilterWidget extends CommonWidget {
    public ChallengeFilterBlock l;

    /* renamed from: m, reason: collision with root package name */
    public final MutableLiveData<Unit> f8872m;

    @Override // X.AbstractC1330370kcC
    public final int LJIILLIIL() {
        return R.layout.__res_0x7f0d0639;
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.header.widget.CommonWidget, X.AbstractC1330370kcC, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public FilterWidget() {
        super(0);
        this.f8872m = new MutableLiveData<>();
    }

    @Override // X.AbstractC1330370kcC
    public final void onDestroy() {
        super.onDestroy();
        ChallengeFilterBlock challengeFilterBlock = this.l;
        if (challengeFilterBlock != null) {
            AnimatorSet animatorSet = challengeFilterBlock.LJFF;
            if (animatorSet != null) {
                animatorSet.removeAllListeners();
                animatorSet.cancel();
                challengeFilterBlock.LJFF = null;
            }
            if (challengeFilterBlock.LJI) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(challengeFilterBlock.LIZIZ());
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.header.widget.CommonWidget
    public final void LJIJJ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
        mediatorLiveData.addSource(LJIJI().p, new C03L2(new ALambdaS242S0300000_19(booleanRef, (Ref.BooleanRef) mediatorLiveData, (MediatorLiveData<Boolean>) booleanRef2, (Ref.BooleanRef) 17)));
        mediatorLiveData.addSource(LJIJI().n, new C03L2(new ALambdaS227S0300000_4(booleanRef2, (Ref.BooleanRef) mediatorLiveData, (MediatorLiveData<Boolean>) booleanRef, (Ref.BooleanRef) 11)));
        C282360AvH.LIZ(mediatorLiveData).observe(getLifecycleOwner(), new AObjectS66S0200000_4(this, view, 3));
    }
}
