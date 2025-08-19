package com.ss.android.ugc.aweme.aigc;

import X.C0GFD;
import X.C1776250wDM;
import X.C1G59;
import com.ss.android.ugc.aweme.aigc.net.server.AigcProcessServerImpl;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessRequest;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcResource;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS1S0211000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.aigc.AigcAbilityServiceImpl$aigcProcess$3", f = "AigcAbilityServiceImpl.kt", i = {0}, l = {352}, m = "invokeSuspend", n = {"startTime"}, s = {"J$0"})
/* loaded from: classes2.dex */
public final class AigcAbilityServiceImpl$aigcProcess$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ AigcProcessRequest $aigcProcess;
    public final /* synthetic */ Function1<String, Unit> $callbackError;
    public final /* synthetic */ Function1<AigcProcessResponse, Unit> $callbackSuccess;
    public final /* synthetic */ C0GFD $config;
    public long J$0;
    public int label;
    public final /* synthetic */ AigcAbilityServiceImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AigcAbilityServiceImpl$aigcProcess$3(AigcProcessRequest aigcProcessRequest, C0GFD c0gfd, AigcAbilityServiceImpl aigcAbilityServiceImpl, Function1<? super String, Unit> function1, Function1<? super AigcProcessResponse, Unit> function12, Continuation<? super AigcAbilityServiceImpl$aigcProcess$3> continuation) {
        super(2, continuation);
        this.$aigcProcess = aigcProcessRequest;
        this.$config = c0gfd;
        this.this$0 = aigcAbilityServiceImpl;
        this.$callbackError = function1;
        this.$callbackSuccess = function12;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AigcAbilityServiceImpl$aigcProcess$3(this.$aigcProcess, this.$config, this.this$0, this.$callbackError, this.$callbackSuccess, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        long jCurrentTimeMillis;
        String str;
        int size;
        Object objLIZ = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                jCurrentTimeMillis = this.J$0;
                ResultKt.throwOnFailure(objLIZ);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(objLIZ);
            jCurrentTimeMillis = System.currentTimeMillis();
            boolean zAreEqual = Intrinsics.areEqual(this.$aigcProcess.getIsAsyncImpl(), Boxing.boxBoolean(true));
            C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
            if (zAreEqual) {
                str = "ai_creation_async";
            } else {
                str = "aigc_sync";
            }
            C1G59.LJII(c1776250wDM, str, "aigc_unify: start aigcProcess....");
            AigcProcessServerImpl aigcProcessServerImpl = AigcProcessServerImpl.LIZ;
            AigcProcessRequest aigcProcessRequest = this.$aigcProcess;
            C0GFD c0gfd = this.$config;
            this.J$0 = jCurrentTimeMillis;
            this.label = 1;
            objLIZ = aigcProcessServerImpl.LIZ(aigcProcessRequest, c0gfd, this);
            if (objLIZ == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        int size2 = 0;
        if (objLIZ == null) {
            AigcAbilityServiceImpl aigcAbilityServiceImpl = this.this$0;
            C0GFD c0gfd2 = this.$config;
            List<AigcResource> resourceListImpl = this.$aigcProcess.getResourceListImpl();
            if (resourceListImpl != null) {
                size = resourceListImpl.size();
            } else {
                size = 0;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            C0GFD c0gfd3 = this.$config;
            linkedHashMap.put("duration", Boxing.boxLong(System.currentTimeMillis() - jCurrentTimeMillis));
            linkedHashMap.put("error_msg", "aigc process response is null");
            Map<String, Object> mapLIZIZ = c0gfd3.LIZIZ();
            if (mapLIZIZ != null) {
                linkedHashMap.putAll(mapLIZIZ);
            }
            aigcAbilityServiceImpl.getClass();
            CreativeMonitorExperiment.LJII("tools_aigc_core_pic_to_pic", new ALambdaS1S0211000_9(size, c0gfd2, false, linkedHashMap, 0));
            this.$callbackError.invoke("aigc process response is null");
        } else {
            this.$callbackSuccess.invoke(objLIZ);
            AigcAbilityServiceImpl aigcAbilityServiceImpl2 = this.this$0;
            C0GFD c0gfd4 = this.$config;
            List<AigcResource> resourceListImpl2 = this.$aigcProcess.getResourceListImpl();
            if (resourceListImpl2 != null) {
                size2 = resourceListImpl2.size();
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            C0GFD c0gfd5 = this.$config;
            linkedHashMap2.put("duration", Boxing.boxLong(System.currentTimeMillis() - jCurrentTimeMillis));
            Map<String, Object> mapLIZIZ2 = c0gfd5.LIZIZ();
            if (mapLIZIZ2 != null) {
                linkedHashMap2.putAll(mapLIZIZ2);
            }
            aigcAbilityServiceImpl2.getClass();
            CreativeMonitorExperiment.LJII("tools_aigc_core_pic_to_pic", new ALambdaS1S0211000_9(size2, c0gfd4, true, linkedHashMap2, 0));
        }
        return Unit.INSTANCE;
    }
}
