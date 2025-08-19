package com.ss.android.ugc.aweme.im.group.impl.business.create.publc;

import X.C097D;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.GroupActionCheckResponse;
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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS477S0200000_4;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Deferred;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.group.impl.business.create.publc.PublicGroupCreateDataLoader$loadGroupPageData$1", f = "PublicGroupCreateDataLoader.kt", i = {}, l = {60}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class PublicGroupCreateDataLoader$loadGroupPageData$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function1<GroupActionCheckResponse, Unit> $callback;
    public final /* synthetic */ Integer $checkSource;
    public final /* synthetic */ Integer $groupType;
    public Object L$0;
    public Object L$1;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PublicGroupCreateDataLoader$loadGroupPageData$1(Function1<? super GroupActionCheckResponse, Unit> function1, Integer num, Integer num2, Continuation<? super PublicGroupCreateDataLoader$loadGroupPageData$1> continuation) {
        super(2, continuation);
        this.$callback = function1;
        this.$checkSource = num;
        this.$groupType = num2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PublicGroupCreateDataLoader$loadGroupPageData$1(this.$callback, this.$checkSource, this.$groupType, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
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
            Integer num = this.$checkSource;
            Integer num2 = this.$groupType;
            this.L$0 = num;
            this.L$1 = num2;
            this.label = 1;
            SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this));
            Deferred deferredAsync$default = BuildersKt__Builders_commonKt.async$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new PublicGroupCreateDataLoader$loadGroupPageData$1$result$1$deferred$1(num, num2, null), 3, null);
            deferredAsync$default.invokeOnCompletion(new ALambdaS477S0200000_4(deferredAsync$default, (Deferred<? extends C097D>) safeContinuation, (Continuation<? super C097D>) 40));
            obj = safeContinuation.getOrThrow();
            if (obj == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(this);
            }
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        if (obj instanceof GroupActionCheckResponse) {
            this.$callback.invoke(obj);
        }
        return Unit.INSTANCE;
    }
}
