package com.bytedance.locallife.tempo2.pipeline;

import X.C1869320ydT;
import X.C1869350ydW;
import X.C1869750yeA;
import X.C1870220yev;
import android.os.SystemClock;
import com.bytedance.locallife.tempo2.pipeline.task.LoadResourceTaskKt;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.locallife.tempo2.pipeline.DefaultPipeLineController$preloadTemplate$1", f = "DefaultPipeLineController.kt", i = {}, l = {588}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes32.dex */
public final class DefaultPipeLineController$preloadTemplate$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ long $beforePreloadTimeStamps;
    public final /* synthetic */ C1869320ydT $loadConfig;
    public final /* synthetic */ String $templateUrl;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultPipeLineController$preloadTemplate$1(C1869320ydT c1869320ydT, String str, long j, Continuation<? super DefaultPipeLineController$preloadTemplate$1> continuation) {
        super(2, continuation);
        this.$loadConfig = c1869320ydT;
        this.$templateUrl = str;
        this.$beforePreloadTimeStamps = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DefaultPipeLineController$preloadTemplate$1(this.$loadConfig, this.$templateUrl, this.$beforePreloadTimeStamps, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            C1869750yeA c1869750yeA = new C1869750yeA(this.$loadConfig);
            String str = this.$templateUrl;
            this.label = 1;
            obj = LoadResourceTaskKt.LIZ(c1869750yeA, str, null, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        C1870220yev.LJ();
        C1869350ydW c1869350ydW = C1869350ydW.LIZ;
        Pair[] pairArr = new Pair[3];
        boolean z = false;
        pairArr[0] = TuplesKt.to("totalDuration", String.valueOf(jElapsedRealtime - this.$beforePreloadTimeStamps));
        if (obj != null) {
            z = true;
        }
        pairArr[1] = TuplesKt.to("isSuccess", String.valueOf(z));
        pairArr[2] = TuplesKt.to("url", this.$templateUrl);
        c1869350ydW.LIZ("tempo2_preload_template_performance", MapsKt__MapsKt.mapOf(pairArr));
        return Unit.INSTANCE;
    }
}
