package com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.logiccomponent;

import X.C714730Ru0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableSharedFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.logiccomponent.ADVEditorEffectLogicComponent$initMessageCenter$1$1", f = "ADVEditorEffectLogicApi.kt", i = {}, l = {422}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class ADVEditorEffectLogicComponent$initMessageCenter$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C714730Ru0 $message;
    public int label;
    public final /* synthetic */ ADVEditorEffectLogicComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ADVEditorEffectLogicComponent$initMessageCenter$1$1(ADVEditorEffectLogicComponent aDVEditorEffectLogicComponent, C714730Ru0 c714730Ru0, Continuation<? super ADVEditorEffectLogicComponent$initMessageCenter$1$1> continuation) {
        super(2, continuation);
        this.this$0 = aDVEditorEffectLogicComponent;
        this.$message = c714730Ru0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ADVEditorEffectLogicComponent$initMessageCenter$1$1(this.this$0, this.$message, continuation);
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
            MutableSharedFlow<C714730Ru0> mutableSharedFlow = this.this$0.j;
            C714730Ru0 c714730Ru0 = this.$message;
            Intrinsics.checkNotNull(c714730Ru0);
            this.label = 1;
            if (mutableSharedFlow.emit(c714730Ru0, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
