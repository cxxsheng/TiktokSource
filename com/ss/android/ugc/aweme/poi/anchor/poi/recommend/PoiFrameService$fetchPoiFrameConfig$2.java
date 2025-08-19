package com.ss.android.ugc.aweme.poi.anchor.poi.recommend;

import X.C20979083q;
import X.C415120G9j;
import Y.AConsumerS97S0100000_9;
import com.ss.android.ugc.aweme.poi.anchor.poi.recommend.api.PoiFrameNetApi;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.poi.anchor.poi.recommend.PoiFrameService$fetchPoiFrameConfig$2", f = "PoiFrameService.kt", i = {}, l = {168}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class PoiFrameService$fetchPoiFrameConfig$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C20979083q>, Object> {
    public final /* synthetic */ String $creationId;
    public Object L$0;
    public Object L$1;
    public int label;
    public final /* synthetic */ PoiFrameService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiFrameService$fetchPoiFrameConfig$2(PoiFrameService poiFrameService, String str, Continuation<? super PoiFrameService$fetchPoiFrameConfig$2> continuation) {
        super(2, continuation);
        this.this$0 = poiFrameService;
        this.$creationId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PoiFrameService$fetchPoiFrameConfig$2(this.this$0, this.$creationId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C20979083q> continuation) {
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
            PoiFrameService poiFrameService = this.this$0;
            String str = this.$creationId;
            this.L$0 = poiFrameService;
            this.L$1 = str;
            this.label = 1;
            SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this));
            poiFrameService.LIZ = PoiFrameNetApi.LIZ(str).subscribe(new AConsumerS97S0100000_9((Function1) new ALambdaS893S0100000_9(safeContinuation, (Continuation<? super C415120G9j>) 264), 38), new AConsumerS97S0100000_9((Function1) new ALambdaS893S0100000_9(safeContinuation, (Continuation<? super C415120G9j>) 265), 38));
            obj = safeContinuation.getOrThrow();
            if (obj == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(this);
            }
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
