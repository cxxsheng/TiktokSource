package com.ss.android.ugc.aweme.poi.anchor.poi.recommend;

import Y.AConsumerS97S0100000_9;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.poi.anchor.poi.recommend.api.PoiFrameNetApi;
import kotlin.Result;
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
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.poi.anchor.poi.recommend.PoiFrameService$sendPoiFrameResult$2", f = "PoiFrameService.kt", i = {}, l = {180}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class PoiFrameService$sendPoiFrameResult$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super BaseResponse>, Object> {
    public final /* synthetic */ String $creationId;
    public final /* synthetic */ String $zipUri;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public final /* synthetic */ PoiFrameService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiFrameService$sendPoiFrameResult$2(PoiFrameService poiFrameService, String str, String str2, Continuation<? super PoiFrameService$sendPoiFrameResult$2> continuation) {
        super(2, continuation);
        this.this$0 = poiFrameService;
        this.$creationId = str;
        this.$zipUri = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PoiFrameService$sendPoiFrameResult$2(this.this$0, this.$creationId, this.$zipUri, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super BaseResponse> continuation) {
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
            String str2 = this.$zipUri;
            this.L$0 = poiFrameService;
            this.L$1 = str;
            this.L$2 = str2;
            this.label = 1;
            final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this));
            poiFrameService.LIZ = PoiFrameNetApi.LIZIZ(str, str2).subscribe(new AConsumerS97S0100000_9((Function1) new Function1<BaseResponse, Unit>() { // from class: com.ss.android.ugc.aweme.poi.anchor.poi.recommend.PoiFrameService$sendPoiFrameResult$2$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(BaseResponse baseResponse) {
                    BaseResponse baseResponse2 = baseResponse;
                    Continuation<BaseResponse> continuation = safeContinuation;
                    Result.m1866constructorimpl(baseResponse2);
                    continuation.resumeWith(baseResponse2);
                    return Unit.INSTANCE;
                }
            }, 38), new AConsumerS97S0100000_9((Function1) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.poi.anchor.poi.recommend.PoiFrameService$sendPoiFrameResult$2$1$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                    Continuation<BaseResponse> continuation = safeContinuation;
                    Result.m1866constructorimpl(null);
                    continuation.resumeWith(null);
                    return Unit.INSTANCE;
                }
            }, 38));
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
