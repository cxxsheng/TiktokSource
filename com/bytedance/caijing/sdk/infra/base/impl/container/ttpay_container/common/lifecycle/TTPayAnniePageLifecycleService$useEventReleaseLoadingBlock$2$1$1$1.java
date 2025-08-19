package com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.common.lifecycle;

import com.bytedance.caijing.sdk.infra.base.api.container.IEventHelper;
import com.bytedance.caijing.sdk.infra.base.api.container.event.CJJs2NativeEvent;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

@DebugMetadata(c = "com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.common.lifecycle.TTPayAnniePageLifecycleService$useEventReleaseLoadingBlock$2$1$1$1", f = "TTPayAnniePageLifecycleService.kt", i = {}, l = {278}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class TTPayAnniePageLifecycleService$useEventReleaseLoadingBlock$2$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ long $blockLoadingTime;
    public final /* synthetic */ IEventHelper $eventHelper;
    public final /* synthetic */ Function1<CJJs2NativeEvent, Unit> $subscriber;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public TTPayAnniePageLifecycleService$useEventReleaseLoadingBlock$2$1$1$1(long j, IEventHelper iEventHelper, Function1<? super CJJs2NativeEvent, Unit> function1, Continuation<? super TTPayAnniePageLifecycleService$useEventReleaseLoadingBlock$2$1$1$1> continuation) {
        super(2, continuation);
        this.$blockLoadingTime = j;
        this.$eventHelper = iEventHelper;
        this.$subscriber = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TTPayAnniePageLifecycleService$useEventReleaseLoadingBlock$2$1$1$1(this.$blockLoadingTime, this.$eventHelper, this.$subscriber, continuation);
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
            long j = this.$blockLoadingTime;
            this.label = 1;
            if (DelayKt.delay(j, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        this.$eventHelper.unregisterEventSubscriber("cj_release_loading_block", this.$subscriber);
        return Unit.INSTANCE;
    }
}
