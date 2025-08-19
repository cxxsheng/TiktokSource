package com.bytedance.ies.ugc.aweme.classroom.vm.base;

import X.AbstractC374180Eez;
import X.C851040XJz;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;

/* loaded from: classes14.dex */
public abstract class BaseStateViewModel<State> extends AbstractC374180Eez<State> {
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 198));

    public abstract State gl1();

    @Override // X.AbstractC374180Eez
    public final MutableSharedFlow<State> Yk1() {
        return ((C851040XJz) this.b.getValue()).LIZJ;
    }

    public final State hl1() {
        C851040XJz c851040XJz = (C851040XJz) this.b.getValue();
        State state = c851040XJz.LIZIZ.get();
        if (state == null) {
            return c851040XJz.LIZ;
        }
        return state;
    }

    public final void il1(Function1 producer) {
        Intrinsics.checkNotNullParameter(producer, "producer");
        C851040XJz c851040XJz = (C851040XJz) this.b.getValue();
        c851040XJz.getClass();
        State state = c851040XJz.LIZIZ.get();
        if (state == null) {
            state = c851040XJz.LIZ;
        }
        Object objInvoke = producer.invoke(state);
        AtomicReference<State> atomicReference = c851040XJz.LIZIZ;
        Object obj = atomicReference.get();
        while (!atomicReference.compareAndSet(obj, objInvoke) && atomicReference.get() == obj) {
        }
        c851040XJz.LIZJ.tryEmit(objInvoke);
    }

    @Override // X.AbstractC374180Eez
    public final Flow fl1(MutableSharedFlow mutableSharedFlow, boolean z) {
        Intrinsics.checkNotNullParameter(mutableSharedFlow, "<this>");
        if (z) {
            return FlowKt.flow(new BaseStateViewModelKt$dropFirstWhen$1(mutableSharedFlow, new BaseStateViewModel$skipInitialInternal$1(this, null), null));
        }
        return mutableSharedFlow;
    }
}
