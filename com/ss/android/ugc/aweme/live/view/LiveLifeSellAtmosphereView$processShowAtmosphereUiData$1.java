package com.ss.android.ugc.aweme.live.view;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.live.view.LiveLifeSellAtmosphereView", f = "LiveLifeSellAtmosphereView.kt", i = {0, 1, 2, 3}, l = {235, 242, 248, 254, 258}, m = "processShowAtmosphereUiData", n = {"this", "this", "this", "this"}, s = {"L$0", "L$0", "L$0", "L$0"})
/* loaded from: classes6.dex */
public final class LiveLifeSellAtmosphereView$processShowAtmosphereUiData$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ LiveLifeSellAtmosphereView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveLifeSellAtmosphereView$processShowAtmosphereUiData$1(LiveLifeSellAtmosphereView liveLifeSellAtmosphereView, Continuation<? super LiveLifeSellAtmosphereView$processShowAtmosphereUiData$1> continuation) {
        super(continuation);
        this.this$0 = liveLifeSellAtmosphereView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJFF(null, this);
    }
}
