package com.ss.android.ugc.aweme.comment.keyboard.refactor.images;

import X.AbstractC1058070dX0;
import X.C1057430dVy;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

@DebugMetadata(c = "com.ss.android.ugc.aweme.comment.keyboard.refactor.images.MultipleImagesPreviewModule$initView$6", f = "MultipleImagesPreviewModule.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes14.dex */
public final class MultipleImagesPreviewModule$initView$6 extends SuspendLambda implements Function2<AbstractC1058070dX0, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ MultipleImagesPreviewModule this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultipleImagesPreviewModule$initView$6(MultipleImagesPreviewModule multipleImagesPreviewModule, Continuation<? super MultipleImagesPreviewModule$initView$6> continuation) {
        super(2, continuation);
        this.this$0 = multipleImagesPreviewModule;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MultipleImagesPreviewModule$initView$6 multipleImagesPreviewModule$initView$6 = new MultipleImagesPreviewModule$initView$6(this.this$0, continuation);
        multipleImagesPreviewModule$initView$6.L$0 = obj;
        return multipleImagesPreviewModule$initView$6;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(AbstractC1058070dX0 abstractC1058070dX0, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(abstractC1058070dX0, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            if (Intrinsics.areEqual(this.L$0, C1057430dVy.LIZ)) {
                EventBusWrapper.unregister(this.this$0);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
