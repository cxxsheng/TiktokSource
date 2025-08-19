package com.ss.android.ugc.aweme.shortvideo.cut.scene;

import X.C1776250wDM;
import X.C1G59;
import com.bytedance.jedi.arch.BaseJediViewModel;
import com.bytedance.jedi.arch.State;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.ALambdaS32S0001000_17;

/* loaded from: classes10.dex */
public final class MiniAppShareBgmViewModel extends BaseJediViewModel<MiniAppShareBgmViewState> {
    @Override // com.bytedance.jedi.arch.JediViewModel
    public final State defaultState() {
        return new MiniAppShareBgmViewState(null, 0);
    }

    public final void cl1(int i) {
        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("set statusCode : ");
        sb.append(i);
        C1G59.LIZLLL(c1776250wDM, "MiniAppShareBgmViewModel", StringBuilderCache.release(sb));
        setState(new ALambdaS32S0001000_17(i, 2));
    }
}
