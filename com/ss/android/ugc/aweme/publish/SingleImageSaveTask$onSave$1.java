package com.ss.android.ugc.aweme.publish;

import androidx.core.view.MotionEventCompat;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.publish.SingleImageSaveTask", f = "SingleImageSaveTask.kt", i = {0, 0}, l = {MotionEventCompat.AXIS_LTRIGGER, 20}, m = "onSave", n = {"this", "model"}, s = {"L$0", "L$1"})
/* loaded from: classes5.dex */
public final class SingleImageSaveTask$onSave$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ SingleImageSaveTask this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleImageSaveTask$onSave$1(SingleImageSaveTask singleImageSaveTask, Continuation<? super SingleImageSaveTask$onSave$1> continuation) {
        super(continuation);
        this.this$0 = singleImageSaveTask;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJIIZILJ(null, this);
    }
}
