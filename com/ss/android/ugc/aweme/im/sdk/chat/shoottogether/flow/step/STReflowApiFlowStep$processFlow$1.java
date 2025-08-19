package com.ss.android.ugc.aweme.im.sdk.chat.shoottogether.flow.step;

import X.C569930MGu;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.sdk.chat.setting.AIGroupItem;
import com.ss.android.ugc.aweme.im.sdk.chat.shoottogether.flow.context.STAIModelResult;
import com.ss.android.ugc.aweme.services.external.IAIGCLoraService;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.chat.shoottogether.flow.step.STReflowApiFlowStep$processFlow$1", f = "STReflowApiFlowStep.kt", i = {0, 1, 2, 2}, l = {106, 109, 124, 161}, m = "invokeSuspend", n = {"startTime", "startTime", "task", "startTime"}, s = {"J$0", "J$0", "L$0", "J$0"})
/* loaded from: classes6.dex */
public final class STReflowApiFlowStep$processFlow$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Conversation $conversation;
    public final /* synthetic */ Object $ext;
    public final /* synthetic */ STAIModelResult $loraResource;
    public final /* synthetic */ C569930MGu $realFlowContext;
    public final /* synthetic */ String $rqExt;
    public final /* synthetic */ IAIGCLoraService $service;
    public final /* synthetic */ AIGroupItem $template;
    public final /* synthetic */ String $token;
    public long J$0;
    public Object L$0;
    public int label;
    public final /* synthetic */ STReflowApiFlowStep this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public STReflowApiFlowStep$processFlow$1(IAIGCLoraService iAIGCLoraService, AIGroupItem aIGroupItem, STAIModelResult sTAIModelResult, String str, String str2, STReflowApiFlowStep sTReflowApiFlowStep, C569930MGu c569930MGu, Object obj, Conversation conversation, Continuation<? super STReflowApiFlowStep$processFlow$1> continuation) {
        super(2, continuation);
        this.$service = iAIGCLoraService;
        this.$template = aIGroupItem;
        this.$loraResource = sTAIModelResult;
        this.$rqExt = str;
        this.$token = str2;
        this.this$0 = sTReflowApiFlowStep;
        this.$realFlowContext = c569930MGu;
        this.$ext = obj;
        this.$conversation = conversation;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new STReflowApiFlowStep$processFlow$1(this.$service, this.$template, this.$loraResource, this.$rqExt, this.$token, this.this$0, this.$realFlowContext, this.$ext, this.$conversation, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.chat.shoottogether.flow.step.STReflowApiFlowStep$processFlow$1$1", f = "STReflowApiFlowStep.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.sdk.chat.shoottogether.flow.step.STReflowApiFlowStep$processFlow$1$1, reason: invalid class name */
    /* loaded from: classes54.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ C569930MGu $realFlowContext;
        public final /* synthetic */ long $startTime;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(C569930MGu c569930MGu, long j, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$realFlowContext = c569930MGu;
            this.$startTime = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$realFlowContext, this.$startTime, continuation);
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
                this.$realFlowContext.LJIIJ = Boxing.boxLong(this.$startTime);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.chat.shoottogether.flow.step.STReflowApiFlowStep$processFlow$1$2", f = "STReflowApiFlowStep.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.sdk.chat.shoottogether.flow.step.STReflowApiFlowStep$processFlow$1$2, reason: invalid class name */
    /* loaded from: classes54.dex */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;
        public final /* synthetic */ STReflowApiFlowStep this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(STReflowApiFlowStep sTReflowApiFlowStep, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = sTReflowApiFlowStep;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.this$0, continuation);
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
                this.this$0.LIZJ();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.chat.shoottogether.flow.step.STReflowApiFlowStep$processFlow$1$3", f = "STReflowApiFlowStep.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.sdk.chat.shoottogether.flow.step.STReflowApiFlowStep$processFlow$1$3, reason: invalid class name */
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ C569930MGu $realFlowContext;
        public final /* synthetic */ IAIGCLoraService.MultiPortraitTaskInfo $task;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(IAIGCLoraService.MultiPortraitTaskInfo multiPortraitTaskInfo, C569930MGu c569930MGu, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$task = multiPortraitTaskInfo;
            this.$realFlowContext = c569930MGu;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.$task, this.$realFlowContext, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            FragmentActivity fragmentActivityLIZ;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                if (StringExtKt.isNotNullOrEmpty(this.$task.getStatusMsg()) && (fragmentActivityLIZ = this.$realFlowContext.LIZ()) != null) {
                    DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, fragmentActivityLIZ, this.$task.getStatusMsg(), null, null, 0, false, null, false, 252, null);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x009d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x01a4 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r24) {
        /*
            Method dump skipped, instructions count: 429
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.chat.shoottogether.flow.step.STReflowApiFlowStep$processFlow$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
