package com.ss.android.ugc.aweme.commerce.sdk.aiassistant.aggr.presenter;

import X.C1641606Od;
import X.C20738215yj;
import X.C20738715yo;
import X.C863103Is;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.sdk.aiassistant.aggr.ShoppingAIGuideAggrFragmentViewModel;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.viewmodel.ShoppingGuideActivityViewModel;
import kotlin.jvm.internal.ALambdaS515S0200000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class AggrTopBarSwitchPresenter extends C20738715yo {
    public ViewGroup LIZ;
    public C20738215yj LIZIZ;

    public final void LIZ(View view, ShoppingAIGuideAggrFragmentViewModel viewModel) {
        MutableLiveData mutableLiveData;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.LIZ = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zqr);
        ShoppingGuideActivityViewModel shoppingGuideActivityViewModelLIZ = C1641606Od.LIZ(view.getContext());
        if (shoppingGuideActivityViewModelLIZ != null && (mutableLiveData = shoppingGuideActivityViewModelLIZ.d) != null) {
            mutableLiveData.observe(viewModel.Yk1().getViewLifecycleOwner(), new C863103Is(new ALambdaS515S0200000_42(this, viewModel, 38)));
        }
    }
}
