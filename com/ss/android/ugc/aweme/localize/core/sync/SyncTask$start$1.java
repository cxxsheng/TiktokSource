package com.ss.android.ugc.aweme.localize.core.sync;

import androidx.core.view.MotionEventCompat;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.localize.core.sync.SyncTask", f = "SyncTask.kt", i = {0, 0, 1, 1}, l = {26, MotionEventCompat.AXIS_GENERIC_14}, m = "start", n = {"this", "startTime", "this", "startTime"}, s = {"L$0", "J$0", "L$0", "J$0"})
/* loaded from: classes54.dex */
public final class SyncTask$start$1 extends ContinuationImpl {
    public long J$0;
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ SyncTask this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SyncTask$start$1(SyncTask syncTask, Continuation<? super SyncTask$start$1> continuation) {
        super(continuation);
        this.this$0 = syncTask;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(this);
    }
}
