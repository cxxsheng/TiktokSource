package com.ss.android.ugc.gamora.recorder.aicreation.multi_portrait;

import X.C2274291DtI;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiProfileTaskResponse;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.gamora.recorder.aicreation.AIGCMobUtils;
import com.ss.android.ugc.gamora.recorder.aicreation.portrait.AICreationLoraPortraitManageParams;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.gamora.recorder.aicreation.multi_portrait.LoraMultiPortraitManagerUIComponent$handleRetryWithRetryPolicy$1", f = "LoraMultiPortraitManagerUIPanelComponent.kt", i = {0, 0}, l = {255, 257}, m = "invokeSuspend", n = {"dialog", "startTime"}, s = {"L$0", "J$0"})
/* loaded from: classes2.dex */
public final class LoraMultiPortraitManagerUIComponent$handleRetryWithRetryPolicy$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ AiPortraitModelStruct $model;
    public final /* synthetic */ String $modelId;
    public long J$0;
    public Object L$0;
    public int label;
    public final /* synthetic */ LoraMultiPortraitManagerUIComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoraMultiPortraitManagerUIComponent$handleRetryWithRetryPolicy$1(AiPortraitModelStruct aiPortraitModelStruct, LoraMultiPortraitManagerUIComponent loraMultiPortraitManagerUIComponent, String str, Continuation<? super LoraMultiPortraitManagerUIComponent$handleRetryWithRetryPolicy$1> continuation) {
        super(2, continuation);
        this.$model = aiPortraitModelStruct;
        this.this$0 = loraMultiPortraitManagerUIComponent;
        this.$modelId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LoraMultiPortraitManagerUIComponent$handleRetryWithRetryPolicy$1(this.$model, this.this$0, this.$modelId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.gamora.recorder.aicreation.multi_portrait.LoraMultiPortraitManagerUIComponent$handleRetryWithRetryPolicy$1$1", f = "LoraMultiPortraitManagerUIPanelComponent.kt", i = {}, l = {262}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.gamora.recorder.aicreation.multi_portrait.LoraMultiPortraitManagerUIComponent$handleRetryWithRetryPolicy$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ String $modelId;
        public final /* synthetic */ AiProfileTaskResponse $response;
        public final /* synthetic */ long $startTime;
        public int label;
        public final /* synthetic */ LoraMultiPortraitManagerUIComponent this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(AiProfileTaskResponse aiProfileTaskResponse, long j, String str, LoraMultiPortraitManagerUIComponent loraMultiPortraitManagerUIComponent, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$response = aiProfileTaskResponse;
            this.$startTime = j;
            this.$modelId = str;
            this.this$0 = loraMultiPortraitManagerUIComponent;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$response, this.$startTime, this.$modelId, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Integer numBoxInt;
            String str;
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
                AIGCMobUtils aIGCMobUtils = AIGCMobUtils.LIZ;
                AiProfileTaskResponse aiProfileTaskResponse = this.$response;
                if (aiProfileTaskResponse != null) {
                    numBoxInt = Boxing.boxInt(aiProfileTaskResponse.getStatusCodeImpl());
                } else {
                    numBoxInt = null;
                }
                long jUptimeMillis = SystemClock.uptimeMillis() - this.$startTime;
                String str2 = this.$modelId;
                AICreationLoraPortraitManageParams aICreationLoraPortraitManageParamsT0 = this.this$0.t0();
                if (aICreationLoraPortraitManageParamsT0 != null) {
                    str = aICreationLoraPortraitManageParamsT0.d;
                } else {
                    str = null;
                }
                aIGCMobUtils.LIZJ("retry", numBoxInt, jUptimeMillis, str2, str);
                AiProfileTaskResponse aiProfileTaskResponse2 = this.$response;
                if (aiProfileTaskResponse2 != null && aiProfileTaskResponse2.getStatusCodeImpl() == 0) {
                    LoraMultiPortraitManagerUIComponent loraMultiPortraitManagerUIComponent = this.this$0;
                    this.label = 1;
                    loraMultiPortraitManagerUIComponent.getClass();
                    Object objWithContext = BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new LoraMultiPortraitManagerUIComponent$refreshAdapterData$2(loraMultiPortraitManagerUIComponent, "retry", false, null), this);
                    if (objWithContext != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        objWithContext = Unit.INSTANCE;
                    }
                    if (objWithContext == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    CreativeStyleToastFactory.LIZJ(C2274291DtI.LJ(this.this$0), "重试失败，请重试");
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0090 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r20) {
        /*
            r19 = this;
            r10 = r20
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            r5 = r19
            int r0 = r5.label
            r8 = 0
            r3 = 2
            r6 = 1
            if (r0 == 0) goto L19
            if (r0 == r6) goto L6a
            if (r0 != r3) goto Ld4
            kotlin.ResultKt.throwOnFailure(r10)
        L16:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L19:
            kotlin.ResultKt.throwOnFailure(r10)
            long r11 = android.os.SystemClock.uptimeMillis()
            com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct r0 = r5.$model
            com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcRetryDetail r0 = r0.getRetryDetailImpl()
            if (r0 == 0) goto Lc7
            java.lang.Integer r2 = r0.getRetryPolicyImpl()
            if (r2 == 0) goto Lc7
            int r1 = r2.intValue()
            r0 = 3
            if (r1 == r0) goto L91
            int r1 = r2.intValue()
            r0 = 4
            if (r1 == r0) goto L91
            int r0 = r2.intValue()
            if (r0 != r3) goto Lc7
            com.ss.android.ugc.gamora.recorder.aicreation.multi_portrait.LoraMultiPortraitManagerUIComponent r0 = r5.this$0
            android.app.Activity r2 = X.C2274291DtI.LJ(r0)
            com.ss.android.ugc.aweme.shortvideo.uikit.CreativeStyleProgressBuilder r1 = new com.ss.android.ugc.aweme.shortvideo.uikit.CreativeStyleProgressBuilder
            r1.<init>()
            com.ss.android.ugc.aweme.shortvideo.uikit.CreativeStyleProgressBuilder$CancelType r0 = com.ss.android.ugc.aweme.shortvideo.uikit.CreativeStyleProgressBuilder.CancelType.GONE
            r1.LIZ(r0)
            r0 = 1804(0x70c, float:2.528E-42)
            X.0Qey r1 = com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleProgressFactory.LIZ(r2, r0, r1)
            r1.show()
            java.lang.String r0 = r5.$modelId
            r5.L$0 = r1
            r5.J$0 = r11
            r5.label = r6
            java.lang.Object r10 = com.ss.android.ugc.aweme.aigc.net.server.AigcLoraBusinessServerImpl.LIZLLL(r0, r5)
            if (r10 != r4) goto L73
            return r4
        L6a:
            long r11 = r5.J$0
            java.lang.Object r1 = r5.L$0
            X.0Qey r1 = (X.InterfaceC679930Qey) r1
            kotlin.ResultKt.throwOnFailure(r10)
        L73:
            com.ss.android.ugc.aweme.aigc_kmp.server.model.AiProfileTaskResponse r10 = (com.ss.android.ugc.aweme.aigc_kmp.server.model.AiProfileTaskResponse) r10
            r1.dismiss()
            kotlinx.coroutines.MainCoroutineDispatcher r0 = kotlinx.coroutines.Dispatchers.getMain()
            com.ss.android.ugc.gamora.recorder.aicreation.multi_portrait.LoraMultiPortraitManagerUIComponent$handleRetryWithRetryPolicy$1$1 r9 = new com.ss.android.ugc.gamora.recorder.aicreation.multi_portrait.LoraMultiPortraitManagerUIComponent$handleRetryWithRetryPolicy$1$1
            java.lang.String r13 = r5.$modelId
            com.ss.android.ugc.gamora.recorder.aicreation.multi_portrait.LoraMultiPortraitManagerUIComponent r14 = r5.this$0
            r15 = r8
            r9.<init>(r10, r11, r13, r14, r15)
            r5.L$0 = r8
            r5.label = r3
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r0, r9, r5)
            if (r0 != r4) goto L16
            return r4
        L91:
            com.ss.android.ugc.gamora.recorder.aicreation.multi_portrait.LoraMultiPortraitManagerUIComponent r1 = r5.this$0
            java.lang.String r7 = r5.$modelId
            r1.getClass()
            com.ss.android.ugc.aweme.services.IExternalService$Companion r0 = com.ss.android.ugc.aweme.services.IExternalService.Companion
            com.ss.android.ugc.aweme.services.IExternalService r0 = com.ss.android.ugc.aweme.services.IExternalService.Companion.getOrDefault$default(r0, r8, r6, r8)
            com.ss.android.ugc.aweme.services.external.IAIGCLoraService r5 = r0.aigcLoraService()
            android.app.Activity r6 = X.C2274291DtI.LJ(r1)
            r9 = 0
            com.ss.android.ugc.gamora.recorder.aicreation.multi_portrait.LoraMultiPortraitManagerUIComponent$jumpToLora$1 r10 = new com.ss.android.ugc.gamora.recorder.aicreation.multi_portrait.LoraMultiPortraitManagerUIComponent$jumpToLora$1
            r10.<init>()
            com.ss.android.ugc.aweme.services.external.IAIGCLoraService$MultiPortraitMobParam r12 = new com.ss.android.ugc.aweme.services.external.IAIGCLoraService$MultiPortraitMobParam
            java.lang.String r13 = "lora_ai_role_manage"
            java.lang.String r14 = ""
            java.lang.String r18 = ""
            java.lang.String r15 = ""
            java.lang.Integer r0 = X.C0GJ5.LIZ
            int r16 = r0.intValue()
            r17 = r8
            r12.<init>(r13, r14, r15, r16, r17, r18)
            r11 = r8
            r5.retryFailedModel(r6, r7, r8, r9, r10, r11, r12)
            goto L16
        Lc7:
            com.ss.android.ugc.gamora.recorder.aicreation.multi_portrait.LoraMultiPortraitManagerUIComponent r0 = r5.this$0
            android.app.Activity r1 = X.C2274291DtI.LJ(r0)
            java.lang.String r0 = "重试失败，请重试"
            com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory.LIZJ(r1, r0)
            goto L16
        Ld4:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.recorder.aicreation.multi_portrait.LoraMultiPortraitManagerUIComponent$handleRetryWithRetryPolicy$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
