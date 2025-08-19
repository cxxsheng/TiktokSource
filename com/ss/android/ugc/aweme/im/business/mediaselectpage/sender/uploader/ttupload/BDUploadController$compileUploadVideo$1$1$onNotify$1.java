package com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.uploader.ttupload;

import X.C0MGV;
import X.InterfaceC21444218pJ;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.uploader.ttupload.BDUploadController$compileUploadVideo$1$1$onNotify$1", f = "BDUploadController.kt", i = {}, l = {676}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class BDUploadController$compileUploadVideo$1$1$onNotify$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ boolean $isNewEncrypt;
    public final /* synthetic */ InterfaceC21444218pJ $readCallback;
    public final /* synthetic */ int $retryCount;
    public final /* synthetic */ long $retryDelay;
    public final /* synthetic */ long $taskId;
    public final /* synthetic */ C0MGV $uploadCallback;
    public int label;
    public final /* synthetic */ BDUploadController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BDUploadController$compileUploadVideo$1$1$onNotify$1(long j, C0MGV c0mgv, BDUploadController bDUploadController, long j2, boolean z, InterfaceC21444218pJ interfaceC21444218pJ, int i, Continuation<? super BDUploadController$compileUploadVideo$1$1$onNotify$1> continuation) {
        super(2, continuation);
        this.$retryDelay = j;
        this.$uploadCallback = c0mgv;
        this.this$0 = bDUploadController;
        this.$taskId = j2;
        this.$isNewEncrypt = z;
        this.$readCallback = interfaceC21444218pJ;
        this.$retryCount = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BDUploadController$compileUploadVideo$1$1$onNotify$1(this.$retryDelay, this.$uploadCallback, this.this$0, this.$taskId, this.$isNewEncrypt, this.$readCallback, this.$retryCount, continuation);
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
            long j = this.$retryDelay;
            this.label = 1;
            if (DelayKt.delay(j, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        C0MGV c0mgv = this.$uploadCallback;
        if (c0mgv != null) {
            c0mgv.LIZ();
        }
        this.this$0.LIZ(this.$taskId, true, this.$isNewEncrypt, this.$readCallback, this.$uploadCallback, this.$retryCount + 1);
        return Unit.INSTANCE;
    }
}
