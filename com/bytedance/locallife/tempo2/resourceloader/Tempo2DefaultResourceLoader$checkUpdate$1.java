package com.bytedance.locallife.tempo2.resourceloader;

import X.C1533570ptw;
import X.C1533610pu0;
import android.util.LruCache;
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

@DebugMetadata(c = "com.bytedance.locallife.tempo2.resourceloader.Tempo2DefaultResourceLoader$checkUpdate$1", f = "Tempo2DefaultResourceLoader.kt", i = {}, l = {116}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes26.dex */
public final class Tempo2DefaultResourceLoader$checkUpdate$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C1533610pu0 $geckoInfo;
    public Object L$0;
    public Object L$1;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Tempo2DefaultResourceLoader$checkUpdate$1(C1533610pu0 c1533610pu0, Continuation<? super Tempo2DefaultResourceLoader$checkUpdate$1> continuation) {
        super(2, continuation);
        this.$geckoInfo = c1533610pu0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new Tempo2DefaultResourceLoader$checkUpdate$1(this.$geckoInfo, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        LruCache lruCache;
        Object geckoUrl;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                geckoUrl = this.L$1;
                lruCache = (LruCache) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            lruCache = Tempo2DefaultResourceLoader.LIZIZ;
            C1533610pu0 c1533610pu0 = this.$geckoInfo;
            geckoUrl = c1533610pu0.LIZ;
            Tempo2DefaultResourceLoader tempo2DefaultResourceLoader = Tempo2DefaultResourceLoader.LIZ;
            this.L$0 = lruCache;
            this.L$1 = geckoUrl;
            this.label = 1;
            tempo2DefaultResourceLoader.getClass();
            obj = Tempo2DefaultResourceLoader.LJ(c1533610pu0, null, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        C1533570ptw loadResult = (C1533570ptw) obj;
        lruCache.getClass();
        Intrinsics.checkNotNullParameter(geckoUrl, "geckoUrl");
        Intrinsics.checkNotNullParameter(loadResult, "loadResult");
        if (loadResult.LIZIZ && loadResult.LIZ != null) {
            lruCache.put(geckoUrl, loadResult);
        }
        return Unit.INSTANCE;
    }
}
