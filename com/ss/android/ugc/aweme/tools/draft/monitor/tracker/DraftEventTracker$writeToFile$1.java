package com.ss.android.ugc.aweme.tools.draft.monitor.tracker;

import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.draft.monitor.tracker.DraftEventTracker", f = "DraftEventTracker.kt", i = {0, 0}, l = {102}, m = "writeToFile", n = {MiPushMessage.KEY_CONTENT, "$this$withLock_u24default$iv"}, s = {"L$0", "L$1"})
/* loaded from: classes54.dex */
public final class DraftEventTracker$writeToFile$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ DraftEventTracker this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DraftEventTracker$writeToFile$1(DraftEventTracker draftEventTracker, Continuation<? super DraftEventTracker$writeToFile$1> continuation) {
        super(continuation);
        this.this$0 = draftEventTracker;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZIZ(null, this);
    }
}
