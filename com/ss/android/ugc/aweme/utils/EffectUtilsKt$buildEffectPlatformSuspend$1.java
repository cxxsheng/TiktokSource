package com.ss.android.ugc.aweme.utils;

import androidx.core.view.MotionEventCompat;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.utils.EffectUtilsKt", f = "EffectUtils.kt", i = {}, l = {MotionEventCompat.AXIS_LTRIGGER}, m = "buildEffectPlatformSuspend", n = {}, s = {})
/* loaded from: classes22.dex */
public final class EffectUtilsKt$buildEffectPlatformSuspend$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;

    public EffectUtilsKt$buildEffectPlatformSuspend$1(Continuation<? super EffectUtilsKt$buildEffectPlatformSuspend$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return EffectUtilsKt.LIZ(null, null, null, this);
    }
}
