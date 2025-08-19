package com.ss.android.ugc.aweme.hotspot.xtab.common;

import X.C1D5G;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.hotspot.xtab.common.HotSpotMultiTabBubble$showMultiTabBubble$3", f = "HotSpotMultiTabBubble.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class HotSpotMultiTabBubble$showMultiTabBubble$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C1D5G $homeBubbleAbility;
    public final /* synthetic */ String $multiTabBubbleText;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HotSpotMultiTabBubble$showMultiTabBubble$3(C1D5G c1d5g, String str, Continuation<? super HotSpotMultiTabBubble$showMultiTabBubble$3> continuation) {
        super(2, continuation);
        this.$homeBubbleAbility = c1d5g;
        this.$multiTabBubbleText = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HotSpotMultiTabBubble$showMultiTabBubble$3(this.$homeBubbleAbility, this.$multiTabBubbleText, continuation);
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
            HotSpotMultiTabBubble hotSpotMultiTabBubble = HotSpotMultiTabBubble.LIZ;
            if (!HotSpotMultiTabBubble.LIZIZ(this.$homeBubbleAbility, this.$multiTabBubbleText)) {
                CoroutineScopeKt.cancel$default(HotSpotMultiTabBubble.LIZIZ, null, 1, null);
                EventBusWrapper.unregister(hotSpotMultiTabBubble);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
