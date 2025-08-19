package com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainpagefragment;

import com.ss.android.ugc.aweme.homepage.experiment.HomeScrollMonitorConfigExp;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainpagefragment.MPFScrollMonitorComponent$onViewCreated$1", f = "MPFScrollMonitorComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
public final class MPFScrollMonitorComponent$onViewCreated$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ MPFScrollMonitorComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MPFScrollMonitorComponent$onViewCreated$1(MPFScrollMonitorComponent mPFScrollMonitorComponent, Continuation<? super MPFScrollMonitorComponent$onViewCreated$1> continuation) {
        super(2, continuation);
        this.this$0 = mPFScrollMonitorComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MPFScrollMonitorComponent$onViewCreated$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            this.this$0.h.getValue();
            this.this$0.d.getValue();
            this.this$0.e.getValue();
            HomeScrollMonitorConfigExp.LIZ();
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
