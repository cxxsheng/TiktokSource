package com.ss.android.ugc.aweme.aigc;

import X.C0GFD;
import X.C0GFW;
import X.C0GHA;
import X.C1G59;
import X.C2268221DjV;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.port.in.common.AigcRequestOptions;
import com.ss.android.ugc.aweme.shortvideo.aigc.monitor.AIGCPerfMonitor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS89S0400000_9;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.aigc.AigcTaskServiceImpl$uploadPathsTaskIfNeed$2$1", f = "AigcTaskServiceImpl.kt", i = {0, 0}, l = {666}, m = "invokeSuspend", n = {"abilityService", "filePaths"}, s = {"L$0", "L$1"})
/* loaded from: classes2.dex */
public final class AigcTaskServiceImpl$uploadPathsTaskIfNeed$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C0GFD $config;
    public final /* synthetic */ Continuation<List<String>> $continuation;
    public final /* synthetic */ AigcRequestOptions $requestOptions;
    public final /* synthetic */ List<LocalAigcResource> $resourceList;
    public final /* synthetic */ CoroutineScope $scope;
    public Object L$0;
    public Object L$1;
    public int label;
    public final /* synthetic */ AigcTaskServiceImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AigcTaskServiceImpl$uploadPathsTaskIfNeed$2$1(AigcRequestOptions aigcRequestOptions, AigcTaskServiceImpl aigcTaskServiceImpl, List<LocalAigcResource> list, CoroutineScope coroutineScope, C0GFD c0gfd, Continuation<? super List<String>> continuation, Continuation<? super AigcTaskServiceImpl$uploadPathsTaskIfNeed$2$1> continuation2) {
        super(2, continuation2);
        this.$requestOptions = aigcRequestOptions;
        this.this$0 = aigcTaskServiceImpl;
        this.$resourceList = list;
        this.$scope = coroutineScope;
        this.$config = c0gfd;
        this.$continuation = continuation;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AigcTaskServiceImpl$uploadPathsTaskIfNeed$2$1(this.$requestOptions, this.this$0, this.$resourceList, this.$scope, this.$config, this.$continuation, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v5, types: [java.util.List] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C0GHA c0ghaLIZIZ;
        C0GFW c0gfw;
        ArrayList arrayList;
        Object objLIZ = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ?? r9 = (List) this.L$1;
                C0GHA c0gha = (C0GHA) this.L$0;
                ResultKt.throwOnFailure(objLIZ);
                c0ghaLIZIZ = c0gha;
                arrayList = r9;
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(objLIZ);
            c0ghaLIZIZ = C2268221DjV.LIZ().LJJJI().LIZIZ();
            AigcRequestOptions aigcRequestOptions = this.$requestOptions;
            if (aigcRequestOptions != null) {
                c0gfw = aigcRequestOptions.LIZ;
            } else {
                c0gfw = null;
            }
            AIGCPerfMonitor aIGCPerfMonitor = AIGCPerfMonitor.LIZ;
            AIGCPerfMonitor.LIZ.stepStartAndReport("tools_aigc_core_ai_process_all", "upload", null, new ALambdaS893S0100000_9(aigcRequestOptions, 59));
            AigcTaskServiceImpl aigcTaskServiceImpl = this.this$0;
            List<LocalAigcResource> list = this.$resourceList;
            aigcTaskServiceImpl.getClass();
            arrayList = new ArrayList();
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    String path = ((LocalAigcResource) it.next()).getPath();
                    if (path != null) {
                        arrayList.add(path);
                    }
                }
            }
            if (c0gfw != null) {
                C0GFD c0gfd = this.$config;
                List<LocalAigcResource> list2 = this.$resourceList;
                this.L$0 = c0ghaLIZIZ;
                this.L$1 = arrayList;
                this.label = 1;
                objLIZ = c0gfw.LIZ(c0gfd, list2, this);
                c0ghaLIZIZ = c0ghaLIZIZ;
                arrayList = arrayList;
                if (objLIZ == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            C1G59.LJIILJJIL(ToolsLogBusiness.AigcCore.INSTANCE, "aigc_unify", "pre-upload upload by default");
            c0ghaLIZIZ.LJIILLIIL(this.$config, arrayList, new ALambdaS89S0400000_9(this.this$0, (AigcTaskServiceImpl) arrayList, (List<String>) this.$requestOptions, (AigcRequestOptions) this.$continuation, (Continuation<? super List<String>>) 0), new ALambdaS89S0400000_9(this.this$0, (AigcTaskServiceImpl) arrayList, (List<String>) this.$requestOptions, (AigcRequestOptions) this.$continuation, (Continuation<? super List<String>>) 1));
            return Unit.INSTANCE;
        }
        ToolsLogBusiness.AigcCore aigcCore = ToolsLogBusiness.AigcCore.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pre-upload = ");
        sb.append(objLIZ);
        C1G59.LJIILJJIL(aigcCore, "aigc_unify", StringBuilderCache.release(sb));
        if (objLIZ != null) {
            AigcTaskServiceImpl aigcTaskServiceImpl2 = this.this$0;
            AigcRequestOptions aigcRequestOptions2 = this.$requestOptions;
            aigcTaskServiceImpl2.getClass();
            AIGCPerfMonitor aIGCPerfMonitor2 = AIGCPerfMonitor.LIZ;
            AIGCPerfMonitor.LIZ.stepEndAndReport("tools_aigc_core_ai_process_all", "upload", null, new AigcTaskServiceImpl$monitorUploadEnd$1(aigcTaskServiceImpl2, arrayList, 0, 0, 1, aigcRequestOptions2));
            Continuation<List<String>> continuation = this.$continuation;
            Result.m1866constructorimpl(objLIZ);
            continuation.resumeWith(objLIZ);
            return Unit.INSTANCE;
        }
        C1G59.LJIILJJIL(ToolsLogBusiness.AigcCore.INSTANCE, "aigc_unify", "pre-upload upload by default");
        c0ghaLIZIZ.LJIILLIIL(this.$config, arrayList, new ALambdaS89S0400000_9(this.this$0, (AigcTaskServiceImpl) arrayList, (List<String>) this.$requestOptions, (AigcRequestOptions) this.$continuation, (Continuation<? super List<String>>) 0), new ALambdaS89S0400000_9(this.this$0, (AigcTaskServiceImpl) arrayList, (List<String>) this.$requestOptions, (AigcRequestOptions) this.$continuation, (Continuation<? super List<String>>) 1));
        return Unit.INSTANCE;
    }
}
