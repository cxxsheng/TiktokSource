package com.ss.android.ugc.aweme.im.sdk.chat.shoottogether.flow.step;

import X.C0MHB;
import X.C0MHC;
import X.C398700FdR;
import X.InterfaceC393770FPg;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.im.sdk.chat.setting.AIGroupItem;
import com.ss.android.ugc.aweme.im.sdk.chat.shoottogether.flow.base.FlowModuleTag;
import com.ss.android.ugc.aweme.im.sdk.chat.shoottogether.flow.context.STAIModelResult;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.services.external.IAIGCLoraService;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.chat.shoottogether.flow.step.STStartApiFlowStep$processFlow$1", f = "STStartApiFlowStep.kt", i = {}, l = {93, 112, 138}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class STStartApiFlowStep$processFlow$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $contextKey;
    public final /* synthetic */ Conversation $conversation;
    public final /* synthetic */ C0MHC $flowContext;
    public final /* synthetic */ STAIModelResult $loraAIModel;
    public final /* synthetic */ C0MHB $realFlowContext;
    public final /* synthetic */ String $rqExt;
    public final /* synthetic */ IAIGCLoraService $service;
    public final /* synthetic */ long $startTime;
    public final /* synthetic */ AIGroupItem $template;
    public int label;
    public final /* synthetic */ STStartApiFlowStep this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public STStartApiFlowStep$processFlow$1(IAIGCLoraService iAIGCLoraService, AIGroupItem aIGroupItem, STAIModelResult sTAIModelResult, String str, STStartApiFlowStep sTStartApiFlowStep, long j, C0MHB c0mhb, Conversation conversation, C0MHC c0mhc, String str2, Continuation<? super STStartApiFlowStep$processFlow$1> continuation) {
        super(2, continuation);
        this.$service = iAIGCLoraService;
        this.$template = aIGroupItem;
        this.$loraAIModel = sTAIModelResult;
        this.$rqExt = str;
        this.this$0 = sTStartApiFlowStep;
        this.$startTime = j;
        this.$realFlowContext = c0mhb;
        this.$conversation = conversation;
        this.$flowContext = c0mhc;
        this.$contextKey = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new STStartApiFlowStep$processFlow$1(this.$service, this.$template, this.$loraAIModel, this.$rqExt, this.this$0, this.$startTime, this.$realFlowContext, this.$conversation, this.$flowContext, this.$contextKey, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.chat.shoottogether.flow.step.STStartApiFlowStep$processFlow$1$1", f = "STStartApiFlowStep.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.sdk.chat.shoottogether.flow.step.STStartApiFlowStep$processFlow$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ String $contextKey;
        public final /* synthetic */ C0MHC $flowContext;
        public final /* synthetic */ C0MHB $realFlowContext;
        public final /* synthetic */ IAIGCLoraService.MultiPortraitTaskInfo $task;
        public int label;
        public final /* synthetic */ STStartApiFlowStep this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(C0MHB c0mhb, IAIGCLoraService.MultiPortraitTaskInfo multiPortraitTaskInfo, STStartApiFlowStep sTStartApiFlowStep, C0MHC c0mhc, String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$realFlowContext = c0mhb;
            this.$task = multiPortraitTaskInfo;
            this.this$0 = sTStartApiFlowStep;
            this.$flowContext = c0mhc;
            this.$contextKey = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$realFlowContext, this.$task, this.this$0, this.$flowContext, this.$contextKey, continuation);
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
                this.$realFlowContext.LJIIIIZZ = this.$task.getTaskId();
                this.this$0.LJ((C0MHB) this.$flowContext, null, this.$contextKey);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.chat.shoottogether.flow.step.STStartApiFlowStep$processFlow$1$2", f = "STStartApiFlowStep.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.sdk.chat.shoottogether.flow.step.STStartApiFlowStep$processFlow$1$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ BaseResponse $baseResponse;
        public final /* synthetic */ String $contextKey;
        public final /* synthetic */ C0MHB $realFlowContext;
        public final /* synthetic */ IAIGCLoraService.MultiPortraitTaskInfo $task;
        public int label;
        public final /* synthetic */ STStartApiFlowStep this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(STStartApiFlowStep sTStartApiFlowStep, C0MHB c0mhb, IAIGCLoraService.MultiPortraitTaskInfo multiPortraitTaskInfo, String str, BaseResponse baseResponse, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = sTStartApiFlowStep;
            this.$realFlowContext = c0mhb;
            this.$task = multiPortraitTaskInfo;
            this.$contextKey = str;
            this.$baseResponse = baseResponse;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.this$0, this.$realFlowContext, this.$task, this.$contextKey, this.$baseResponse, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            int iIntValue;
            FragmentActivity fragmentActivityLIZ;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                STStartApiFlowStep sTStartApiFlowStep = this.this$0;
                C0MHB c0mhb = this.$realFlowContext;
                StringBuilder sb = StringBuilderCache.get();
                this.this$0.getClass();
                sb.append(FlowModuleTag.START_SHOOT_TOGETHER.getValue());
                sb.append(" create task error, taskStatus = ");
                sb.append(this.$task.getTaskStatus());
                sb.append(", taskMsg = ");
                sb.append(this.$task.getStatusMsg());
                String strRelease = StringBuilderCache.release(sb);
                String str = this.$contextKey;
                Integer statusCode = this.$task.getStatusCode();
                if (statusCode != null) {
                    iIntValue = statusCode.intValue();
                } else {
                    iIntValue = this.$baseResponse.error_code;
                }
                ApiServerException apiServerException = new ApiServerException(iIntValue);
                apiServerException.setResponse(this.$baseResponse);
                sTStartApiFlowStep.LIZJ(c0mhb, strRelease, str, apiServerException);
                if (StringExtKt.isNotNullOrEmpty(this.$task.getStatusMsg()) && (fragmentActivityLIZ = this.$realFlowContext.LIZ()) != null) {
                    DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, fragmentActivityLIZ, this.$task.getStatusMsg(), null, null, 0, false, null, false, 252, null);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        Integer statusCode;
        Object objCreateMultiPortraitTask$default = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i != 2 && i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objCreateMultiPortraitTask$default);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(objCreateMultiPortraitTask$default);
        } else {
            ResultKt.throwOnFailure(objCreateMultiPortraitTask$default);
            IAIGCLoraService iAIGCLoraService = this.$service;
            IAIGCLoraService.Business business = IAIGCLoraService.Business.IM_GROUP_CHAT;
            String styleId = this.$template.getStyleId();
            int memberCount = this.$template.getMemberCount();
            ArrayList arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf(new IAIGCLoraService.MultiPortraitModelInfo(this.$loraAIModel.getModelId(), this.$rqExt));
            String str2 = this.$rqExt;
            Map<String, String> extra = this.$template.getExtra();
            if (extra == null || (str = extra.get("lora_style_id")) == null) {
                str = "multi_people";
            }
            this.label = 1;
            objCreateMultiPortraitTask$default = IAIGCLoraService.DefaultImpls.createMultiPortraitTask$default(iAIGCLoraService, business, styleId, memberCount, arrayListArrayListOf, str2, str, null, this, 64, null);
            if (objCreateMultiPortraitTask$default == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        IAIGCLoraService.MultiPortraitTaskInfo multiPortraitTaskInfo = (IAIGCLoraService.MultiPortraitTaskInfo) objCreateMultiPortraitTask$default;
        IMModuleTag iMModuleTag = IMModuleTag.SHOOT_TOGETHER;
        StringBuilder sb = StringBuilderCache.get();
        this.this$0.getClass();
        sb.append(FlowModuleTag.START_SHOOT_TOGETHER.getValue());
        sb.append("lora createMultiPortraitTask, taskId = ");
        sb.append(multiPortraitTaskInfo.getTaskId());
        sb.append(", status = ");
        sb.append(multiPortraitTaskInfo.getTaskStatus());
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (StringExtKt.isNotNullOrEmpty(multiPortraitTaskInfo.getTaskId()) && (multiPortraitTaskInfo.getStatusCode() == null || ((statusCode = multiPortraitTaskInfo.getStatusCode()) != null && statusCode.intValue() == 0))) {
            MainCoroutineDispatcher main = Dispatchers.getMain();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$realFlowContext, multiPortraitTaskInfo, this.this$0, this.$flowContext, this.$contextKey, null);
            this.label = 2;
            if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.$startTime;
            List<InterfaceC393770FPg> list = C398700FdR.LIZ;
            C0MHB c0mhb = this.$realFlowContext;
            C398700FdR.LIZJ(c0mhb.LIZIZ, c0mhb.LIZJ, "start", false, this.$conversation.getConversationId(), ProfileManager.VERSION, this.$template.getStyleId(), "task", null, multiPortraitTaskInfo.getStatusCode(), Boxing.boxLong(jCurrentTimeMillis));
            BaseResponse baseResponse = new BaseResponse();
            baseResponse.error_code = 1000;
            Integer statusCode2 = multiPortraitTaskInfo.getStatusCode();
            if (statusCode2 != null) {
                baseResponse.status_code = statusCode2.intValue();
            }
            baseResponse.status_msg = multiPortraitTaskInfo.getStatusMsg();
            MainCoroutineDispatcher main2 = Dispatchers.getMain();
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, this.$realFlowContext, multiPortraitTaskInfo, this.$contextKey, baseResponse, null);
            this.label = 3;
            if (BuildersKt.withContext(main2, anonymousClass2, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
