package com.ss.android.ugc.aweme.sidebar.templateui.banner;

import X.AbstractC547750LTm;
import X.InterfaceC547740LTl;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.sidebar.templateui.banner.SideBarBannerViewHolder$delayPlayDone$1", f = "SideBarBannerViewHolder.kt", i = {}, l = {90}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class SideBarBannerViewHolder$delayPlayDone$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ long $delayMs;
    public int label;
    public final /* synthetic */ AbstractC547750LTm this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SideBarBannerViewHolder$delayPlayDone$1(long j, AbstractC547750LTm abstractC547750LTm, Continuation<? super SideBarBannerViewHolder$delayPlayDone$1> continuation) {
        super(2, continuation);
        this.$delayMs = j;
        this.this$0 = abstractC547750LTm;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SideBarBannerViewHolder$delayPlayDone$1(this.$delayMs, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        InterfaceC547740LTl interfaceC547740LTl;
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
            long j = this.$delayMs;
            this.label = 1;
            if (DelayKt.delay(j, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        AbstractC547750LTm abstractC547750LTm = this.this$0;
        if (abstractC547750LTm.a && (interfaceC547740LTl = abstractC547750LTm.b) != null) {
            interfaceC547740LTl.LIZ();
        }
        return Unit.INSTANCE;
    }
}
