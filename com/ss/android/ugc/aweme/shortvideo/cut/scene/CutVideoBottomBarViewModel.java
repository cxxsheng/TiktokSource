package com.ss.android.ugc.aweme.shortvideo.cut.scene;

import com.bytedance.jedi.arch.BaseJediViewModel;
import com.bytedance.jedi.arch.State;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.ALambdaS12S0000001_46;

/* loaded from: classes42.dex */
public final class CutVideoBottomBarViewModel extends BaseJediViewModel<CutVideoBottomBarState> {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(902));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(903));

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final State defaultState() {
        return new CutVideoBottomBarState(null, null, null, null, null, null, null, null);
    }

    public final void cl1(float f) {
        setState(new ALambdaS12S0000001_46(f, 1));
    }
}
