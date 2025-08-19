package com.ss.android.ugc.aweme.tools.draft.security.fragment;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.draft.security.fragment.UtilsKt", f = "Utils.kt", i = {0, 0, 0, 0}, l = {20}, m = "loopRun", n = {"action", "maxLoopCount", "waitTime", "loopCount"}, s = {"L$0", "I$0", "J$0", "I$1"})
/* loaded from: classes43.dex */
public final class UtilsKt$loopRun$1 extends ContinuationImpl {
    public int I$0;
    public int I$1;
    public long J$0;
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;

    public UtilsKt$loopRun$1(Continuation<? super UtilsKt$loopRun$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return UtilsKt.LIZ(0, 0L, null, this);
    }
}
