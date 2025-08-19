package com.ss.android.ugc.aweme.follow.preload.player;

import X.C20091713ce;
import X.C20136013jn;
import X.C20136213jp;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.follow.preload.player.FollowPreloadPlaySessionManager$registerPlayerEvents$1", f = "FollowPreloadPlaySessionManager.kt", i = {}, l = {110}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes28.dex */
public final class FollowPreloadPlaySessionManager$registerPlayerEvents$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C20136013jn $preparedCallback;
    public final /* synthetic */ C20136213jp $renderCallback;
    public final /* synthetic */ String $sourceId;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FollowPreloadPlaySessionManager$registerPlayerEvents$1(String str, C20136013jn c20136013jn, C20136213jp c20136213jp, Continuation<? super FollowPreloadPlaySessionManager$registerPlayerEvents$1> continuation) {
        super(2, continuation);
        this.$sourceId = str;
        this.$preparedCallback = c20136013jn;
        this.$renderCallback = c20136213jp;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FollowPreloadPlaySessionManager$registerPlayerEvents$1(this.$sourceId, this.$preparedCallback, this.$renderCallback, continuation);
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
            this.label = 1;
            if (DelayKt.delay(ImSdkSlowDbOpCostLimitSettings.DEFAULT, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        C20091713ce c20091713ce = C20091713ce.LJIJI;
        c20091713ce.LIZIZ.LIZLLL(this.$sourceId, this.$preparedCallback);
        c20091713ce.LIZJ.LIZLLL(this.$sourceId, this.$renderCallback);
        return Unit.INSTANCE;
    }
}
