package com.bytedance.ies.ugc.aweme.tempo.impl;

import X.C1528710pm6;
import X.C1528720pm7;
import X.C1528730pm8;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.tempo.impl.PoiEvilResLoaderNew$checkUpdate$1", f = "PoiEvilResLoaderNew.kt", i = {}, l = {192}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes26.dex */
public final class PoiEvilResLoaderNew$checkUpdate$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C1528730pm8 $geckoInfo;
    public Object L$0;
    public Object L$1;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiEvilResLoaderNew$checkUpdate$1(C1528730pm8 c1528730pm8, Continuation<? super PoiEvilResLoaderNew$checkUpdate$1> continuation) {
        super(2, continuation);
        this.$geckoInfo = c1528730pm8;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PoiEvilResLoaderNew$checkUpdate$1(this.$geckoInfo, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C1528720pm7 c1528720pm7;
        String str;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                str = (String) this.L$1;
                c1528720pm7 = (C1528720pm7) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            c1528720pm7 = PoiEvilResLoaderNew.LIZIZ;
            C1528730pm8 c1528730pm8 = this.$geckoInfo;
            str = c1528730pm8.LIZ;
            PoiEvilResLoaderNew poiEvilResLoaderNew = PoiEvilResLoaderNew.LIZ;
            this.L$0 = c1528720pm7;
            this.L$1 = str;
            this.label = 1;
            obj = poiEvilResLoaderNew.LJ(c1528730pm8, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        c1528720pm7.LIZ(str, (C1528710pm6) obj);
        return Unit.INSTANCE;
    }
}
