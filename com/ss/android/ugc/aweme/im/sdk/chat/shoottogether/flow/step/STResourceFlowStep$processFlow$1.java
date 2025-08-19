package com.ss.android.ugc.aweme.im.sdk.chat.shoottogether.flow.step;

import X.C0MHB;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct;
import com.ss.android.ugc.aweme.services.external.IAIGCLoraService;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.chat.shoottogether.flow.step.STResourceFlowStep$processFlow$1", f = "STResourceFlowStep.kt", i = {0}, l = {60, 61}, m = "invokeSuspend", n = {"service"}, s = {"L$0"})
/* loaded from: classes6.dex */
public final class STResourceFlowStep$processFlow$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ FragmentActivity $activity;
    public final /* synthetic */ C0MHB $realFlowContext;
    public Object L$0;
    public int label;
    public final /* synthetic */ STResourceFlowStep this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public STResourceFlowStep$processFlow$1(C0MHB c0mhb, FragmentActivity fragmentActivity, STResourceFlowStep sTResourceFlowStep, Continuation<? super STResourceFlowStep$processFlow$1> continuation) {
        super(2, continuation);
        this.$realFlowContext = c0mhb;
        this.$activity = fragmentActivity;
        this.this$0 = sTResourceFlowStep;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new STResourceFlowStep$processFlow$1(this.$realFlowContext, this.$activity, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0066 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            r5 = r12
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r11.label
            r2 = 2
            r4 = 1
            r10 = 0
            if (r0 == 0) goto L16
            if (r0 == r4) goto L44
            if (r0 != r2) goto L67
            kotlin.ResultKt.throwOnFailure(r5)
        L13:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L16:
            kotlin.ResultKt.throwOnFailure(r5)
            X.0MHB r0 = r11.$realFlowContext
            java.util.HashMap<java.lang.String, java.lang.Object> r3 = r0.LJIILLIIL
            java.lang.String r0 = "lora_default_model_info"
            java.lang.Object r5 = r3.get(r0)
            boolean r0 = r5 instanceof com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct
            if (r0 == 0) goto L42
            com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct r5 = (com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct) r5
        L29:
            com.ss.android.ugc.aweme.services.IExternalService$Companion r0 = com.ss.android.ugc.aweme.services.IExternalService.Companion
            com.ss.android.ugc.aweme.services.IExternalService r0 = com.ss.android.ugc.aweme.services.IExternalService.Companion.getOrDefault$default(r0, r10, r4, r10)
            com.ss.android.ugc.aweme.services.external.IAIGCLoraService r6 = r0.aigcLoraService()
            if (r5 != 0) goto L4d
            com.ss.android.ugc.aweme.services.external.IAIGCLoraService$Business r0 = com.ss.android.ugc.aweme.services.external.IAIGCLoraService.Business.IM_GROUP_CHAT
            r11.L$0 = r6
            r11.label = r4
            java.lang.Object r5 = r6.getDefaultModel(r0, r11)
            if (r5 != r1) goto L4b
            return r1
        L42:
            r5 = r10
            goto L29
        L44:
            java.lang.Object r6 = r11.L$0
            com.ss.android.ugc.aweme.services.external.IAIGCLoraService r6 = (com.ss.android.ugc.aweme.services.external.IAIGCLoraService) r6
            kotlin.ResultKt.throwOnFailure(r5)
        L4b:
            com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct r5 = (com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct) r5
        L4d:
            kotlinx.coroutines.MainCoroutineDispatcher r0 = kotlinx.coroutines.Dispatchers.getMain()
            com.ss.android.ugc.aweme.im.sdk.chat.shoottogether.flow.step.STResourceFlowStep$processFlow$1$1 r4 = new com.ss.android.ugc.aweme.im.sdk.chat.shoottogether.flow.step.STResourceFlowStep$processFlow$1$1
            androidx.fragment.app.FragmentActivity r7 = r11.$activity
            X.0MHB r8 = r11.$realFlowContext
            com.ss.android.ugc.aweme.im.sdk.chat.shoottogether.flow.step.STResourceFlowStep r9 = r11.this$0
            r4.<init>(r5, r6, r7, r8, r9, r10)
            r11.L$0 = r10
            r11.label = r2
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r0, r4, r11)
            if (r0 != r1) goto L13
            return r1
        L67:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.chat.shoottogether.flow.step.STResourceFlowStep$processFlow$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.chat.shoottogether.flow.step.STResourceFlowStep$processFlow$1$1", f = "STResourceFlowStep.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.sdk.chat.shoottogether.flow.step.STResourceFlowStep$processFlow$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ FragmentActivity $activity;
        public final /* synthetic */ AiPortraitModelStruct $aiModel;
        public final /* synthetic */ C0MHB $realFlowContext;
        public final /* synthetic */ IAIGCLoraService $service;
        public int label;
        public final /* synthetic */ STResourceFlowStep this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(AiPortraitModelStruct aiPortraitModelStruct, IAIGCLoraService iAIGCLoraService, FragmentActivity fragmentActivity, C0MHB c0mhb, STResourceFlowStep sTResourceFlowStep, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$aiModel = aiPortraitModelStruct;
            this.$service = iAIGCLoraService;
            this.$activity = fragmentActivity;
            this.$realFlowContext = c0mhb;
            this.this$0 = sTResourceFlowStep;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$aiModel, this.$service, this.$activity, this.$realFlowContext, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:27:0x006a  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r19) {
            /*
                Method dump skipped, instructions count: 260
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.chat.shoottogether.flow.step.STResourceFlowStep$processFlow$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }
}
