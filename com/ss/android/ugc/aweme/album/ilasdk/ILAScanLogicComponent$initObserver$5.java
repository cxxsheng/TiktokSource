package com.ss.android.ugc.aweme.album.ilasdk;

import com.ss.android.ugc.aweme.album.als.search.authority.AlbumAuthorityDataCenter;
import com.ss.android.ugc.aweme.album.ilasdk.callback.ILAScanObserver;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableSharedFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.album.ilasdk.ILAScanLogicComponent$initObserver$5", f = "ILAScanLogicComponent.kt", i = {}, l = {251}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class ILAScanLogicComponent$initObserver$5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ ILAScanLogicComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ILAScanLogicComponent$initObserver$5(ILAScanLogicComponent iLAScanLogicComponent, Continuation<? super ILAScanLogicComponent$initObserver$5> continuation) {
        super(2, continuation);
        this.this$0 = iLAScanLogicComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ILAScanLogicComponent$initObserver$5(this.this$0, continuation);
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
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            MutableSharedFlow<Boolean> mutableSharedFlow = AlbumAuthorityDataCenter.LIZ;
            MutableSharedFlow<Boolean> mutableSharedFlow2 = AlbumAuthorityDataCenter.LIZ;
            final ILAScanLogicComponent iLAScanLogicComponent = this.this$0;
            FlowCollector<? super Boolean> flowCollector = new FlowCollector() { // from class: X.097n
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    ILAScanObserver iLAScanObserver;
                    if (!((Boolean) obj2).booleanValue() && (iLAScanObserver = iLAScanLogicComponent.h) != null) {
                        iLAScanObserver.LIZLLL(ILAScanObserver.State.STOP);
                    }
                    return Unit.INSTANCE;
                }
            };
            this.label = 1;
            if (mutableSharedFlow2.collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        throw new KotlinNothingValueException();
    }
}
