package com.ss.android.ugc.aweme.pad_impl.channel.common.section.base;

import android.view.View;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.pad_impl.channel.common.section.base.BasePadChannelSection$fillSection$1", f = "BasePadChannelSection.kt", i = {}, l = {301}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class BasePadChannelSection$fillSection$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ BasePadChannelSection this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BasePadChannelSection$fillSection$1(BasePadChannelSection basePadChannelSection, Continuation<? super BasePadChannelSection$fillSection$1> continuation) {
        super(2, continuation);
        this.this$0 = basePadChannelSection;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BasePadChannelSection$fillSection$1(this.this$0, continuation);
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
            BasePadChannelSection basePadChannelSection = this.this$0;
            this.label = 1;
            if (basePadChannelSection.LIZLLL(this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        this.this$0.setVisibility(0);
        View containerView = this.this$0.getContainerView();
        if (containerView != null) {
            containerView.setVisibility(0);
        }
        return Unit.INSTANCE;
    }
}
