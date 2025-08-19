package com.ss.android.ugc.aweme.feed.vr.detail.quick;

import X.C03J2;
import X.C2337008yz;
import X.C2337208z1;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.o.oseekbar.model.OISeekbarModel;
import com.ss.android.ugc.aweme.o.oseekbar.presenter.BaseOSeekbarPresenter;
import kotlin.jvm.internal.ALambdaS888S0100000_4;

/* loaded from: classes45.dex */
public final class VRDetailSeekBarPresenter extends BaseOSeekbarPresenter {
    @Override // com.ss.android.ugc.aweme.o.oseekbar.presenter.BaseOSeekbarPresenter
    public final void V(OISeekbarModel oISeekbarModel) {
        NextLiveData<C2337008yz> nextLiveData;
        C2337208z1 c2337208z1T = T();
        if (c2337208z1T != null && (nextLiveData = c2337208z1T.a) != null) {
            nextLiveData.observe(getQContext().lifecycleOwner(), new C03J2(new ALambdaS888S0100000_4(this, 232)));
        }
    }
}
