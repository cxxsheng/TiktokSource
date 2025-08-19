package com.ss.android.ugc.aweme.feed.danmaku.ultra.compat;

import X.C0X8Y;
import com.ss.android.ugc.aweme.feed.danmaku.ab.DanmakuPublishShowOptAB;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.DanmakuConfig2Config$specialLineHeightFlow$1", f = "DanmakuConfig2Config.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class DanmakuConfig2Config$specialLineHeightFlow$1 extends SuspendLambda implements Function3<Float, Float, Continuation<? super Float>, Object> {
    public final /* synthetic */ C0X8Y $this_specialLineHeightFlow;
    public /* synthetic */ float F$0;
    public /* synthetic */ float F$1;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DanmakuConfig2Config$specialLineHeightFlow$1(C0X8Y c0x8y, Continuation<? super DanmakuConfig2Config$specialLineHeightFlow$1> continuation) {
        super(3, continuation);
        this.$this_specialLineHeightFlow = c0x8y;
    }

    public final Object invoke(float f, float f2, Continuation<? super Float> continuation) {
        DanmakuConfig2Config$specialLineHeightFlow$1 danmakuConfig2Config$specialLineHeightFlow$1 = new DanmakuConfig2Config$specialLineHeightFlow$1(this.$this_specialLineHeightFlow, continuation);
        danmakuConfig2Config$specialLineHeightFlow$1.F$0 = f;
        danmakuConfig2Config$specialLineHeightFlow$1.F$1 = f2;
        return danmakuConfig2Config$specialLineHeightFlow$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Float f, Float f2, Continuation<? super Float> continuation) {
        return invoke(f.floatValue(), f2.floatValue(), continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            float f = this.F$0;
            float f2 = this.F$1;
            if (DanmakuPublishShowOptAB.LIZ()) {
                if (this.$this_specialLineHeightFlow.LIZ) {
                    return Boxing.boxFloat(f);
                }
                if (f2 < 1.0f) {
                    return Boxing.boxFloat(f);
                }
            }
            return Boxing.boxFloat(0.0f);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
