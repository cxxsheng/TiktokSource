package com.ss.android.ugc.aweme.shortvideo.cut.scene;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.jedi.arch.BaseJediViewModel;
import com.bytedance.jedi.arch.State;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;

/* loaded from: classes42.dex */
public final class CutVideoMultiBottomViewModel extends BaseJediViewModel<CutVideoMultiBottomState> {
    public final Lazy a = LazyKt__LazyJVMKt.lazy((CutVideoMultiBottomViewModel$animationProgress$2) new Function0<MutableLiveData<Pair<? extends Boolean, ? extends Float>>>() { // from class: com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoMultiBottomViewModel$animationProgress$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ MutableLiveData<Pair<? extends Boolean, ? extends Float>> invoke() {
            return new MutableLiveData<>();
        }
    });

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final State defaultState() {
        return new CutVideoMultiBottomState(null);
    }
}
