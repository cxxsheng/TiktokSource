package com.ss.android.ugc.aweme.feed.danmaku.ultra.compat;

import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.DanmakuMaskCompat$usefulDataFlow$1", f = "DanmakuMaskCompat.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class DanmakuMaskCompat$usefulDataFlow$1 extends SuspendLambda implements Function3<BarrageMaskData, Boolean, Continuation<? super BarrageMaskData>, Object> {
    public /* synthetic */ Object L$0;
    public /* synthetic */ boolean Z$0;
    public int label;

    public DanmakuMaskCompat$usefulDataFlow$1(Continuation<? super DanmakuMaskCompat$usefulDataFlow$1> continuation) {
        super(3, continuation);
    }

    public final Object invoke(BarrageMaskData barrageMaskData, boolean z, Continuation<? super BarrageMaskData> continuation) {
        DanmakuMaskCompat$usefulDataFlow$1 danmakuMaskCompat$usefulDataFlow$1 = new DanmakuMaskCompat$usefulDataFlow$1(continuation);
        danmakuMaskCompat$usefulDataFlow$1.L$0 = barrageMaskData;
        danmakuMaskCompat$usefulDataFlow$1.Z$0 = z;
        return danmakuMaskCompat$usefulDataFlow$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(BarrageMaskData barrageMaskData, Boolean bool, Continuation<? super BarrageMaskData> continuation) {
        return invoke(barrageMaskData, bool.booleanValue(), continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Object obj2 = this.L$0;
            if (!this.Z$0) {
                return null;
            }
            return obj2;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
