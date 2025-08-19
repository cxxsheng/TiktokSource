package com.ss.android.ugc.aweme.shortvideo.publish.entrance;

import X.C0MDO;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.publish.entrance.ShortCutPublishEntrance$saveDraftBeforePublish$1$invokeSuspend$$inlined$onComplete$1", f = "ShortCutPublishEntrance.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class ShortCutPublishEntrance$saveDraftBeforePublish$1$invokeSuspend$$inlined$onComplete$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ CoroutineScope $$this$launch$inlined;
    public final /* synthetic */ Object $it;
    public final /* synthetic */ Runnable $onFinish$inlined;
    public int label;
    public final /* synthetic */ ShortCutPublishEntrance this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShortCutPublishEntrance$saveDraftBeforePublish$1$invokeSuspend$$inlined$onComplete$1(Object obj, Continuation continuation, CoroutineScope coroutineScope, ShortCutPublishEntrance shortCutPublishEntrance, Runnable runnable) {
        super(2, continuation);
        this.$it = obj;
        this.$$this$launch$inlined = coroutineScope;
        this.this$0 = shortCutPublishEntrance;
        this.$onFinish$inlined = runnable;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ShortCutPublishEntrance$saveDraftBeforePublish$1$invokeSuspend$$inlined$onComplete$1(this.$it, continuation, this.$$this$launch$inlined, this.this$0, this.$onFinish$inlined);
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
            BuildersKt__Builders_commonKt.launch$default(this.$$this$launch$inlined, C0MDO.LIZ, null, new ShortCutPublishEntrance$saveDraftBeforePublish$1$2$1(this.this$0, this.$onFinish$inlined, null), 2, null);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
