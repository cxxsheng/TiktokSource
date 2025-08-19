package com.ss.android.ugc.aweme.hotspot.xtab.common;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.hotspot.xtab.common.HotSpotMultiTabBubble", f = "HotSpotMultiTabBubble.kt", i = {0, 1, 1, 2, 2}, l = {111, 116, 119, 120}, m = "showMultiTabBubble", n = {"homeBubbleAbility", "homeBubbleAbility", "multiTabBubbleText", "homeBubbleAbility", "multiTabBubbleText"}, s = {"L$0", "L$0", "L$1", "L$0", "L$1"})
/* loaded from: classes54.dex */
public final class HotSpotMultiTabBubble$showMultiTabBubble$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ HotSpotMultiTabBubble this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HotSpotMultiTabBubble$showMultiTabBubble$1(HotSpotMultiTabBubble hotSpotMultiTabBubble, Continuation<? super HotSpotMultiTabBubble$showMultiTabBubble$1> continuation) {
        super(continuation);
        this.this$0 = hotSpotMultiTabBubble;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZJ(null, this);
    }
}
