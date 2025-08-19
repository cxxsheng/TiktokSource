package com.ss.android.ugc.aweme.usercenter.internal.logic;

import X.C378450Els;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableSharedFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.usercenter.internal.logic.TableUnifyStateManager$notifyDetailChangeIfNeed$1", f = "TableUnifyStateManager.kt", i = {}, l = {80}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class TableUnifyStateManager$notifyDetailChangeIfNeed$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function0<C378450Els<Object>> $block;
    public final /* synthetic */ MutableSharedFlow<C378450Els<Object>> $tableFlow;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TableUnifyStateManager$notifyDetailChangeIfNeed$1(MutableSharedFlow<C378450Els<Object>> mutableSharedFlow, Function0<C378450Els<Object>> function0, Continuation<? super TableUnifyStateManager$notifyDetailChangeIfNeed$1> continuation) {
        super(2, continuation);
        this.$tableFlow = mutableSharedFlow;
        this.$block = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TableUnifyStateManager$notifyDetailChangeIfNeed$1(this.$tableFlow, this.$block, continuation);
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
            MutableSharedFlow<C378450Els<Object>> mutableSharedFlow = this.$tableFlow;
            C378450Els<Object> c378450ElsInvoke = this.$block.invoke();
            this.label = 1;
            if (mutableSharedFlow.emit(c378450ElsInvoke, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
