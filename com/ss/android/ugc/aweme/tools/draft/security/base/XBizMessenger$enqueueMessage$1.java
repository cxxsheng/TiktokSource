package com.ss.android.ugc.aweme.tools.draft.security.base;

import X.C556150Lko;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.shortvideo.xbiz.XBizEvent;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableSharedFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.draft.security.base.XBizMessenger$enqueueMessage$1", f = "XBizMessenger.kt", i = {}, l = {GsonReflectExperiment.GSON_REDEX_CACHE_NEED, 29}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class XBizMessenger$enqueueMessage$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ XBizEvent $message;
    public int label;
    public final /* synthetic */ XBizMessenger this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XBizMessenger$enqueueMessage$1(XBizMessenger xBizMessenger, XBizEvent xBizEvent, Continuation<? super XBizMessenger$enqueueMessage$1> continuation) {
        super(2, continuation);
        this.this$0 = xBizMessenger;
        this.$message = xBizEvent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new XBizMessenger$enqueueMessage$1(this.this$0, this.$message, continuation);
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
            new ALambdaS844S0100000_13(this.$message, 701);
            MutableSharedFlow<XBizEvent> mutableSharedFlow = this.this$0.LIZ;
            XBizEvent xBizEvent = this.$message;
            this.label = 1;
            if (mutableSharedFlow.emit(xBizEvent, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        MutableSharedFlow<XBizEvent> mutableSharedFlow2 = this.this$0.LIZ;
        C556150Lko c556150Lko = new C556150Lko();
        this.label = 2;
        if (mutableSharedFlow2.emit(c556150Lko, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
