package com.bytedance.creationkit.domainservice.extractor;

import X.C1874860ymP;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.creationkit.domainservice.model.ILAImageBuffer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.Result;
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

@DebugMetadata(c = "com.bytedance.creationkit.domainservice.extractor.SingleFrameFeatureExtractor$extract$2", f = "SingleFrameFeatureExtractor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes32.dex */
public final class SingleFrameFeatureExtractor$extract$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ ILAImageBuffer $decodedImageBuffer;
    public int label;
    public final /* synthetic */ SingleFrameFeatureExtractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleFrameFeatureExtractor$extract$2(SingleFrameFeatureExtractor singleFrameFeatureExtractor, ILAImageBuffer iLAImageBuffer, Continuation<? super SingleFrameFeatureExtractor$extract$2> continuation) {
        super(2, continuation);
        this.this$0 = singleFrameFeatureExtractor;
        this.$decodedImageBuffer = iLAImageBuffer;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SingleFrameFeatureExtractor$extract$2(this.this$0, this.$decodedImageBuffer, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objCreateFailure;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            try {
                this.this$0.LIZIZ(this.$decodedImageBuffer);
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.cre8.dom1.ext10.SingleFrameFeatureExtractor$extract$2", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            ILAImageBuffer iLAImageBuffer = this.$decodedImageBuffer;
            SingleFrameFeatureExtractor singleFrameFeatureExtractor = this.this$0;
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                C1874860ymP.LIZIZ("SingleFrameFeature", Intrinsics.stringPlus("extractILAFeature catching error:", ExceptionsKt__ExceptionsKt.stackTraceToString(thM1869exceptionOrNullimpl)));
                if (iLAImageBuffer.isLastFrame()) {
                    singleFrameFeatureExtractor.LIZLLL().countDown();
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
