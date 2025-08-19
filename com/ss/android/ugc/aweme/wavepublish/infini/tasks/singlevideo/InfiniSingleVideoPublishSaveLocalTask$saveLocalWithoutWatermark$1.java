package com.ss.android.ugc.aweme.wavepublish.infini.tasks.singlevideo;

import com.ss.android.ugc.aweme.performanceopti.asynccompile.AsyncCompileController;
import com.ss.android.ugc.tools.utils.FileUtils;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.wavepublish.infini.tasks.singlevideo.InfiniSingleVideoPublishSaveLocalTask$saveLocalWithoutWatermark$1", f = "InfiniSingleVideoPublishSaveLocalTask.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class InfiniSingleVideoPublishSaveLocalTask$saveLocalWithoutWatermark$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ InfiniSingleVideoPublishSaveLocalTask this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniSingleVideoPublishSaveLocalTask$saveLocalWithoutWatermark$1(InfiniSingleVideoPublishSaveLocalTask infiniSingleVideoPublishSaveLocalTask, Continuation<? super InfiniSingleVideoPublishSaveLocalTask$saveLocalWithoutWatermark$1> continuation) {
        super(2, continuation);
        this.this$0 = infiniSingleVideoPublishSaveLocalTask;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InfiniSingleVideoPublishSaveLocalTask$saveLocalWithoutWatermark$1(this.this$0, continuation);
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
            FileUtils.LJFF((String) this.this$0.e.getValue(), this.this$0.LJFF());
            AsyncCompileController.LIZ.LJIIJJI(this.this$0.LIZLLL(), true);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
