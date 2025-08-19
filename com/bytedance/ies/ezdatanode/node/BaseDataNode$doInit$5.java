package com.bytedance.ies.ezdatanode.node;

import X.C1405740mZl;
import X.InterfaceC1405950ma6;
import com.bytedance.ies.ezdatanode.data.DataNodeMutationType;
import java.util.List;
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

@DebugMetadata(c = "com.bytedance.ies.ezdatanode.node.BaseDataNode$doInit$5", f = "BaseDataNode.kt", i = {}, l = {148}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes24.dex */
public final class BaseDataNode$doInit$5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ BaseDataNode<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseDataNode$doInit$5(BaseDataNode<T> baseDataNode, Continuation<? super BaseDataNode$doInit$5> continuation) {
        super(2, continuation);
        this.this$0 = baseDataNode;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BaseDataNode$doInit$5(this.this$0, continuation);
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
            BaseDataNode<T> baseDataNode = this.this$0;
            InterfaceC1405950ma6<T> interfaceC1405950ma6 = baseDataNode.LJI;
            if (interfaceC1405950ma6 != 0) {
                baseDataNode.LJJIIJZLJL();
                this.label = 1;
                obj = interfaceC1405950ma6.LIZ(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
        List list = (List) obj;
        if (list != null) {
            if (!list.isEmpty()) {
                C1405740mZl c1405740mZl = this.this$0.LJFF;
                if (c1405740mZl == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dataOperatorDelegate");
                    c1405740mZl = null;
                }
                c1405740mZl.LJIJI(list, DataNodeMutationType.CACHE, true);
            }
            return Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }
}
