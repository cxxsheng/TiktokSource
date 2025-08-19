package com.bytedance.ies.ugc.aweme.evil.pipeline.task;

import androidx.core.view.MotionEventCompat;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.evil.pipeline.task.CreateCradTaskKt", f = "createCradTask.kt", i = {0, 0, 0}, l = {MotionEventCompat.AXIS_BRAKE}, m = "createCardTask", n = {"loadContext", "card", "startTimestamps"}, s = {"L$0", "L$1", "J$0"})
/* loaded from: classes32.dex */
public final class CreateCradTaskKt$createCardTask$1 extends ContinuationImpl {
    public long J$0;
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;

    public CreateCradTaskKt$createCardTask$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return CreateCradTaskKt.LIZ(null, null, null, null, this);
    }
}
