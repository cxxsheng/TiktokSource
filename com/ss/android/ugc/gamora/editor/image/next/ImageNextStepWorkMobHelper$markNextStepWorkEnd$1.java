package com.ss.android.ugc.gamora.editor.image.next;

import com.ss.android.ugc.aweme.shortvideo.edit.VideoEditPageMobHelper;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.gamora.editor.image.next.ImageNextStepWorkMobHelper$markNextStepWorkEnd$1", f = "ImageNextStepWorkMobHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class ImageNextStepWorkMobHelper$markNextStepWorkEnd$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ long $coverCost;
    public final /* synthetic */ long $textCost;
    public final /* synthetic */ int $textCount;
    public int label;
    public final /* synthetic */ ImageNextStepWorkMobHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageNextStepWorkMobHelper$markNextStepWorkEnd$1(ImageNextStepWorkMobHelper imageNextStepWorkMobHelper, int i, long j, long j2, Continuation<? super ImageNextStepWorkMobHelper$markNextStepWorkEnd$1> continuation) {
        super(2, continuation);
        this.this$0 = imageNextStepWorkMobHelper;
        this.$textCount = i;
        this.$textCost = j;
        this.$coverCost = j2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ImageNextStepWorkMobHelper$markNextStepWorkEnd$1(this.this$0, this.$textCount, this.$textCost, this.$coverCost, continuation);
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
            VideoEditPageMobHelper.LJJLJ(this.this$0.LIZ, this.$textCount, this.$textCost);
            VideoEditPageMobHelper.LJJLIL(this.$coverCost, this.this$0.LIZ);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
