package com.ss.android.ugc.aweme.mate.matelist.list.simplesort;

import X.InterfaceC375120EgV;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.mate.matelist.list.simplesort.MateListSimpleSortVM$notifySimpleSortResult$1", f = "MateListSimpleSortVM.kt", i = {}, l = {248}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class MateListSimpleSortVM$notifySimpleSortResult$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ MateListSimpleSortVM this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MateListSimpleSortVM$notifySimpleSortResult$1(MateListSimpleSortVM mateListSimpleSortVM, Continuation<? super MateListSimpleSortVM$notifySimpleSortResult$1> continuation) {
        super(2, continuation);
        this.this$0 = mateListSimpleSortVM;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MateListSimpleSortVM$notifySimpleSortResult$1(this.this$0, continuation);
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
            MateListSimpleSortVM mateListSimpleSortVM = this.this$0;
            MutableStateFlow<List<InterfaceC375120EgV>> mutableStateFlow = mateListSimpleSortVM.a;
            List<InterfaceC375120EgV> list = CollectionsKt___CollectionsKt.toList(mateListSimpleSortVM.b);
            this.label = 1;
            if (mutableStateFlow.emit(list, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
