package com.ss.android.ugc.aweme.servicimpl.aicreation.fusion;

import X.C0GQV;
import X.InterfaceC419650GQu;
import com.ss.android.ugc.aweme.aigc.model.AigcRefImageResource;
import com.ss.android.ugc.aweme.aigc.model.monitor.AigcMediaEnum;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.LoraUgcPrompt;
import com.ss.android.ugc.aweme.servicimpl.aicreation.model.AIAutoPromptRespJson;
import com.ss.android.ugc.aweme.servicimpl.aicreation.model.AIGCUgcFusionToolsPageSnapshot;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUgcFusionToolsData;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsUIComponent$aiGeneratePrompts$2", f = "AIGCUgcFusionToolsUIComponent.kt", i = {0, 1, 1, 2, 3, 4, 4}, l = {1092, 1106, 1119, 1164, 1177}, m = "invokeSuspend", n = {"startTime", "albumAigcResource", "startTime", "startTime", "startTime", "resp", "startTime"}, s = {"J$0", "L$0", "J$0", "J$0", "J$0", "L$0", "J$0"})
/* loaded from: classes2.dex */
public final class AIGCUgcFusionToolsUIComponent$aiGeneratePrompts$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ InterfaceC419650GQu $createObject;
    public final /* synthetic */ boolean $modifyCreateObject;
    public final /* synthetic */ boolean $modifyPrompt;
    public final /* synthetic */ boolean $modifyReferenceImg;
    public final /* synthetic */ AIGCUgcFusionToolsPageSnapshot $snapshot;
    public final /* synthetic */ String $stepName;
    public long J$0;
    public Object L$0;
    public int label;
    public final /* synthetic */ AIGCUgcFusionToolsUIComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIGCUgcFusionToolsUIComponent$aiGeneratePrompts$2(InterfaceC419650GQu interfaceC419650GQu, AIGCUgcFusionToolsUIComponent aIGCUgcFusionToolsUIComponent, AIGCUgcFusionToolsPageSnapshot aIGCUgcFusionToolsPageSnapshot, String str, boolean z, boolean z2, boolean z3, Continuation<? super AIGCUgcFusionToolsUIComponent$aiGeneratePrompts$2> continuation) {
        super(2, continuation);
        this.$createObject = interfaceC419650GQu;
        this.this$0 = aIGCUgcFusionToolsUIComponent;
        this.$snapshot = aIGCUgcFusionToolsPageSnapshot;
        this.$stepName = str;
        this.$modifyCreateObject = z;
        this.$modifyPrompt = z2;
        this.$modifyReferenceImg = z3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AIGCUgcFusionToolsUIComponent$aiGeneratePrompts$2(this.$createObject, this.this$0, this.$snapshot, this.$stepName, this.$modifyCreateObject, this.$modifyPrompt, this.$modifyReferenceImg, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsUIComponent$aiGeneratePrompts$2$2", f = "AIGCUgcFusionToolsUIComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsUIComponent$aiGeneratePrompts$2$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ AigcProcessResponse $resp;
        public int label;
        public final /* synthetic */ AIGCUgcFusionToolsUIComponent this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(AIGCUgcFusionToolsUIComponent aIGCUgcFusionToolsUIComponent, AigcProcessResponse aigcProcessResponse, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = aIGCUgcFusionToolsUIComponent;
            this.$resp = aigcProcessResponse;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.this$0, this.$resp, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String statusMsgImpl;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.this$0.setState(AFLambdaS362S0000000_9.get$arr$(221));
                AIGCUgcFusionToolsUIComponent aIGCUgcFusionToolsUIComponent = this.this$0;
                AigcProcessResponse aigcProcessResponse = this.$resp;
                if (aigcProcessResponse != null) {
                    statusMsgImpl = aigcProcessResponse.getStatusMsgImpl();
                } else {
                    statusMsgImpl = null;
                }
                aIGCUgcFusionToolsUIComponent.X0(17, statusMsgImpl);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsUIComponent$aiGeneratePrompts$2$1", f = "AIGCUgcFusionToolsUIComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsUIComponent$aiGeneratePrompts$2$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ AIAutoPromptRespJson $autoPromptRespJson;
        public final /* synthetic */ AIGCUgcFusionToolsPageSnapshot $snapshot;
        public int label;
        public final /* synthetic */ AIGCUgcFusionToolsUIComponent this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(AIGCUgcFusionToolsUIComponent aIGCUgcFusionToolsUIComponent, AIGCUgcFusionToolsPageSnapshot aIGCUgcFusionToolsPageSnapshot, AIAutoPromptRespJson aIAutoPromptRespJson, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = aIGCUgcFusionToolsUIComponent;
            this.$snapshot = aIGCUgcFusionToolsPageSnapshot;
            this.$autoPromptRespJson = aIAutoPromptRespJson;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$snapshot, this.$autoPromptRespJson, continuation);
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
                C0GQV c0gqvU0 = this.this$0.u0();
                AIGCUgcFusionToolsPageSnapshot aIGCUgcFusionToolsPageSnapshot = this.$snapshot;
                AIAutoPromptRespJson aIAutoPromptRespJson = this.$autoPromptRespJson;
                AIGCUgcFusionToolsPageSnapshot.Type type = aIGCUgcFusionToolsPageSnapshot.LIZ;
                InterfaceC419650GQu interfaceC419650GQu = aIGCUgcFusionToolsPageSnapshot.LIZIZ;
                AIGCUgcFusionToolsData.ContentType createObjectType = aIGCUgcFusionToolsPageSnapshot.LIZJ;
                AigcMediaEnum aigcMediaEnum = aIGCUgcFusionToolsPageSnapshot.LIZLLL;
                LoraUgcPrompt loraUgcPrompt = aIGCUgcFusionToolsPageSnapshot.LJ;
                List<AigcRefImageResource> list = aIGCUgcFusionToolsPageSnapshot.LJFF;
                aIGCUgcFusionToolsPageSnapshot.getClass();
                Intrinsics.checkNotNullParameter(type, "type");
                Intrinsics.checkNotNullParameter(createObjectType, "createObjectType");
                AIGCUgcFusionToolsPageSnapshot aIGCUgcFusionToolsPageSnapshot2 = new AIGCUgcFusionToolsPageSnapshot(type, interfaceC419650GQu, createObjectType, aigcMediaEnum, loraUgcPrompt, list, aIAutoPromptRespJson);
                this.this$0.r = aIGCUgcFusionToolsPageSnapshot2;
                c0gqvU0.Ik0(aIGCUgcFusionToolsPageSnapshot2);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0176 A[LOOP:0: B:49:0x0170->B:51:0x0176, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0226 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x02c0  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r32) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 738
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsUIComponent$aiGeneratePrompts$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
