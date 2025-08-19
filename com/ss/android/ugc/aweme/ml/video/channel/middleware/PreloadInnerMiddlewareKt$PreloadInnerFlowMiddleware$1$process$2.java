package com.ss.android.ugc.aweme.ml.video.channel.middleware;

import X.C23655098o;
import androidx.core.view.MotionEventCompat;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.video.channel.inner.manager.InnerCacheManager;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.ml.video.channel.middleware.PreloadInnerMiddlewareKt$PreloadInnerFlowMiddleware$1$process$2", f = "PreloadInnerMiddleware.kt", i = {}, l = {MotionEventCompat.AXIS_TILT}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class PreloadInnerMiddlewareKt$PreloadInnerFlowMiddleware$1$process$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C23655098o $action;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreloadInnerMiddlewareKt$PreloadInnerFlowMiddleware$1$process$2(C23655098o c23655098o, Continuation<? super PreloadInnerMiddlewareKt$PreloadInnerFlowMiddleware$1$process$2> continuation) {
        super(2, continuation);
        this.$action = c23655098o;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PreloadInnerMiddlewareKt$PreloadInnerFlowMiddleware$1$process$2(this.$action, continuation);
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
            List<? extends Aweme> list = InnerCacheManager.LIZ;
            Aweme aweme = this.$action.LIZ;
            this.label = 1;
            if (InnerCacheManager.LIZLLL(aweme, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
