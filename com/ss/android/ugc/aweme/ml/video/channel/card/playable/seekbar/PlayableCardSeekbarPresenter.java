package com.ss.android.ugc.aweme.ml.video.channel.card.playable.seekbar;

import X.C1173404bh;
import X.C1366190lXy;
import X.C2337008yz;
import X.C2337208z1;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.o.oseekbar.model.OISeekbarModel;
import com.ss.android.ugc.aweme.o.oseekbar.presenter.BaseOSeekbarPresenter;
import com.ss.android.ugc.aweme.o.oseekbar.view.OSeekBar;
import kotlin.jvm.internal.ALambdaS888S0100000_4;

/* loaded from: classes45.dex */
public final class PlayableCardSeekbarPresenter extends BaseOSeekbarPresenter {
    @Override // com.ss.android.ugc.aweme.o.oseekbar.presenter.BaseOSeekbarPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        NextLiveData<C1366190lXy> nextLiveData;
        C1366190lXy value;
        super.onUnBind();
        OSeekBar oSeekBar = (OSeekBar) getQuery().find(R.id.srd).viewNullable();
        if (oSeekBar != null) {
            oSeekBar.setProgress(0);
        }
        C2337208z1 c2337208z1T = T();
        if (c2337208z1T != null && (nextLiveData = c2337208z1T.d) != null && (value = nextLiveData.getValue()) != null) {
            value.LIZ = 0;
        }
    }

    @Override // com.ss.android.ugc.aweme.o.oseekbar.presenter.BaseOSeekbarPresenter
    public final void V(OISeekbarModel oISeekbarModel) {
        NextLiveData<C2337008yz> nextLiveData;
        C2337208z1 c2337208z1T = T();
        if (c2337208z1T != null && (nextLiveData = c2337208z1T.a) != null) {
            nextLiveData.observe(getQContext().lifecycleOwner(), new C1173404bh(new ALambdaS888S0100000_4(this, 588)));
        }
    }
}
