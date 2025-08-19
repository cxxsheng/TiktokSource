package com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate.tasks;

import androidx.core.view.MotionEventCompat;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate.tasks.ThemeVideoExitTask", f = "ThemeVideoExitTask.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_2}, m = "run-IoAF18A", n = {}, s = {})
/* loaded from: classes5.dex */
public final class ThemeVideoExitTask$run$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ ThemeVideoExitTask this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ThemeVideoExitTask$run$1(ThemeVideoExitTask themeVideoExitTask, Continuation<? super ThemeVideoExitTask$run$1> continuation) {
        super(continuation);
        this.this$0 = themeVideoExitTask;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objLIZ = this.this$0.LIZ(this);
        return objLIZ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objLIZ : Result.m1865boximpl(objLIZ);
    }
}
