package com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore;

import X.C0GFS;
import X.C1G59;
import X.C429090GlM;
import X.InterfaceC427000Ghz;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import io.reactivex.SingleEmitter;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.RedPacketRestoreHandler$updateDraft$2$invokeSuspend$$inlined$onComplete$1", f = "RedPacketRestoreHandler.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class RedPacketRestoreHandler$updateDraft$2$invokeSuspend$$inlined$onComplete$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ InterfaceC427000Ghz $draftService$inlined;
    public final /* synthetic */ SingleEmitter $emitter$inlined;
    public final /* synthetic */ Object $it;
    public int label;
    public final /* synthetic */ RedPacketRestoreHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RedPacketRestoreHandler$updateDraft$2$invokeSuspend$$inlined$onComplete$1(Object obj, Continuation continuation, RedPacketRestoreHandler redPacketRestoreHandler, InterfaceC427000Ghz interfaceC427000Ghz, SingleEmitter singleEmitter) {
        super(2, continuation);
        this.$it = obj;
        this.this$0 = redPacketRestoreHandler;
        this.$draftService$inlined = interfaceC427000Ghz;
        this.$emitter$inlined = singleEmitter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RedPacketRestoreHandler$updateDraft$2$invokeSuspend$$inlined$onComplete$1(this.$it, continuation, this.this$0, this.$draftService$inlined, this.$emitter$inlined);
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
            AwemeDraft awemeDraft = (AwemeDraft) this.$it;
            this.this$0.LJ();
            this.$draftService$inlined.getDataWatcher().notifyDraftUpdate(awemeDraft);
            this.$emitter$inlined.onSuccess(C429090GlM.LJI);
            C1G59.LIZJ(C0GFS.LIZIZ, "rp22 restore redpacket draft - updateDraft success");
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
