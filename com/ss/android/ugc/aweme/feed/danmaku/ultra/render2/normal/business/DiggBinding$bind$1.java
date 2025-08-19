package com.ss.android.ugc.aweme.feed.danmaku.ultra.render2.normal.business;

import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.danmaku.ultra.render2.normal.business.DiggBinding$bind$1", f = "DiggBinding.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class DiggBinding$bind$1 extends SuspendLambda implements Function3<Boolean, String, Continuation<? super Pair<? extends Boolean, ? extends String>>, Object> {
    public /* synthetic */ Object L$0;
    public /* synthetic */ boolean Z$0;
    public int label;

    public DiggBinding$bind$1(Continuation<? super DiggBinding$bind$1> continuation) {
        super(3, continuation);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Boolean bool, String str, Continuation<? super Pair<? extends Boolean, ? extends String>> continuation) {
        return invoke(bool.booleanValue(), str, (Continuation<? super Pair<Boolean, String>>) continuation);
    }

    public final Object invoke(boolean z, String str, Continuation<? super Pair<Boolean, String>> continuation) {
        DiggBinding$bind$1 diggBinding$bind$1 = new DiggBinding$bind$1(continuation);
        diggBinding$bind$1.Z$0 = z;
        diggBinding$bind$1.L$0 = str;
        return diggBinding$bind$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            boolean z = this.Z$0;
            return TuplesKt.to(Boxing.boxBoolean(z), this.L$0);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
