package com.bytedance.ies.ugc.aweme.classroom.course.video.resolution;

import X.C842320WuJ;
import com.bytedance.classroom.hostapi.dependency.video.IEPVideoResolution;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.course.video.resolution.ResolutionPresenter$observer$1$2", f = "ResolutionPresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes13.dex */
public final class ResolutionPresenter$observer$1$2 extends SuspendLambda implements Function2<IEPVideoResolution, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ C842320WuJ this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ResolutionPresenter$observer$1$2(C842320WuJ c842320WuJ, Continuation<? super ResolutionPresenter$observer$1$2> continuation) {
        super(2, continuation);
        this.this$0 = c842320WuJ;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ResolutionPresenter$observer$1$2 resolutionPresenter$observer$1$2 = new ResolutionPresenter$observer$1$2(this.this$0, continuation);
        resolutionPresenter$observer$1$2.L$0 = obj;
        return resolutionPresenter$observer$1$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(IEPVideoResolution iEPVideoResolution, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(iEPVideoResolution, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            this.this$0.v0().setText(ResolutionUtil.LIZIZ((IEPVideoResolution) this.L$0));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
