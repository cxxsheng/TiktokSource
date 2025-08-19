package com.bytedance.locallife.host.poi.view.nearby;

import X.C969100bDV;
import X.C973450bKW;
import X.C975310bNW;
import X.C977030bQI;
import X.C977170bQW;
import X.C977190bQY;
import androidx.lifecycle.Lifecycle;
import com.bytedance.locallife.aweme.groupon.guesslike.data.GuessLikeDitoResponse;
import com.bytedance.locallife.aweme.groupon.guesslike.perf.GuessLikePerfManager;
import com.bytedance.locallife.aweme.groupon.guesslike.perf.exp.LifeMallPreloadCoverExp;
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

@DebugMetadata(c = "com.bytedance.locallife.host.poi.view.nearby.LifeFeedSaasDitoModel$doPerf$1", f = "LifeFeedSaas.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes17.dex */
public final class LifeFeedSaasDitoModel$doPerf$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ LifeFeedSaasDitoModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LifeFeedSaasDitoModel$doPerf$1(LifeFeedSaasDitoModel lifeFeedSaasDitoModel, Continuation<? super LifeFeedSaasDitoModel$doPerf$1> continuation) {
        super(2, continuation);
        this.this$0 = lifeFeedSaasDitoModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LifeFeedSaasDitoModel$doPerf$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String strLIZJ;
        LifeMallPreloadCoverExp lifeMallPreloadCoverExpLIZ;
        String strLIZJ2;
        C977170bQW c977170bQWLIZLLL;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            GuessLikeDitoResponse guessLikeDitoResponse = this.this$0.LJIIL;
            if (guessLikeDitoResponse != null) {
                LifeFeedSaasDitoModel lifeFeedSaasDitoModel = this.this$0;
                GuessLikePerfManager guessLikePerfManager = GuessLikePerfManager.LIZ;
                Lifecycle lifecycle = lifeFeedSaasDitoModel.LIZ.a.getLifecycle();
                Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
                C977030bQI c977030bQILIZJ = lifeFeedSaasDitoModel.LIZJ();
                String str = "";
                if (c977030bQILIZJ == null || (strLIZJ = c977030bQILIZJ.LIZJ()) == null) {
                    strLIZJ = "";
                }
                C977190bQY c977190bQYLIZ = guessLikePerfManager.LIZ(lifecycle, strLIZJ);
                if (c977190bQYLIZ != null && (c977170bQWLIZLLL = c977190bQYLIZ.LIZLLL()) != null) {
                    c977170bQWLIZLLL.LJ(C975310bNW.LIZIZ(guessLikeDitoResponse.getDitoPage()));
                }
                C977030bQI c977030bQILIZJ2 = lifeFeedSaasDitoModel.LIZJ();
                if (c977030bQILIZJ2 != null && (strLIZJ2 = c977030bQILIZJ2.LIZJ()) != null) {
                    str = strLIZJ2;
                }
                C969100bDV<LifeMallPreloadCoverExp> c969100bDV = LifeMallPreloadCoverExp.LIZJ;
                LifeMallPreloadCoverExp lifeMallPreloadCoverExpLIZ2 = C973450bKW.LIZ(str);
                if (lifeMallPreloadCoverExpLIZ2 != null && lifeMallPreloadCoverExpLIZ2.LIZ() && (lifeMallPreloadCoverExpLIZ = C973450bKW.LIZ(str)) != null) {
                    lifeMallPreloadCoverExpLIZ.LIZJ(guessLikeDitoResponse.getDitoPage(), false, false);
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
