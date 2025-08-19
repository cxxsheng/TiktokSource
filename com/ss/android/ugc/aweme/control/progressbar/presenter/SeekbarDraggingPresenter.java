package com.ss.android.ugc.aweme.control.progressbar.presenter;

import X.C2337008yz;
import X.C2337208z1;
import X.C863603Ix;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.o.oseekbar.model.OISeekbarModel;
import com.ss.android.ugc.aweme.o.oseekbar.presenter.BaseOSeekbarPresenter;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class SeekbarDraggingPresenter extends BaseOSeekbarPresenter {
    public final String h;
    public IPinchViewModel i;

    public SeekbarDraggingPresenter(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.h = enterFrom;
    }

    @Override // com.ss.android.ugc.aweme.o.oseekbar.presenter.BaseOSeekbarPresenter
    public final void V(OISeekbarModel oISeekbarModel) {
        NextLiveData<C2337008yz> nextLiveData;
        FragmentActivity fragmentActivity = (FragmentActivity) getQContext().activityNullable();
        if (fragmentActivity != null) {
            this.i = FeedPinchService.INSTANCE.getPinchViewModel(fragmentActivity, this.h);
        }
        C2337208z1 c2337208z1T = T();
        if (c2337208z1T != null && (nextLiveData = c2337208z1T.a) != null) {
            nextLiveData.observe(getQContext().lifecycleOwner(), new C863603Ix(new ALambdaS888S0100000_4(this, 173)));
        }
    }
}
