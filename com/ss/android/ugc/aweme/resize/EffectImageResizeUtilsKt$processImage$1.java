package com.ss.android.ugc.aweme.resize;

import androidx.core.view.MotionEventCompat;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.resize.EffectImageResizeUtilsKt", f = "EffectImageResizeUtils.kt", i = {0, 0}, l = {MotionEventCompat.AXIS_BRAKE}, m = "processImage", n = {"originalPath", "newPath"}, s = {"L$0", "L$1"})
/* loaded from: classes54.dex */
public final class EffectImageResizeUtilsKt$processImage$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;

    public EffectImageResizeUtilsKt$processImage$1(Continuation<? super EffectImageResizeUtilsKt$processImage$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return EffectImageResizeUtilsKt.LIZLLL(null, null, null, null, this);
    }
}
