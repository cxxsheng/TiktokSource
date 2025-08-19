package com.ss.android.ugc.aweme.shortvideo.cut.scene;

import X.C1AL4;
import com.bytedance.jedi.arch.BaseJediViewModel;
import com.bytedance.jedi.arch.State;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;

/* loaded from: classes42.dex */
public final class CutVideoListViewModel extends BaseJediViewModel<CutVideoListState> {
    public int a;
    public int b;
    public final Lazy c = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(904));
    public C1AL4 d;

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final State defaultState() {
        return new CutVideoListState(null, null, null, null, null, null, null, null, null, null);
    }
}
