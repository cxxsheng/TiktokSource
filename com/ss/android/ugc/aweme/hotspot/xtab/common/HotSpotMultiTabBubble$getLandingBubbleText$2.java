package com.ss.android.ugc.aweme.hotspot.xtab.common;

import X.C371301Po;
import com.ss.android.ugc.aweme.hotspot.ab.HotSpotChannelBubbleAB;
import com.ss.android.ugc.aweme.hotspot.data.HotSpotCons;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.hotspot.xtab.common.HotSpotMultiTabBubble$getLandingBubbleText$2", f = "HotSpotMultiTabBubble.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class HotSpotMultiTabBubble$getLandingBubbleText$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
    public int label;

    public HotSpotMultiTabBubble$getLandingBubbleText$2(Continuation<? super HotSpotMultiTabBubble$getLandingBubbleText$2> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HotSpotMultiTabBubble$getLandingBubbleText$2(continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C371301Po c371301Po;
        String strLIZIZ;
        C371301Po c371301Po2;
        Integer numLIZ;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Lazy lazy = HotSpotChannelBubbleAB.LIZ;
            if (lazy.getValue() == null || (c371301Po = (C371301Po) lazy.getValue()) == null || (strLIZIZ = c371301Po.LIZIZ()) == null || strLIZIZ.length() == 0 || (c371301Po2 = (C371301Po) lazy.getValue()) == null || (numLIZ = c371301Po2.LIZ()) == null) {
                return null;
            }
            if (HotSpotCons.LIZIZ().getInt("hotspot_channel_bubble_ver", -1) == numLIZ.intValue()) {
                return null;
            }
            return strLIZIZ;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
