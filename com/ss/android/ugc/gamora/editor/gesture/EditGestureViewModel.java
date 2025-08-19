package com.ss.android.ugc.gamora.editor.gesture;

import X.C0S83;
import X.C693740R2z;
import com.bytedance.jedi.arch.JediPairEvent;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.State;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.ALambdaS0S0000003_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class EditGestureViewModel extends JediViewModel<EditGestureState> implements C0S83 {
    @Override // X.C0S83
    public final void Xd() {
        setStateImmediate(AFLambdaS373S0000000_17.get$arr$(285));
    }

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final State defaultState() {
        return new EditGestureState(null, null, null, new C693740R2z());
    }

    @Override // X.C0S83
    public final void nX() {
        setStateImmediate(AFLambdaS373S0000000_17.get$arr$(284));
    }

    public final void Yk1(final float f) {
        final long j = 300;
        setState(new Function1<EditGestureState, EditGestureState>() { // from class: com.ss.android.ugc.gamora.editor.gesture.EditGestureViewModel$animGestureLayout$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ EditGestureState invoke(EditGestureState editGestureState) {
                EditGestureState setState = editGestureState;
                Intrinsics.checkNotNullParameter(setState, "$this$setState");
                return setState.copy(setState.gestureEnable, new JediPairEvent<>(new Pair(Float.valueOf(f), Long.valueOf(j))), setState.gestureLayoutEvent, setState.ui);
            }
        });
    }

    public final void Zk1(float f, float f2, float f3) {
        setState(new ALambdaS0S0000003_17(f, f2, f3, 2));
    }
}
