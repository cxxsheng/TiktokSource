package com.ss.android.ugc.aweme.feed.danmaku.ultra.compat;

import X.C0X8Y;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.DanmakuConfig2Config$maxHeightFlow$1", f = "DanmakuConfig2Config.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class DanmakuConfig2Config$maxHeightFlow$1 extends SuspendLambda implements Function4<Float, Float, Integer, Continuation<? super Float>, Object> {
    public final /* synthetic */ int $displayHeight;
    public final /* synthetic */ C0X8Y $this_maxHeightFlow;
    public /* synthetic */ float F$0;
    public /* synthetic */ float F$1;
    public /* synthetic */ int I$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DanmakuConfig2Config$maxHeightFlow$1(C0X8Y c0x8y, int i, Continuation<? super DanmakuConfig2Config$maxHeightFlow$1> continuation) {
        super(4, continuation);
        this.$this_maxHeightFlow = c0x8y;
        this.$displayHeight = i;
    }

    public final Object invoke(float f, float f2, int i, Continuation<? super Float> continuation) {
        DanmakuConfig2Config$maxHeightFlow$1 danmakuConfig2Config$maxHeightFlow$1 = new DanmakuConfig2Config$maxHeightFlow$1(this.$this_maxHeightFlow, this.$displayHeight, continuation);
        danmakuConfig2Config$maxHeightFlow$1.F$0 = f;
        danmakuConfig2Config$maxHeightFlow$1.F$1 = f2;
        danmakuConfig2Config$maxHeightFlow$1.I$0 = i;
        return danmakuConfig2Config$maxHeightFlow$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.jvm.functions.Function4
    public /* bridge */ /* synthetic */ Object invoke(Float f, Float f2, Integer num, Continuation<? super Float> continuation) {
        return invoke(f.floatValue(), f2.floatValue(), num.intValue(), continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            float f = this.F$0;
            float f2 = this.F$1;
            int i = this.I$0;
            if (this.$this_maxHeightFlow.LIZ) {
                return Boxing.boxFloat(f * i);
            }
            if (f2 > 0.0f) {
                return Boxing.boxFloat(this.$displayHeight * f2);
            }
            return Boxing.boxFloat(f);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
