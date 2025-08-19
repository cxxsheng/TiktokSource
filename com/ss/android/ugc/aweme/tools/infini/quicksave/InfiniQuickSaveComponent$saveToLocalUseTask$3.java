package com.ss.android.ugc.aweme.tools.infini.quicksave;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.quicksave.InfiniQuickSaveComponent$saveToLocalUseTask$3", f = "InfiniQuickSaveComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class InfiniQuickSaveComponent$saveToLocalUseTask$3 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
    public /* synthetic */ boolean Z$0;
    public int label;

    public InfiniQuickSaveComponent$saveToLocalUseTask$3(Continuation<? super InfiniQuickSaveComponent$saveToLocalUseTask$3> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        InfiniQuickSaveComponent$saveToLocalUseTask$3 infiniQuickSaveComponent$saveToLocalUseTask$3 = new InfiniQuickSaveComponent$saveToLocalUseTask$3(continuation);
        infiniQuickSaveComponent$saveToLocalUseTask$3.Z$0 = ((Boolean) obj).booleanValue();
        return infiniQuickSaveComponent$saveToLocalUseTask$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Continuation<? super Unit> continuation) {
        return invoke(bool.booleanValue(), continuation);
    }

    public final Object invoke(boolean z, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(Boolean.valueOf(z), continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Exception {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.Z$0) {
                return Unit.INSTANCE;
            }
            throw new Exception("prepare");
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
