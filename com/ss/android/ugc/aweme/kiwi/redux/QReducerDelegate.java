package com.ss.android.ugc.aweme.kiwi.redux;

import X.C0M4N;
import X.InterfaceC23656098p;
import X.InterfaceC374080Eep;
import X.InterfaceC934040aIx;
import X.InterfaceC934060aIz;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QStateViewModel;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.ALambdaS245S0300000_22;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class QReducerDelegate<State, TargetAction extends InterfaceC23656098p> implements InterfaceC934040aIx<State> {
    public final InterfaceC934060aIz<State, TargetAction> LIZ;

    public QReducerDelegate(InterfaceC934060aIz<State, TargetAction> reducer) {
        Intrinsics.checkNotNullParameter(reducer, "reducer");
        this.LIZ = reducer;
    }

    @Override // X.InterfaceC934040aIx
    public final State LIZIZ(C0M4N dispatcher, State state, InterfaceC23656098p action) {
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        Intrinsics.checkNotNullParameter(action, "action");
        InterfaceC934060aIz<State, TargetAction> filter = this.LIZ;
        ALambdaS906S0100000_22 aLambdaS906S0100000_22 = new ALambdaS906S0100000_22(state, 580);
        ALambdaS245S0300000_22 aLambdaS245S0300000_22 = new ALambdaS245S0300000_22((QReducerDelegate) this, (QReducerDelegate<int, TargetAction>) dispatcher, (C0M4N) state, 36);
        Intrinsics.checkNotNullParameter(filter, "filter");
        if (filter.LIZ().isInstance(action)) {
            return (State) aLambdaS245S0300000_22.invoke(action);
        }
        return (State) aLambdaS906S0100000_22.invoke(action);
    }

    @Override // X.InterfaceC934040aIx
    public final Object LIZ(QStateViewModel qStateViewModel, InterfaceC374080Eep interfaceC374080Eep, InterfaceC23656098p interfaceC23656098p, Continuation continuation) {
        return Unit.INSTANCE;
    }
}
