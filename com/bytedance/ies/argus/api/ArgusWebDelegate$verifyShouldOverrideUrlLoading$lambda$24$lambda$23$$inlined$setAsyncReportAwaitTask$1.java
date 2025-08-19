package com.bytedance.ies.argus.api;

import X.AbstractC1523920peN;
import com.bytedance.ies.argus.aspect.eventCenter.BaseEventCenter;
import com.bytedance.ies.argus.bean.ArgusWebViewAspect;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.ies.argus.api.ArgusWebDelegate$verifyShouldOverrideUrlLoading$lambda$24$lambda$23$$inlined$setAsyncReportAwaitTask$1", f = "ArgusWebDelegate.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class ArgusWebDelegate$verifyShouldOverrideUrlLoading$lambda$24$lambda$23$$inlined$setAsyncReportAwaitTask$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ ArgusWebViewAspect $callingAspect$inlined;
    public final /* synthetic */ CopyOnWriteArrayList $externServiceList$inlined;
    public final /* synthetic */ BaseEventCenter.VerifyHandler $this_apply$inlined;
    public int label;
    public final /* synthetic */ ArgusWebDelegate this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ArgusWebDelegate$verifyShouldOverrideUrlLoading$lambda$24$lambda$23$$inlined$setAsyncReportAwaitTask$1(Continuation continuation, CopyOnWriteArrayList copyOnWriteArrayList, ArgusWebDelegate argusWebDelegate, ArgusWebViewAspect argusWebViewAspect, BaseEventCenter.VerifyHandler verifyHandler) {
        super(2, continuation);
        this.$externServiceList$inlined = copyOnWriteArrayList;
        this.this$0 = argusWebDelegate;
        this.$callingAspect$inlined = argusWebViewAspect;
        this.$this_apply$inlined = verifyHandler;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ArgusWebDelegate$verifyShouldOverrideUrlLoading$lambda$24$lambda$23$$inlined$setAsyncReportAwaitTask$1(continuation, this.$externServiceList$inlined, this.this$0, this.$callingAspect$inlined, this.$this_apply$inlined);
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
            Iterator it = this.$externServiceList$inlined.iterator();
            while (it.hasNext()) {
                ((AbstractC1523920peN) it.next()).LIZIZ();
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
