package com.ss.android.ugc.aweme.im.group.impl.business.create.publc;

import X.C0MS1;
import X.C0MS2;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.GetCreatePanelInfoResponse;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS486S0200000_13;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Deferred;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.group.impl.business.create.publc.PublicGroupCreateBlockWrapper$loadEnterLimitData$1", f = "PublicGroupCreateBlockWrapper.kt", i = {}, l = {270}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class PublicGroupCreateBlockWrapper$loadEnterLimitData$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public Object L$0;
    public int label;
    public final /* synthetic */ C0MS2 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PublicGroupCreateBlockWrapper$loadEnterLimitData$1(C0MS2 c0ms2, Continuation<? super PublicGroupCreateBlockWrapper$loadEnterLimitData$1> continuation) {
        super(2, continuation);
        this.this$0 = c0ms2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PublicGroupCreateBlockWrapper$loadEnterLimitData$1(this.this$0, continuation);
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
            C0MS2 c0ms2 = this.this$0;
            this.L$0 = c0ms2;
            this.label = 1;
            SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this));
            Deferred deferredAsync$default = BuildersKt__Builders_commonKt.async$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new PublicGroupCreateBlockWrapper$loadEnterLimitData$1$result$1$deferred$1(c0ms2, null), 3, null);
            deferredAsync$default.invokeOnCompletion(new ALambdaS486S0200000_13(deferredAsync$default, (Deferred<? extends C0MS1>) safeContinuation, (Continuation<? super C0MS1>) 93));
            obj = safeContinuation.getOrThrow();
            if (obj == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(this);
            }
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        C0MS1 c0ms1 = (C0MS1) obj;
        if (c0ms1 != null && (c0ms1 instanceof GetCreatePanelInfoResponse)) {
            GetCreatePanelInfoResponse getCreatePanelInfoResponse = (GetCreatePanelInfoResponse) c0ms1;
            if (getCreatePanelInfoResponse.LJJLIIIJLJLI() != null) {
                this.this$0.LIZJ.LJIILLIIL().LJI("entry_limit_data", getCreatePanelInfoResponse.LJJLIIIJLJLI());
            }
        }
        return Unit.INSTANCE;
    }
}
