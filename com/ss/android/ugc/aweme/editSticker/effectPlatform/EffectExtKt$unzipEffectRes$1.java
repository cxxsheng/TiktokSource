package com.ss.android.ugc.aweme.editSticker.effectPlatform;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.editSticker.effectPlatform.EffectExtKt", f = "EffectExt.kt", i = {0}, l = {79, 82}, m = "unzipEffectRes", n = {"$this$unzipEffectRes"}, s = {"L$0"})
/* loaded from: classes2.dex */
public final class EffectExtKt$unzipEffectRes$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;

    public EffectExtKt$unzipEffectRes$1(Continuation<? super EffectExtKt$unzipEffectRes$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return EffectExtKt.LIZJ(null, this);
    }
}
