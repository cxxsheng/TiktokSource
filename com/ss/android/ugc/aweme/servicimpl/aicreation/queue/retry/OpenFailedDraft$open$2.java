package com.ss.android.ugc.aweme.servicimpl.aicreation.queue.retry;

import X.C0GEA;
import X.C0GGK;
import X.C2268221DjV;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import com.ss.android.ugc.aweme.services.external.draft.model.SaveRequest;
import com.ss.android.ugc.aweme.services.external.draft.model.SaveRequestKt;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationQueueInfo;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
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
import kotlin.jvm.internal.ALambdaS482S0200000_9;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.queue.retry.OpenFailedDraft$open$2", f = "OpenFailedDraft.kt", i = {}, l = {53}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class OpenFailedDraft$open$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    public int label;
    public final /* synthetic */ C0GEA this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OpenFailedDraft$open$2(C0GEA c0gea, Continuation<? super OpenFailedDraft$open$2> continuation) {
        super(2, continuation);
        this.this$0 = c0gea;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OpenFailedDraft$open$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.queue.retry.OpenFailedDraft$open$2$1", f = "OpenFailedDraft.kt", i = {}, l = {54}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.servicimpl.aicreation.queue.retry.OpenFailedDraft$open$2$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends AwemeDraft>>, Object> {
        public final /* synthetic */ Ref.ObjectRef<AICreationQueueInfo> $aiCreationQueueInfo;
        public final /* synthetic */ InfiniEditEffectData $editPageEffectData;
        public int label;
        public final /* synthetic */ C0GEA this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(C0GEA c0gea, InfiniEditEffectData infiniEditEffectData, Ref.ObjectRef<AICreationQueueInfo> objectRef, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = c0gea;
            this.$editPageEffectData = infiniEditEffectData;
            this.$aiCreationQueueInfo = objectRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$editPageEffectData, this.$aiCreationQueueInfo, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<? extends AwemeDraft>> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objMo961updateDraft0E7RQCE;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                    objMo961updateDraft0E7RQCE = ((Result) obj).m1875unboximpl();
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                C2268221DjV.LIZ().LJJLIIIJL();
                DraftSaveService draftSaveService = C0GGK.LIZIZ;
                AwemeDraft awemeDraft = this.this$0.LIZIZ;
                SaveRequest saveRequestSave = SaveRequestKt.save(DraftSaveFrom.AIGC, new ALambdaS482S0200000_9(this.$editPageEffectData, (InfiniEditEffectData) this.$aiCreationQueueInfo, (Ref.ObjectRef<AICreationQueueInfo>) 85));
                this.label = 1;
                objMo961updateDraft0E7RQCE = draftSaveService.mo961updateDraft0E7RQCE(awemeDraft, saveRequestSave, this);
                if (objMo961updateDraft0E7RQCE == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Result.m1865boximpl(objMo961updateDraft0E7RQCE);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x010c  */
    /* JADX WARN: Type inference failed for: r7v0, types: [T, com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationQueueInfo] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r23) {
        /*
            Method dump skipped, instructions count: 283
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.servicimpl.aicreation.queue.retry.OpenFailedDraft$open$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
