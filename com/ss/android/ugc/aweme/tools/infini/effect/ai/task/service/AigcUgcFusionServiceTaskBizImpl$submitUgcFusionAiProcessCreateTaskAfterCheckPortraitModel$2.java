package com.ss.android.ugc.aweme.tools.infini.effect.ai.task.service;

import X.C0GJK;
import X.C0GK4;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcMedia;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.effect.ai.task.service.AigcUgcFusionServiceTaskBizImpl$submitUgcFusionAiProcessCreateTaskAfterCheckPortraitModel$2", f = "AigcUgcFusionServiceTaskBizImpl.kt", i = {}, l = {70}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class AigcUgcFusionServiceTaskBizImpl$submitUgcFusionAiProcessCreateTaskAfterCheckPortraitModel$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C0GK4>, Object> {
    public final /* synthetic */ C0GJK $callback;
    public final /* synthetic */ List<AigcMedia> $medias;
    public int label;
    public final /* synthetic */ AigcUgcFusionServiceTaskBizImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AigcUgcFusionServiceTaskBizImpl$submitUgcFusionAiProcessCreateTaskAfterCheckPortraitModel$2(AigcUgcFusionServiceTaskBizImpl aigcUgcFusionServiceTaskBizImpl, C0GJK c0gjk, List<AigcMedia> list, Continuation<? super AigcUgcFusionServiceTaskBizImpl$submitUgcFusionAiProcessCreateTaskAfterCheckPortraitModel$2> continuation) {
        super(2, continuation);
        this.this$0 = aigcUgcFusionServiceTaskBizImpl;
        this.$callback = c0gjk;
        this.$medias = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AigcUgcFusionServiceTaskBizImpl$submitUgcFusionAiProcessCreateTaskAfterCheckPortraitModel$2(this.this$0, this.$callback, this.$medias, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C0GK4> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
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
            AIGCLoraServiceTaskBizImpl aIGCLoraServiceTaskBizImpl = (AIGCLoraServiceTaskBizImpl) this.this$0.g.getValue();
            final C0GJK c0gjk = this.$callback;
            final AigcUgcFusionServiceTaskBizImpl aigcUgcFusionServiceTaskBizImpl = this.this$0;
            final List<AigcMedia> list = this.$medias;
            Function1<String, Unit> function1 = new Function1<String, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.effect.ai.task.service.AigcUgcFusionServiceTaskBizImpl$submitUgcFusionAiProcessCreateTaskAfterCheckPortraitModel$2.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX WARN: Removed duplicated region for block: B:52:0x00f8  */
                @Override // kotlin.jvm.functions.Function1
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(java.lang.String r40) throws org.json.JSONException {
                    /*
                        Method dump skipped, instructions count: 1263
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.effect.ai.task.service.AigcUgcFusionServiceTaskBizImpl$submitUgcFusionAiProcessCreateTaskAfterCheckPortraitModel$2.AnonymousClass1.invoke(java.lang.Object):java.lang.Object");
                }
            };
            this.label = 1;
            aIGCLoraServiceTaskBizImpl.getClass();
            obj = BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new AIGCLoraServiceTaskBizImpl$submitLoraAiProcessAfterCheckPortraitModel$2(aIGCLoraServiceTaskBizImpl, function1, c0gjk, null), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
