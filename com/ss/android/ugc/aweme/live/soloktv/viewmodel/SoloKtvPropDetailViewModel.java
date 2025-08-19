package com.ss.android.ugc.aweme.live.soloktv.viewmodel;

import android.view.View;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.State;
import com.bytedance.vcloud.vctrace.BuildConfig;
import kotlin.jvm.internal.AFLambdaS386S0000000_28;
import kotlin.jvm.internal.ALambdaS36S0010000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class SoloKtvPropDetailViewModel extends JediViewModel<SoloKtvDetailState> {
    @Override // com.bytedance.jedi.arch.JediViewModel, androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
    }

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final State defaultState() {
        return new SoloKtvDetailState(null, null, null, null);
    }

    public final void al1() {
        setState(AFLambdaS386S0000000_28.get$arr$(74));
    }

    public final void Yk1(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        setState(new ALambdaS912S0100000_28(view, 189));
    }

    public final void Zk1(KtvMusic ktvMusic) {
        setState(new ALambdaS912S0100000_28(ktvMusic, BuildConfig.VERSION_CODE));
    }

    public final void bl1(boolean z) {
        setState(new ALambdaS36S0010000_28(z, 0));
    }
}
