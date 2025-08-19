package com.ss.android.ugc.aweme.trends.collect;

import android.content.Context;
import com.bytedance.ies.ugc.aweme.category.utils.CoroutinesUtilsKt;
import com.bytedance.ies.ugc.aweme.category.utils.LogLevel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.ICreativeUIKitService;
import com.ss.android.ugc.aweme.services.external.IInfoService;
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
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.trends.collect.TrendsCollectResultUtils$showCollectResultToast$1", f = "TrendsCollectResultUtils.kt", i = {}, l = {125}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class TrendsCollectResultUtils$showCollectResultToast$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Context $context;
    public final /* synthetic */ int $msgId;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrendsCollectResultUtils$showCollectResultToast$1(Context context, int i, Continuation<? super TrendsCollectResultUtils$showCollectResultToast$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$msgId = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TrendsCollectResultUtils$showCollectResultToast$1(this.$context, this.$msgId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objLJIILJJIL;
        IInfoService iInfoServiceInfoService;
        ICreativeUIKitService iCreativeUIKitServiceUiKitService;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        Object obj2 = null;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
                objLJIILJJIL = ((Result) obj).m1875unboximpl();
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            ALambdaS893S0100000_9 aLambdaS893S0100000_9 = new ALambdaS893S0100000_9((AsyncService) IExternalService.Companion.asyncSpi(null), 1020);
            this.label = 1;
            objLJIILJJIL = CoroutinesUtilsKt.LJIILJJIL(this, aLambdaS893S0100000_9);
            if (objLJIILJJIL == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objLJIILJJIL);
        if (thM1869exceptionOrNullimpl != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AsyncService ");
            sb.append(Reflection.getOrCreateKotlinClass(IExternalService.class).getQualifiedName());
            String strRelease = StringBuilderCache.release(sb);
            LogLevel logLevel = LogLevel.VERBOSE;
            EnsureManager.ensureNotReachHere(thM1869exceptionOrNullimpl, "CategoryServices: " + strRelease);
        }
        if (!Result.m1872isFailureimpl(objLJIILJJIL)) {
            obj2 = objLJIILJJIL;
        }
        IExternalService iExternalService = (IExternalService) obj2;
        if (iExternalService != null && (iInfoServiceInfoService = iExternalService.infoService()) != null && (iCreativeUIKitServiceUiKitService = iInfoServiceInfoService.uiKitService()) != null) {
            iCreativeUIKitServiceUiKitService.showToast(this.$context, this.$msgId);
        }
        return Unit.INSTANCE;
    }
}
