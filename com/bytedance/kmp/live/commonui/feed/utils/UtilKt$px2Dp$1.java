package com.bytedance.kmp.live.commonui.feed.utils;

import androidx.core.view.MotionEventCompat;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.kmp.live.commonui.feed.utils.UtilKt", f = "Util.kt", i = {0}, l = {MotionEventCompat.AXIS_LTRIGGER}, m = "px2Dp", n = {"ret"}, s = {"L$0"})
/* loaded from: classes54.dex */
public final class UtilKt$px2Dp$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;

    public UtilKt$px2Dp$1(Continuation<? super UtilKt$px2Dp$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return UtilKt.LIZIZ(0, this);
    }
}
