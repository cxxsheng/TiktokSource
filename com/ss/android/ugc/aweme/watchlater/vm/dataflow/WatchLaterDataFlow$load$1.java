package com.ss.android.ugc.aweme.watchlater.vm.dataflow;

import com.googlecode.mp4parser.boxes.apple.TrackLoadSettingsAtom;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.watchlater.vm.dataflow.WatchLaterDataFlow", f = "WatchLaterDataFlow.kt", i = {0, 0}, l = {171}, m = TrackLoadSettingsAtom.TYPE, n = {"this", "offset"}, s = {"L$0", "J$0"})
/* loaded from: classes6.dex */
public final class WatchLaterDataFlow$load$1 extends ContinuationImpl {
    public long J$0;
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ WatchLaterDataFlow this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WatchLaterDataFlow$load$1(WatchLaterDataFlow watchLaterDataFlow, Continuation<? super WatchLaterDataFlow$load$1> continuation) {
        super(continuation);
        this.this$0 = watchLaterDataFlow;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.ll1(0L, 0, null, this);
    }
}
