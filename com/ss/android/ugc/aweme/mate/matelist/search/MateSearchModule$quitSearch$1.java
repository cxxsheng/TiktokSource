package com.ss.android.ugc.aweme.mate.matelist.search;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.mate.matelist.search.MateSearchModule$quitSearch$1", f = "MateSearchModule.kt", i = {}, l = {185, 186}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class MateSearchModule$quitSearch$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ MateSearchModule this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MateSearchModule$quitSearch$1(MateSearchModule mateSearchModule, Continuation<? super MateSearchModule$quitSearch$1> continuation) {
        super(2, continuation);
        this.this$0 = mateSearchModule;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MateSearchModule$quitSearch$1(this.this$0, continuation);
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
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            MateSearchVM mateSearchVMLIZIZ = this.this$0.LIZIZ();
            this.label = 1;
            if (mateSearchVMLIZIZ.bl1(this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        MateSearchModule mateSearchModule = this.this$0;
        MateSearchEvent mateSearchEvent = MateSearchEvent.Quit;
        this.label = 2;
        if (mateSearchModule.LIZ(mateSearchEvent, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
