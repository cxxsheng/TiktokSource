package com.ss.android.ugc.aweme.shortvideo.publish.entrance;

import X.C0GUX;
import X.C2317371Fga;
import com.ss.android.ugc.aweme.shortvideo.publish.SavePhotoStickerManager;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.publish.entrance.BasePublishEntrance$saveDraftBeforePublish$2$invokeSuspend$$inlined$onComplete$1", f = "BasePublishEntrance.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class BasePublishEntrance$saveDraftBeforePublish$2$invokeSuspend$$inlined$onComplete$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Object $it;
    public final /* synthetic */ Runnable $onFinish$inlined;
    public int label;
    public final /* synthetic */ BasePublishEntrance this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BasePublishEntrance$saveDraftBeforePublish$2$invokeSuspend$$inlined$onComplete$1(Object obj, Continuation continuation, BasePublishEntrance basePublishEntrance, Runnable runnable) {
        super(2, continuation);
        this.$it = obj;
        this.this$0 = basePublishEntrance;
        this.$onFinish$inlined = runnable;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BasePublishEntrance$saveDraftBeforePublish$2$invokeSuspend$$inlined$onComplete$1(this.$it, continuation, this.this$0, this.$onFinish$inlined);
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
            C2317371Fga.LJJIII.LJLJL().LIZJ().LJ(this.this$0.getDraft());
            C2317371Fga.LJJIII.LJLJL().LIZJ().LIZ(this.this$0.getContext(), this.this$0.getDraft());
            new SavePhotoStickerManager(this.this$0.getContext(), new C0GUX(this.this$0.getContext(), this.this$0.getModel())).LIZ(this.this$0.getDraft());
            this.$onFinish$inlined.run();
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
