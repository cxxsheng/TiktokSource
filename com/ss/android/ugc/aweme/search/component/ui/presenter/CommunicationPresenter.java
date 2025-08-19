package com.ss.android.ugc.aweme.search.component.ui.presenter;

import X.C0KIM;
import X.C1183004dF;
import X.C1201570hGS;
import X.C1201590hGU;
import X.C1202650hIC;
import X.InterfaceC1195530h6i;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.aweme.search.component.ui.input.config.BaseAiInputConfig;
import com.ss.ttm.player.MediaPlayer;
import kotlin.jvm.internal.ALambdaS910S0100000_26;

/* loaded from: classes20.dex */
public final class CommunicationPresenter extends QPresenter {
    public final InterfaceC1195530h6i a;
    public final BaseAiInputConfig b;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        NextLiveData<C1201590hGU> nextLiveData;
        MutableLiveData<C1201590hGU> mutableLiveData;
        C1201570hGS c1201570hGSLIZ = C0KIM.LIZ(QPresenterKt.getActivity(this));
        if (c1201570hGSLIZ != null && (mutableLiveData = c1201570hGSLIZ.a) != null) {
            mutableLiveData.observe(getQContext().lifecycleOwner(), new C1183004dF(new ALambdaS910S0100000_26(this, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE)));
        }
        C1202650hIC c1202650hIC = (C1202650hIC) getQContext().vmOfManager(C1202650hIC.class);
        if (c1202650hIC != null && (nextLiveData = c1202650hIC.r) != null) {
            nextLiveData.observe(getQContext().lifecycleOwner(), new C1183004dF(new ALambdaS910S0100000_26(this, 515)));
        }
    }

    public CommunicationPresenter(InterfaceC1195530h6i interfaceC1195530h6i, BaseAiInputConfig baseAiInputConfig) {
        this.a = interfaceC1195530h6i;
        this.b = baseAiInputConfig;
    }
}
