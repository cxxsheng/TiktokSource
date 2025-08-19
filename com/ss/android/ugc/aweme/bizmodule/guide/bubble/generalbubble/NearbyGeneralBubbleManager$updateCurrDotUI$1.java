package com.ss.android.ugc.aweme.bizmodule.guide.bubble.generalbubble;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.bizmodule.guide.bubble.generalbubble.NearbyGeneralBubbleManager", f = "NearbyGeneralBubbleManager.kt", i = {0}, l = {284}, m = "updateCurrDotUI", n = {"updateBubble"}, s = {"L$0"})
/* loaded from: classes17.dex */
public final class NearbyGeneralBubbleManager$updateCurrDotUI$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ NearbyGeneralBubbleManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NearbyGeneralBubbleManager$updateCurrDotUI$1(NearbyGeneralBubbleManager nearbyGeneralBubbleManager, Continuation<? super NearbyGeneralBubbleManager$updateCurrDotUI$1> continuation) {
        super(continuation);
        this.this$0 = nearbyGeneralBubbleManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJJ(null, null, null, this);
    }
}
