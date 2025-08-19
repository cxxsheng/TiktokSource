package com.ss.android.ugc.aweme.im.sdk.chat.shoottogether.flow.step;

import X.C0MHB;
import X.C0MHC;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.GoldBoosterKtxKt;
import com.ss.android.ugc.aweme.im.sdk.chat.setting.AIGroupItem;
import com.ss.android.ugc.aweme.im.sdk.chat.shoottogether.flow.context.STAIModelResult;
import com.ss.android.ugc.aweme.im.sdk.view.DmtStatusViewDialog;
import com.ss.android.ugc.aweme.services.external.IAIGCLoraService;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.chat.shoottogether.flow.step.STJoinApiFlowStep$processFlow$1", f = "STJoinApiFlowStep.kt", i = {0, 1, 1}, l = {111, 125, 164}, m = "invokeSuspend", n = {"startTime", "task", "startTime"}, s = {"J$0", "L$0", "J$0"})
/* loaded from: classes6.dex */
public final class STJoinApiFlowStep$processFlow$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Conversation $conversation;
    public final /* synthetic */ C0MHC $flowContext;
    public final /* synthetic */ STAIModelResult $loraAIModel;
    public final /* synthetic */ C0MHB $realFlowContext;
    public final /* synthetic */ String $rqExt;
    public final /* synthetic */ IAIGCLoraService $service;
    public final /* synthetic */ String $taskId;
    public final /* synthetic */ AIGroupItem $template;
    public long J$0;
    public Object L$0;
    public int label;
    public final /* synthetic */ STJoinApiFlowStep this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public STJoinApiFlowStep$processFlow$1(IAIGCLoraService iAIGCLoraService, AIGroupItem aIGroupItem, String str, STAIModelResult sTAIModelResult, String str2, C0MHC c0mhc, STJoinApiFlowStep sTJoinApiFlowStep, C0MHB c0mhb, Conversation conversation, Continuation<? super STJoinApiFlowStep$processFlow$1> continuation) {
        super(2, continuation);
        this.$service = iAIGCLoraService;
        this.$template = aIGroupItem;
        this.$taskId = str;
        this.$loraAIModel = sTAIModelResult;
        this.$rqExt = str2;
        this.$flowContext = c0mhc;
        this.this$0 = sTJoinApiFlowStep;
        this.$realFlowContext = c0mhb;
        this.$conversation = conversation;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new STJoinApiFlowStep$processFlow$1(this.$service, this.$template, this.$taskId, this.$loraAIModel, this.$rqExt, this.$flowContext, this.this$0, this.$realFlowContext, this.$conversation, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.chat.shoottogether.flow.step.STJoinApiFlowStep$processFlow$1$1", f = "STJoinApiFlowStep.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.sdk.chat.shoottogether.flow.step.STJoinApiFlowStep$processFlow$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;
        public final /* synthetic */ STJoinApiFlowStep this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(STJoinApiFlowStep sTJoinApiFlowStep, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = sTJoinApiFlowStep;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, continuation);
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
                STJoinApiFlowStep sTJoinApiFlowStep = this.this$0;
                sTJoinApiFlowStep.getClass();
                QmiHandler.removeCallbacks2(GoldBoosterKtxKt.getMainThreadHandler(), sTJoinApiFlowStep.LIZJ);
                DmtStatusViewDialog dmtStatusViewDialog = sTJoinApiFlowStep.LIZIZ;
                if (dmtStatusViewDialog != null) {
                    dmtStatusViewDialog.dismiss();
                }
                sTJoinApiFlowStep.LIZIZ = null;
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.chat.shoottogether.flow.step.STJoinApiFlowStep$processFlow$1$2", f = "STJoinApiFlowStep.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.sdk.chat.shoottogether.flow.step.STJoinApiFlowStep$processFlow$1$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ C0MHB $realFlowContext;
        public final /* synthetic */ IAIGCLoraService.MultiPortraitTaskInfo $task;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(IAIGCLoraService.MultiPortraitTaskInfo multiPortraitTaskInfo, C0MHB c0mhb, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$task = multiPortraitTaskInfo;
            this.$realFlowContext = c0mhb;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$task, this.$realFlowContext, continuation);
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

    /* JADX WARN: Removed duplicated region for block: B:27:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0196 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r23) {
        /*
            Method dump skipped, instructions count: 415
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.chat.shoottogether.flow.step.STJoinApiFlowStep$processFlow$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
