package com.ss.android.ugc.aweme.live.view;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.live.view.LiveLifeSellAtmosphereView", f = "LiveLifeSellAtmosphereView.kt", i = {0, 0, 2, 2, 4, 4}, l = {327, 328, 339, 343, 349, 353}, m = "doUpdateAnimation", n = {"this", "atmosphereUiData", "this", "atmosphereUiData", "this", "atmosphereUiData"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1"})
/* loaded from: classes47.dex */
public final class LiveLifeSellAtmosphereView$doUpdateAnimation$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ LiveLifeSellAtmosphereView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveLifeSellAtmosphereView$doUpdateAnimation$1(LiveLifeSellAtmosphereView liveLifeSellAtmosphereView, Continuation<? super LiveLifeSellAtmosphereView$doUpdateAnimation$1> continuation) {
        super(continuation);
        this.this$0 = liveLifeSellAtmosphereView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJ(null, null, this);
    }
}
