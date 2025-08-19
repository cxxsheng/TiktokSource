package com.ss.android.ugc.aweme.shortvideo.callback;

import X.InterfaceC427000Ghz;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.callback.ShortVideoPublishCallback$queryDraftAsync$1$invokeSuspend$lambda$2$$inlined$onComplete$1", f = "ShortVideoPublishCallback.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class ShortVideoPublishCallback$queryDraftAsync$1$invokeSuspend$lambda$2$$inlined$onComplete$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ InterfaceC427000Ghz $draftService$inlined;
    public final /* synthetic */ Object $it;
    public final /* synthetic */ Function1 $run$inlined;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShortVideoPublishCallback$queryDraftAsync$1$invokeSuspend$lambda$2$$inlined$onComplete$1(Object obj, Continuation continuation, Function1 function1, InterfaceC427000Ghz interfaceC427000Ghz) {
        super(2, continuation);
        this.$it = obj;
        this.$run$inlined = function1;
        this.$draftService$inlined = interfaceC427000Ghz;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ShortVideoPublishCallback$queryDraftAsync$1$invokeSuspend$lambda$2$$inlined$onComplete$1(this.$it, continuation, this.$run$inlined, this.$draftService$inlined);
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
            Object obj2 = this.$it;
            this.$run$inlined.invoke(obj2);
            this.$draftService$inlined.getDataWatcher().notifyDraftDelete(CollectionsKt__CollectionsJVMKt.listOf(obj2), true);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
