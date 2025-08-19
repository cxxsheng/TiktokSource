package com.ss.android.ugc.gamora.recorder.aicreation.multi_portrait;

import X.C2274291DtI;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.aigc.net.server.AigcLoraBusinessServerImpl;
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
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

@DebugMetadata(c = "com.ss.android.ugc.gamora.recorder.aicreation.multi_portrait.LoraMultiPortraitManagerUIComponent$retryPortraitModel$1", f = "LoraMultiPortraitManagerUIPanelComponent.kt", i = {}, l = {287, 288}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class LoraMultiPortraitManagerUIComponent$retryPortraitModel$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $modelId;
    public final /* synthetic */ long $startTime;
    public int label;
    public final /* synthetic */ LoraMultiPortraitManagerUIComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoraMultiPortraitManagerUIComponent$retryPortraitModel$1(String str, long j, LoraMultiPortraitManagerUIComponent loraMultiPortraitManagerUIComponent, Continuation<? super LoraMultiPortraitManagerUIComponent$retryPortraitModel$1> continuation) {
        super(2, continuation);
        this.$modelId = str;
        this.$startTime = j;
        this.this$0 = loraMultiPortraitManagerUIComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LoraMultiPortraitManagerUIComponent$retryPortraitModel$1(this.$modelId, this.$startTime, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.gamora.recorder.aicreation.multi_portrait.LoraMultiPortraitManagerUIComponent$retryPortraitModel$1$1", f = "LoraMultiPortraitManagerUIPanelComponent.kt", i = {}, l = {293}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.gamora.recorder.aicreation.multi_portrait.LoraMultiPortraitManagerUIComponent$retryPortraitModel$1$1, reason: invalid class name */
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
                long jCurrentTimeMillis = System.currentTimeMillis() - this.$startTime;
                String str2 = this.$modelId;
                AICreationLoraPortraitManageParams aICreationLoraPortraitManageParamsT0 = this.this$0.t0();
                if (aICreationLoraPortraitManageParamsT0 != null) {
                    str = aICreationLoraPortraitManageParamsT0.d;
                } else {
                    str = null;
                }
                aIGCMobUtils.LIZJ("retry", numBoxInt, jCurrentTimeMillis, str2, str);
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

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objLIZLLL = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(objLIZLLL);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objLIZLLL);
        } else {
            ResultKt.throwOnFailure(objLIZLLL);
            String str = this.$modelId;
            this.label = 1;
            objLIZLLL = AigcLoraBusinessServerImpl.LIZLLL(str, this);
            if (objLIZLLL == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        MainCoroutineDispatcher main = Dispatchers.getMain();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1((AiProfileTaskResponse) objLIZLLL, this.$startTime, this.$modelId, this.this$0, null);
        this.label = 2;
        if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
