package com.ss.android.ugc.aweme.juggle.service;

import X.C1678440tfb;
import X.C2304261F1h;
import android.graphics.Bitmap;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.juggle.service.SmartColorService$getColor$feature$1", f = "SmartColorService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class SmartColorService$getColor$feature$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Bitmap>, Object> {
    public final /* synthetic */ C1678440tfb $decider;
    public final /* synthetic */ String $key;
    public final /* synthetic */ List<?> $source;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SmartColorService$getColor$feature$1(C1678440tfb c1678440tfb, String str, List<?> list, Continuation<? super SmartColorService$getColor$feature$1> continuation) {
        super(2, continuation);
        this.$decider = c1678440tfb;
        this.$key = str;
        this.$source = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SmartColorService$getColor$feature$1(this.$decider, this.$key, this.$source, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Bitmap> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C1678440tfb c1678440tfb = this.$decider;
            String key = this.$key;
            List<?> source = this.$source;
            c1678440tfb.getClass();
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(source, "source");
            return C2304261F1h.LIZ(6, key, source, false);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
