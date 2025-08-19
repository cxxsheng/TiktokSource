package com.ss.android.ugc.aweme.container.common.fragment;

import X.C997300bwz;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.basic.session.NearbyAppSessionManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.bizmodule.common.userdatacollect.UserDataCollectApi;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.container.common.fragment.NearbyContainerFragment$sendUserDataCollect$1", f = "NearbyContainerFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class NearbyContainerFragment$sendUserDataCollect$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $enterFrom;
    public final /* synthetic */ NearbyPageType $pageType;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NearbyContainerFragment$sendUserDataCollect$1(String str, NearbyPageType nearbyPageType, Continuation<? super NearbyContainerFragment$sendUserDataCollect$1> continuation) {
        super(2, continuation);
        this.$enterFrom = str;
        this.$pageType = nearbyPageType;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NearbyContainerFragment$sendUserDataCollect$1(this.$enterFrom, this.$pageType, continuation);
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
            try {
                UserDataCollectApi.UserDataCollectRetrofitApi value = UserDataCollectApi.LIZ.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                com.bytedance.ies.ugc.aha.util.coroutines.ResultKt.LIZIZ(value.requestUserDataCollect(this.$enterFrom, C997300bwz.LIZIZ(this.$pageType), "enter_tab", NearbyAppSessionManager.LIZ()));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.con.com.fra.NearbyContainerFragment$sendUserDataCollect$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
