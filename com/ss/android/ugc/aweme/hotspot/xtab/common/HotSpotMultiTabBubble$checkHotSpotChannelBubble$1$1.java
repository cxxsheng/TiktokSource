package com.ss.android.ugc.aweme.hotspot.xtab.common;

import X.C1D5G;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.hotspot.xtab.common.HotSpotMultiTabBubble$checkHotSpotChannelBubble$1$1", f = "HotSpotMultiTabBubble.kt", i = {}, l = {95}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class HotSpotMultiTabBubble$checkHotSpotChannelBubble$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C1D5G $homeBubbleAbility;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HotSpotMultiTabBubble$checkHotSpotChannelBubble$1$1(C1D5G c1d5g, Continuation<? super HotSpotMultiTabBubble$checkHotSpotChannelBubble$1$1> continuation) {
        super(2, continuation);
        this.$homeBubbleAbility = c1d5g;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HotSpotMultiTabBubble$checkHotSpotChannelBubble$1$1(this.$homeBubbleAbility, continuation);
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
            HotSpotMultiTabBubble hotSpotMultiTabBubble = HotSpotMultiTabBubble.LIZ;
            C1D5G c1d5g = this.$homeBubbleAbility;
            this.label = 1;
            if (hotSpotMultiTabBubble.LIZJ(c1d5g, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
