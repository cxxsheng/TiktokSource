package com.ss.android.ugc.gamora.editor.cutsame.viewModel;

import X.C0S81;
import X.C693740R2z;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.State;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.cut_ui.MediaItem;
import com.ss.android.ugc.cut_ui.TextItem;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.ALambdaS913S0100000_29;

/* loaded from: classes24.dex */
public final class CutSameShowViewModel extends JediViewModel<CutSameShowState> implements C0S81 {
    public final MutableLiveData<Pair<ArrayList<MediaItem>, ArrayList<TextItem>>> a = new MutableLiveData<>();

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final State defaultState() {
        return new CutSameShowState(new C693740R2z(), null);
    }

    @Override // X.C0S81
    public final void show() {
        setStateImmediate(AFLambdaS387S0000000_29.get$arr$(420));
    }

    @Override // X.C0S81
    public final void Hc1(AVMusic aVMusic) {
        setStateImmediate(new ALambdaS913S0100000_29(aVMusic, 1142));
    }
}
