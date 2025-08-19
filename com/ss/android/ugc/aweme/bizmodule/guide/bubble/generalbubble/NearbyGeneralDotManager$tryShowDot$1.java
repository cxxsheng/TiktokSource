package com.ss.android.ugc.aweme.bizmodule.guide.bubble.generalbubble;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.bizmodule.guide.bubble.generalbubble.NearbyGeneralDotManager", f = "NearbyGeneralDotManager.kt", i = {0, 0, 0, 0, 0, 0}, l = {119}, m = "tryShowDot", n = {"this", "canTriggerBubble", "pageType", "dotInfo", "mNearbyBubbleStruct", "isReboot"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "Z$0"})
/* loaded from: classes17.dex */
public final class NearbyGeneralDotManager$tryShowDot$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public boolean Z$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ NearbyGeneralDotManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NearbyGeneralDotManager$tryShowDot$1(NearbyGeneralDotManager nearbyGeneralDotManager, Continuation<? super NearbyGeneralDotManager$tryShowDot$1> continuation) {
        super(continuation);
        this.this$0 = nearbyGeneralDotManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJFF(null, false, null, this);
    }
}
