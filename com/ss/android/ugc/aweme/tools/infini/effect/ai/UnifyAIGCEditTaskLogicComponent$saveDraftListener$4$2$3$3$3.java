package com.ss.android.ugc.aweme.tools.infini.effect.ai;

import X.C0GGK;
import X.C0GIP;
import X.C2268221DjV;
import X.InterfaceC418310GLq;
import com.bytedance.als.extensions.ObjectContainerExtensionsKt;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import com.ss.android.ugc.aweme.services.external.draft.model.SaveRequest;
import com.ss.android.ugc.aweme.services.external.draft.model.SaveRequestKt;
import com.ss.android.ugc.aweme.tools.draft.service2.DraftSaveService;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS135S1100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditTaskLogicComponent$saveDraftListener$4$2$3$3$3", f = "UnifyAIGCEditTaskLogicComponent.kt", i = {}, l = {664, 676}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class UnifyAIGCEditTaskLogicComponent$saveDraftListener$4$2$3$3$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $coverToUse;
    public final /* synthetic */ C0GIP $draftAndNoticeCover;
    public final /* synthetic */ AwemeDraft $it;
    public int label;
    public final /* synthetic */ UnifyAIGCEditTaskLogicComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UnifyAIGCEditTaskLogicComponent$saveDraftListener$4$2$3$3$3(AwemeDraft awemeDraft, UnifyAIGCEditTaskLogicComponent unifyAIGCEditTaskLogicComponent, C0GIP c0gip, String str, Continuation<? super UnifyAIGCEditTaskLogicComponent$saveDraftListener$4$2$3$3$3> continuation) {
        super(2, continuation);
        this.$it = awemeDraft;
        this.this$0 = unifyAIGCEditTaskLogicComponent;
        this.$draftAndNoticeCover = c0gip;
        this.$coverToUse = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UnifyAIGCEditTaskLogicComponent$saveDraftListener$4$2$3$3$3(this.$it, this.this$0, this.$draftAndNoticeCover, this.$coverToUse, continuation);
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
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ((Result) obj).m1875unboximpl();
        } else {
            ResultKt.throwOnFailure(obj);
            C2268221DjV.LIZ().LJJLIIIJL();
            DraftSaveService draftSaveService = C0GGK.LIZIZ;
            String strLJJIJIIJI = this.$it.LJJIJIIJI();
            Intrinsics.checkNotNullExpressionValue(strLJJIJIIJI, "getDraftPrimaryKey(...)");
            SaveRequest saveRequestSave = SaveRequestKt.save(DraftSaveFrom.AIGC, new ALambdaS135S1100000_9(this.$draftAndNoticeCover, this.$coverToUse, 62));
            this.label = 1;
            if (draftSaveService.mo962updateDraft0E7RQCE(strLJJIJIIJI, saveRequestSave, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        InterfaceC418310GLq interfaceC418310GLq = (InterfaceC418310GLq) ObjectContainerExtensionsKt.LIZ(this.this$0.a, InterfaceC418310GLq.class);
        if (interfaceC418310GLq != null) {
            String strLJJIJIIJI2 = this.$it.LJJIJIIJI();
            Intrinsics.checkNotNullExpressionValue(strLJJIJIIJI2, "getDraftPrimaryKey(...)");
            this.label = 2;
            if (interfaceC418310GLq.Uu0(strLJJIJIIJI2, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
