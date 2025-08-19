package com.ss.android.ugc.aweme.memories.importpipeline;

import X.AbstractC1387760m6l;
import X.C0SDU;
import com.ss.android.ugc.aweme.memories.data.MemoriesDataCenter;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.Memento;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.memories.importpipeline.MultiImage$handleProcessEvent$1", f = "MediaProcessState.kt", i = {}, l = {155}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes24.dex */
public final class MultiImage$handleProcessEvent$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ AbstractC1387760m6l $event;
    public int label;
    public final /* synthetic */ MultiImage this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiImage$handleProcessEvent$1(AbstractC1387760m6l abstractC1387760m6l, MultiImage multiImage, Continuation<? super MultiImage$handleProcessEvent$1> continuation) {
        super(2, continuation);
        this.$event = abstractC1387760m6l;
        this.this$0 = multiImage;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MultiImage$handleProcessEvent$1(this.$event, this.this$0, continuation);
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
            Memento memento = this.$event.LIZ;
            this.label = 1;
            obj = MementoExtKt.LIZLLL(memento, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        String str = (String) obj;
        this.this$0.getClass();
        if (str == null) {
            str = "";
        }
        C0SDU.LJIIJJI(null, str, MemoriesDataCenter.LIZJ(), false, true);
        return Unit.INSTANCE;
    }
}
