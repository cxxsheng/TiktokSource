package com.ss.android.ugc.aweme.hotspot.xtab.common;

import X.C371301Po;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.hotspot.ab.HotSpotChannelBubbleAB;
import com.ss.android.ugc.aweme.hotspot.data.HotSpotCons;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.hotspot.xtab.common.HotSpotMultiTabBubble$updateBubbleVersion$1", f = "HotSpotMultiTabBubble.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class HotSpotMultiTabBubble$updateBubbleVersion$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;

    public HotSpotMultiTabBubble$updateBubbleVersion$1(Continuation<? super HotSpotMultiTabBubble$updateBubbleVersion$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HotSpotMultiTabBubble$updateBubbleVersion$1(continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int iIntValue;
        Integer numLIZ;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Keva kevaLIZIZ = HotSpotCons.LIZIZ();
            C371301Po c371301Po = (C371301Po) HotSpotChannelBubbleAB.LIZ.getValue();
            if (c371301Po != null && (numLIZ = c371301Po.LIZ()) != null) {
                iIntValue = numLIZ.intValue();
            } else {
                iIntValue = -1;
            }
            kevaLIZIZ.storeInt("hotspot_channel_bubble_ver", iIntValue);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
