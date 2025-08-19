package com.ss.android.ugc.gamora.editor.image;

import X.C739390Ssg;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.gamora.editor.image.ImageEditingRootScene$quickSaveDraft$1$1$invokeSuspend$$inlined$onError$1", f = "ImageEditingRootScene.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class ImageEditingRootScene$quickSaveDraft$1$1$invokeSuspend$$inlined$onError$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Throwable $it;
    public int label;
    public final /* synthetic */ ImageEditingRootScene this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageEditingRootScene$quickSaveDraft$1$1$invokeSuspend$$inlined$onError$1(Throwable th, Continuation continuation, ImageEditingRootScene imageEditingRootScene) {
        super(2, continuation);
        this.$it = th;
        this.this$0 = imageEditingRootScene;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ImageEditingRootScene$quickSaveDraft$1$1$invokeSuspend$$inlined$onError$1(this.$it, continuation, this.this$0);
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
            this.this$0.LLLIIL().setSaveTypeNormal();
            CreativeStyleToastFactory.LIZJ(this.this$0.getApplicationContext(), C739390Ssg.LIZJ(R.string.__res_0x7f117745));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
