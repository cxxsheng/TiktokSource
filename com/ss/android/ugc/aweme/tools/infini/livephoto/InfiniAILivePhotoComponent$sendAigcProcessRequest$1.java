package com.ss.android.ugc.aweme.tools.infini.livephoto;

import X.C0GIZ;
import X.C0GK0;
import X.C2268221DjV;
import X.C416740GFp;
import X.C416880GGd;
import X.C416920GGh;
import X.C417370GIa;
import X.C417520GIp;
import X.C500380Jd3;
import X.C765500Tth;
import X.InterfaceC741680SwN;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCLoadingSceneDisplay;
import com.ss.android.ugc.aweme.aigc.model.AigcAsyncProcessResponseJson;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessResponse;
import com.ss.android.ugc.aweme.property.AILivePhotoWsSwitch;
import com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueServiceImpl;
import com.ss.android.ugc.aweme.setting.SupportUnifyAIGCEditLoadingUGCLoraConsuming;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcLivePhotoInfo;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.network.factory.CreativeNetworkFactory;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS232S0300000_9;
import kotlin.jvm.internal.ALambdaS72S0100100_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.livephoto.InfiniAILivePhotoComponent$sendAigcProcessRequest$1", f = "InfiniAILivePhotoComponent.kt", i = {}, l = {495}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class InfiniAILivePhotoComponent$sendAigcProcessRequest$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ InterfaceC741680SwN $pack;
    public int label;
    public final /* synthetic */ InfiniAILivePhotoComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniAILivePhotoComponent$sendAigcProcessRequest$1(InfiniAILivePhotoComponent infiniAILivePhotoComponent, InterfaceC741680SwN interfaceC741680SwN, Continuation<? super InfiniAILivePhotoComponent$sendAigcProcessRequest$1> continuation) {
        super(2, continuation);
        this.this$0 = infiniAILivePhotoComponent;
        this.$pack = interfaceC741680SwN;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InfiniAILivePhotoComponent$sendAigcProcessRequest$1(this.this$0, this.$pack, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r14v6, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r18v0, types: [com.ss.android.ugc.aweme.aicreation.AiGenerationTaskMediaEnum] */
    /* JADX WARN: Type inference failed for: r19v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r20v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r21v0, types: [com.ss.android.ugc.effectmanager.effect.model.Effect] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [X.0GGh] */
    /* JADX WARN: Type inference failed for: r2v6, types: [X.0GGh] */
    /* JADX WARN: Type inference failed for: r3v1, types: [com.ss.android.ugc.aweme.tools.infini.livephoto.InfiniAILivePhotoComponent] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String draftDirFilePath;
        ?? LIZ;
        Object objBoxInt;
        String taskIdImpl;
        String effectId;
        String name;
        long livePhotoConsuming;
        Effect effect;
        Effect effect2;
        Object orThrow = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        String str = null;
        str = null;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(orThrow);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(orThrow);
            InfiniAILivePhotoComponent infiniAILivePhotoComponent = this.this$0;
            this.label = 1;
            infiniAILivePhotoComponent.getClass();
            SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this));
            InfiniClipOriginalData infiniClipOriginalData = (InfiniClipOriginalData) CollectionsKt___CollectionsKt.firstOrNull((List) infiniAILivePhotoComponent.A0().r5().getData().getOriginDataList());
            if (infiniClipOriginalData != null && (draftDirFilePath = infiniClipOriginalData.getDraftDirFilePath()) != null && draftDirFilePath.length() != 0) {
                str = null;
                BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault()), null, null, new InfiniAILivePhotoComponent$sendAIProcessResponse$2$1(infiniAILivePhotoComponent, draftDirFilePath, safeContinuation, null), 3, null);
            } else {
                Result.m1866constructorimpl(null);
                safeContinuation.resumeWith(null);
            }
            orThrow = safeContinuation.getOrThrow();
            if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(this);
            }
            if (orThrow == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        AigcProcessResponse aigcProcessResponse = (AigcProcessResponse) orThrow;
        if (aigcProcessResponse != null && aigcProcessResponse.getStatusCodeImpl() == 0 && (taskIdImpl = aigcProcessResponse.getTaskIdImpl()) != null && taskIdImpl.length() != 0) {
            InfiniAILivePhotoComponent infiniAILivePhotoComponent2 = this.this$0;
            C416920GGh c416920GGhLIZ = C416880GGd.LIZ(aigcProcessResponse);
            KProperty<Object>[] kPropertyArr = InfiniAILivePhotoComponent.F;
            if (!NetworkUtils.isNetworkAvailable(C765500Tth.LIZIZ())) {
                infiniAILivePhotoComponent2.x0(c416920GGhLIZ);
                infiniAILivePhotoComponent2.I0("[sendAigcProcessRequest] network not available, abort query");
                return Unit.INSTANCE;
            }
            AICreationQueueServiceImpl aICreationQueueServiceImplLJJLIL = C2268221DjV.LIZ().LJJLIL();
            AigcLivePhotoInfo aigcLivePhotoInfoLJJIIJ = CreationReviewerExtKt.LJJIIJ(this.this$0.getCreationData());
            String str2 = "";
            if (aigcLivePhotoInfoLJJIIJ == null || (effect2 = aigcLivePhotoInfoLJJIIJ.getEffect()) == null || (effectId = effect2.getEffectId()) == null) {
                effectId = "";
            }
            AigcLivePhotoInfo aigcLivePhotoInfoLJJIIJ2 = CreationReviewerExtKt.LJJIIJ(this.this$0.getCreationData());
            if (aigcLivePhotoInfoLJJIIJ2 == null || (effect = aigcLivePhotoInfoLJJIIJ2.getEffect()) == null || (name = effect.getName()) == null) {
                name = "";
            }
            String taskIdImpl2 = aigcProcessResponse.getTaskIdImpl();
            if (taskIdImpl2 != null) {
                str2 = taskIdImpl2;
            }
            String creationId = this.this$0.getCreationData().getEditContextModel().getCreationId();
            if (creationId == null) {
                creationId = C500380Jd3.LIZ();
            }
            aICreationQueueServiceImplLJJLIL.startTask(new AICreationTaskInfo(effectId, name, str2, 1, creationId, 6, str, str, 0L, str, str, str, str, str, str, 0, 0, false, 16777152));
            String respJsonImpl = aigcProcessResponse.getRespJsonImpl();
            ?? BoxInt = str;
            if (respJsonImpl != null) {
                AigcAsyncProcessResponseJson aigcAsyncProcessResponseJson = (AigcAsyncProcessResponseJson) GsonProtectorUtils.fromJson(CreativeNetworkFactory.LIZLLL(), respJsonImpl, AigcAsyncProcessResponseJson.class);
                BoxInt = str;
                if (aigcAsyncProcessResponseJson != null) {
                    BoxInt = Boxing.boxInt(aigcAsyncProcessResponseJson.getWaitingMinutes());
                }
            }
            if (BoxInt != 0 && BoxInt.intValue() != -1) {
                livePhotoConsuming = BoxInt.intValue() * 60 * 1000;
            } else {
                livePhotoConsuming = (SupportUnifyAIGCEditLoadingUGCLoraConsuming.INSTANCE.getConfig().getLivePhotoConsuming() / 1000) / 60;
            }
            InfiniAILivePhotoComponent infiniAILivePhotoComponent3 = this.this$0;
            infiniAILivePhotoComponent3.getClass();
            C417520GIp.LIZ(new ALambdaS72S0100100_9(infiniAILivePhotoComponent3, livePhotoConsuming, 3));
            CreationReviewerExtKt.e0(this.this$0.getCreationData(), new ALambdaS232S0300000_9(this.$pack, aigcProcessResponse, this.this$0, 95));
            InfiniAILivePhotoComponent infiniAILivePhotoComponent4 = this.this$0;
            C416920GGh c416920GGhLIZ2 = C416880GGd.LIZ(aigcProcessResponse);
            if (!NetworkUtils.isNetworkAvailable(C765500Tth.LIZIZ())) {
                infiniAILivePhotoComponent4.x0(c416920GGhLIZ2);
                infiniAILivePhotoComponent4.I0("[sendAigcProcessRequest] network not available, abort query");
                return Unit.INSTANCE;
            }
            C0GK0 c0gk0D0 = this.this$0.D0();
            if (c0gk0D0 != null) {
                String taskIdImpl3 = aigcProcessResponse.getTaskIdImpl();
                Intrinsics.checkNotNull(taskIdImpl3);
                c0gk0D0.I70(new C0GIZ(taskIdImpl3, Boxing.boxLong(System.currentTimeMillis()), Boxing.boxBoolean(true), null, this.this$0.B0(), new C417370GIa(((Boolean) AILivePhotoWsSwitch.LIZ.getValue()).booleanValue(), 3), C416740GFp.LIZIZ, UnifyAIGCLoadingSceneDisplay.PROP, new ALambdaS893S0100000_9(this.this$0, 958), new ALambdaS893S0100000_9(this.this$0, 959)));
            }
            this.this$0.P0();
            this.this$0.T0();
            this.this$0.Q0();
            return Unit.INSTANCE;
        }
        ?? r3 = this.this$0;
        if (aigcProcessResponse != null) {
            LIZ = C416880GGd.LIZ(aigcProcessResponse);
        } else {
            LIZ = str;
        }
        r3.x0(LIZ);
        InfiniAILivePhotoComponent infiniAILivePhotoComponent5 = this.this$0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendAigcProcessRequest fail, statusCode: ");
        if (aigcProcessResponse != null) {
            objBoxInt = Boxing.boxInt(aigcProcessResponse.getStatusCodeImpl());
        } else {
            objBoxInt = str;
        }
        sb.append(objBoxInt);
        sb.append(", taskId: ");
        String taskIdImpl4 = str;
        if (aigcProcessResponse != null) {
            taskIdImpl4 = aigcProcessResponse.getTaskIdImpl();
        }
        sb.append(taskIdImpl4);
        infiniAILivePhotoComponent5.I0(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }
}
