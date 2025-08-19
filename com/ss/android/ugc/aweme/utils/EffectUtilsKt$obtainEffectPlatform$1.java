package com.ss.android.ugc.aweme.utils;

import androidx.core.view.MotionEventCompat;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.utils.EffectUtilsKt", f = "EffectUtils.kt", i = {0, 0}, l = {MotionEventCompat.AXIS_GENERIC_12, MotionEventCompat.AXIS_GENERIC_5}, m = "obtainEffectPlatform", n = {"context", "setParams"}, s = {"L$0", "L$1"})
/* loaded from: classes22.dex */
public final class EffectUtilsKt$obtainEffectPlatform$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;

    public EffectUtilsKt$obtainEffectPlatform$1(Continuation<? super EffectUtilsKt$obtainEffectPlatform$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return EffectUtilsKt.LIZIZ(null, null, this);
    }
}
