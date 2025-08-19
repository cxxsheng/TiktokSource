package com.bytedance.ies.argus.aspect.eventCenter;

import com.bytedance.ies.argus.aspect.eventCenter.BaseEventCenter;
import com.bytedance.ies.argus.base.ArgusMonitor;
import com.bytedance.ies.argus.util.CommonUtils;
import java.util.List;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;

@DebugMetadata(c = "com.bytedance.ies.argus.aspect.eventCenter.BaseEventCenter$VerifyHandler$executeReportTask$2", f = "BaseEventCenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes26.dex */
public final class BaseEventCenter$VerifyHandler$executeReportTask$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ BaseEventCenter.VerifyHandler<PARAMS, REWRITE_PAYLOAD> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseEventCenter$VerifyHandler$executeReportTask$2(BaseEventCenter.VerifyHandler<PARAMS, REWRITE_PAYLOAD> verifyHandler, Continuation<? super BaseEventCenter$VerifyHandler$executeReportTask$2> continuation) {
        super(2, continuation);
        this.this$0 = verifyHandler;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BaseEventCenter$VerifyHandler$executeReportTask$2(this.this$0, continuation);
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
            CommonUtils commonUtils = CommonUtils.LIZ;
            List<Deferred<?>> list = this.this$0.LIZJ;
            commonUtils.getClass();
            CommonUtils.LJIIIIZZ(list);
            Lazy lazy = ArgusMonitor.LIZ;
            ArgusMonitor.LIZIZ(this.this$0.LIZIZ);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
