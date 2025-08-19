package com.ss.android.ugc.aweme.pinch.inner.presenter.seekbar;

import X.C03JX;
import X.C2337208z1;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.o.oseekbar.model.OISeekbarModel;
import com.ss.android.ugc.aweme.o.oseekbar.presenter.BaseOSeekbarPresenter;
import com.ss.android.ugc.aweme.o.oseekbar.view.SeekBarState;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS888S0100000_4;

/* loaded from: classes45.dex */
public final class SeekbarBgMaskPresenter extends BaseOSeekbarPresenter {
    public View h;
    public View i;

    @Override // com.ss.android.ugc.aweme.o.oseekbar.presenter.BaseOSeekbarPresenter
    public final void V(OISeekbarModel oISeekbarModel) {
        NextLiveData<Pair<SeekBarState.State, SeekBarState.State>> nextLiveData;
        ViewGroup viewGroup;
        ViewParent parent = getView().getParent();
        if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, getView());
            viewGroup.addView(getView(), 0);
        }
        this.h = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.ter);
        this.i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.teq);
        C2337208z1 c2337208z1T = T();
        if (c2337208z1T != null && (nextLiveData = c2337208z1T.i) != null) {
            nextLiveData.observe(getQContext().lifecycleOwner(), new C03JX(new ALambdaS888S0100000_4(this, 626)));
        }
    }
}
