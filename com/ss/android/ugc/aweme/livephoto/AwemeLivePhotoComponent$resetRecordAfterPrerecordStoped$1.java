package com.ss.android.ugc.aweme.livephoto;

import X.C705360Ret;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.livephoto.AwemeLivePhotoComponent$resetRecordAfterPrerecordStoped$1", f = "AwemeLivePhotoComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class AwemeLivePhotoComponent$resetRecordAfterPrerecordStoped$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ long $currentIndex;
    public int label;
    public final /* synthetic */ AwemeLivePhotoComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AwemeLivePhotoComponent$resetRecordAfterPrerecordStoped$1(AwemeLivePhotoComponent awemeLivePhotoComponent, long j, Continuation<? super AwemeLivePhotoComponent$resetRecordAfterPrerecordStoped$1> continuation) {
        super(2, continuation);
        this.this$0 = awemeLivePhotoComponent;
        this.$currentIndex = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AwemeLivePhotoComponent$resetRecordAfterPrerecordStoped$1(this.this$0, this.$currentIndex, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            this.this$0.F.setOpen(false);
            AwemeLivePhotoComponent awemeLivePhotoComponent = this.this$0;
            String str = awemeLivePhotoComponent.N;
            if (str != null) {
                awemeLivePhotoComponent.getShortVideoContext().getEditReportModel().setContentType(str);
                awemeLivePhotoComponent.N = null;
            }
            ((C705360Ret) this.this$0.getCameraApiComponent().Ep()).LJIIZILJ.clearAllFramesAndFiles();
            this.this$0.T.setValue(Boxing.boxLong(this.$currentIndex));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
