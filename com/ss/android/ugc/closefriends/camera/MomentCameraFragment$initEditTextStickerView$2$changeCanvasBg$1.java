package com.ss.android.ugc.closefriends.camera;

import android.content.Context;
import com.ss.android.ugc.closefriends.camera.utils.CanvasBgResManager;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.closefriends.camera.MomentCameraFragment$initEditTextStickerView$2$changeCanvasBg$1", f = "MomentCameraFragment.kt", i = {}, l = {344}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class MomentCameraFragment$initEditTextStickerView$2$changeCanvasBg$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function1<String, Unit> $doneFunc;
    public int label;
    public final /* synthetic */ MomentCameraFragment this$0;
    public final /* synthetic */ MomentCameraFragment$initEditTextStickerView$2 this$1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public MomentCameraFragment$initEditTextStickerView$2$changeCanvasBg$1(MomentCameraFragment momentCameraFragment, MomentCameraFragment$initEditTextStickerView$2 momentCameraFragment$initEditTextStickerView$2, Function1<? super String, Unit> function1, Continuation<? super MomentCameraFragment$initEditTextStickerView$2$changeCanvasBg$1> continuation) {
        super(2, continuation);
        this.this$0 = momentCameraFragment;
        this.this$1 = momentCameraFragment$initEditTextStickerView$2;
        this.$doneFunc = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MomentCameraFragment$initEditTextStickerView$2$changeCanvasBg$1(this.this$0, this.this$1, this.$doneFunc, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Context applicationContext;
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
            Context context = this.this$0.getContext();
            if (context != null && (applicationContext = context.getApplicationContext()) != null) {
                CanvasBgResManager canvasBgResManager = CanvasBgResManager.a;
                this.label = 1;
                if (canvasBgResManager.LIZIZ(applicationContext, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
        this.this$1.LJIIIIZZ(this.$doneFunc);
        return Unit.INSTANCE;
    }
}
