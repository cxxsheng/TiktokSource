package com.bytedance.ies.ezdatanode.node;

import X.InterfaceC1403920mWp;
import X.InterfaceC1405950ma6;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.ies.ezdatanode.node.BaseDataNode$doInit$4$onDataChange$1", f = "BaseDataNode.kt", i = {}, l = {135}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes24.dex */
public final class BaseDataNode$doInit$4$onDataChange$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ InterfaceC1403920mWp<Object> $dataChangeResult;
    public int label;
    public final /* synthetic */ BaseDataNode<Object> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseDataNode$doInit$4$onDataChange$1(BaseDataNode<Object> baseDataNode, InterfaceC1403920mWp<Object> interfaceC1403920mWp, Continuation<? super BaseDataNode$doInit$4$onDataChange$1> continuation) {
        super(2, continuation);
        this.this$0 = baseDataNode;
        this.$dataChangeResult = interfaceC1403920mWp;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BaseDataNode$doInit$4$onDataChange$1(this.this$0, this.$dataChangeResult, continuation);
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
            BaseDataNode<Object> baseDataNode = this.this$0;
            InterfaceC1405950ma6<Object> interfaceC1405950ma6 = baseDataNode.LJI;
            if (interfaceC1405950ma6 != null) {
                baseDataNode.LJJIIJZLJL();
                this.label = 1;
                if (interfaceC1405950ma6.LIZIZ() == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
        return Unit.INSTANCE;
    }
}
