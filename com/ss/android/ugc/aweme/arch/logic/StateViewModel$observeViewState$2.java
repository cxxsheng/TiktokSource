package com.ss.android.ugc.aweme.arch.logic;

import X.InterfaceC374110Ees;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: Add missing generic type declarations: [S] */
/* loaded from: classes54.dex */
public /* synthetic */ class StateViewModel$observeViewState$2<S> extends FunctionReferenceImpl implements Function2<S, Continuation<? super Unit>, Object>, SuspendFunction {
    public StateViewModel$observeViewState$2(Object obj) {
        super(2, obj, Intrinsics.Kotlin.class, "suspendConversion0", "observeViewState$suspendConversion0(Lkotlin/jvm/functions/Function1;Lcom/ss/android/ugc/aweme/arch/viewstate/IViewState;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
    }

    /* JADX WARN: Incorrect types in method signature: (TS;Lkotlin/coroutines/Continuation<-Lkotlin/Unit;>;)Ljava/lang/Object; */
    public final Object invoke(InterfaceC374110Ees interfaceC374110Ees, Continuation continuation) {
        ((Function1) this.receiver).invoke(interfaceC374110Ees);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Continuation<? super Unit> continuation) {
        return invoke((InterfaceC374110Ees) obj, (Continuation) continuation);
    }
}
