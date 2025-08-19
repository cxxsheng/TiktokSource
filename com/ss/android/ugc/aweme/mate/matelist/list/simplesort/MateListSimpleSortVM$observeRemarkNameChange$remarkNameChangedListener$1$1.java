package com.ss.android.ugc.aweme.mate.matelist.list.simplesort;

import X.C10W7;
import X.InterfaceC370710EYo;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.mate.matelist.list.simplesort.MateListSimpleSortVM$observeRemarkNameChange$remarkNameChangedListener$1$1", f = "MateListSimpleSortVM.kt", i = {}, l = {126}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class MateListSimpleSortVM$observeRemarkNameChange$remarkNameChangedListener$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C10W7 $remarkNameModel;
    public int label;
    public final /* synthetic */ MateListSimpleSortVM this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MateListSimpleSortVM$observeRemarkNameChange$remarkNameChangedListener$1$1(MateListSimpleSortVM mateListSimpleSortVM, C10W7 c10w7, Continuation<? super MateListSimpleSortVM$observeRemarkNameChange$remarkNameChangedListener$1$1> continuation) {
        super(2, continuation);
        this.this$0 = mateListSimpleSortVM;
        this.$remarkNameModel = c10w7;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MateListSimpleSortVM$observeRemarkNameChange$remarkNameChangedListener$1$1(this.this$0, this.$remarkNameModel, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            InterfaceC370710EYo interfaceC370710EYo = this.this$0.d;
            if (interfaceC370710EYo != null) {
                ALambdaS892S0100000_8 aLambdaS892S0100000_8 = new ALambdaS892S0100000_8(this.$remarkNameModel, 334);
                this.label = 1;
                if (interfaceC370710EYo.q00(this, aLambdaS892S0100000_8) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
        return Unit.INSTANCE;
    }
}
