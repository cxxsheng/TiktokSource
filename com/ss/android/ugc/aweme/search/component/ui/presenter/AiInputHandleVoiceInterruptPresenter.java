package com.ss.android.ugc.aweme.search.component.ui.presenter;

import X.C1182904dE;
import X.C1201820hGr;
import X.C1206990hPC;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import com.ss.android.ugc.aweme.search.component.ui.input.state.VoiceInputEndEvent;
import com.ss.ttm.player.MediaPlayer;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class AiInputHandleVoiceInterruptPresenter extends QFragmentPresenter {
    public final Function0<C1206990hPC> a;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        C1201820hGr c1201820hGr = (C1201820hGr) getQContext().vmOfManager(C1201820hGr.class);
        if (c1201820hGr != null) {
            NextLiveData<Unit> nextLiveData = c1201820hGr.c;
            if (nextLiveData != null) {
                nextLiveData.observe(getQContext().lifecycleOwner(), new C1182904dE(new ALambdaS910S0100000_26(this, 512)));
            }
            NextLiveData<VoiceInputEndEvent> nextLiveData2 = c1201820hGr.d;
            if (nextLiveData2 != null) {
                nextLiveData2.observe(getQContext().lifecycleOwner(), new C1182904dE(new ALambdaS910S0100000_26(this, MediaPlayer.MEDIA_PLAYER_OPTION_MODULE_ID)));
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiInputHandleVoiceInterruptPresenter(Fragment fragment, Function0<C1206990hPC> function0) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = function0;
    }
}
