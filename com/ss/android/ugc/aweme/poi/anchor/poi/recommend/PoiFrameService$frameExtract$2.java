package com.ss.android.ugc.aweme.poi.anchor.poi.recommend;

import com.ss.android.ugc.aweme.frame_extract.model.FrameExtractParams;
import com.ss.android.ugc.aweme.frame_extract.model.MediaExtractResult;
import com.ss.android.ugc.aweme.poi.IFrameExtractTool;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.poi.anchor.poi.recommend.PoiFrameService$frameExtract$2", f = "PoiFrameService.kt", i = {}, l = {192, 192}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class PoiFrameService$frameExtract$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super MediaExtractResult>, Object> {
    public final /* synthetic */ FrameExtractParams $frameExtractParams;
    public int label;
    public final /* synthetic */ PoiFrameService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiFrameService$frameExtract$2(PoiFrameService poiFrameService, FrameExtractParams frameExtractParams, Continuation<? super PoiFrameService$frameExtract$2> continuation) {
        super(2, continuation);
        this.this$0 = poiFrameService;
        this.$frameExtractParams = frameExtractParams;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PoiFrameService$frameExtract$2(this.this$0, this.$frameExtractParams, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super MediaExtractResult> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            PoiFrameService poiFrameService = this.this$0;
            this.label = 1;
            obj = poiFrameService.LIZJ(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        IFrameExtractTool iFrameExtractTool = (IFrameExtractTool) obj;
        if (iFrameExtractTool != null) {
            FrameExtractParams frameExtractParams = this.$frameExtractParams;
            this.label = 2;
            obj = iFrameExtractTool.extract(frameExtractParams, this);
            if (obj != coroutine_suspended) {
                return obj;
            }
            return coroutine_suspended;
        }
        return null;
    }
}
