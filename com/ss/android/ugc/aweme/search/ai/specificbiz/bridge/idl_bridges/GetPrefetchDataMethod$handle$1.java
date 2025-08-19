package com.ss.android.ugc.aweme.search.ai.specificbiz.bridge.idl_bridges;

import X.C0K76;
import X.C0KUZ;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.search.ai.specificbiz.bridge.idl_bridges.GetPrefetchDataMethod$handle$1", f = "GetPrefetchDataMethod.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_13}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class GetPrefetchDataMethod$handle$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ CompletionBlock<Object> $callback;
    public final /* synthetic */ String $path;
    public final /* synthetic */ Map<String, Object> $requestParams;
    public final /* synthetic */ String $xSecurityArgusHeaderKey;
    public final /* synthetic */ String $xSecurityArgusHeaderValue;
    public int label;
    public final /* synthetic */ C0KUZ this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetPrefetchDataMethod$handle$1(CompletionBlock<Object> completionBlock, C0KUZ c0kuz, String str, Map<String, ? extends Object> map, String str2, String str3, Continuation<? super GetPrefetchDataMethod$handle$1> continuation) {
        super(2, continuation);
        this.$callback = completionBlock;
        this.this$0 = c0kuz;
        this.$path = str;
        this.$requestParams = map;
        this.$xSecurityArgusHeaderKey = str2;
        this.$xSecurityArgusHeaderValue = str3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GetPrefetchDataMethod$handle$1(this.$callback, this.this$0, this.$path, this.$requestParams, this.$xSecurityArgusHeaderKey, this.$xSecurityArgusHeaderValue, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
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
            CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
            GetPrefetchDataMethod$handle$1$result$1 getPrefetchDataMethod$handle$1$result$1 = new GetPrefetchDataMethod$handle$1$result$1(this.$path, this.$requestParams, this.$xSecurityArgusHeaderKey, this.$xSecurityArgusHeaderValue, null);
            this.label = 1;
            obj = BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, getPrefetchDataMethod$handle$1$result$1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        CompletionBlock<Object> completionBlock = this.$callback;
        getClass();
        completionBlock.onSuccess(new C0K76((String) obj), "Native Error: streamCore is null, retry request.");
        return Unit.INSTANCE;
    }
}
