package com.ss.android.ugc.aweme.playlet.playfailed;

import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.playlet.playfailed.SeriesRefreshVM$loadDetailAweme$1", f = "SeriesRefreshVM.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_11}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class SeriesRefreshVM$loadDetailAweme$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Aweme $aweme;
    public final /* synthetic */ Map<String, String> $extra;
    public final /* synthetic */ FeedParam $feedParam;
    public int label;
    public final /* synthetic */ SeriesRefreshVM this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SeriesRefreshVM$loadDetailAweme$1(SeriesRefreshVM seriesRefreshVM, Aweme aweme, FeedParam feedParam, Map<String, String> map, Continuation<? super SeriesRefreshVM$loadDetailAweme$1> continuation) {
        super(2, continuation);
        this.this$0 = seriesRefreshVM;
        this.$aweme = aweme;
        this.$feedParam = feedParam;
        this.$extra = map;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SeriesRefreshVM$loadDetailAweme$1(this.this$0, this.$aweme, this.$feedParam, this.$extra, continuation);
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
            SeriesRefreshVM seriesRefreshVM = this.this$0;
            Aweme aweme = this.$aweme;
            FeedParam feedParam = this.$feedParam;
            Map<String, String> map = this.$extra;
            ALambdaS892S0100000_8 aLambdaS892S0100000_8 = new ALambdaS892S0100000_8(seriesRefreshVM, 345);
            this.label = 1;
            seriesRefreshVM.getClass();
            Object objWithContext = BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new SeriesRefreshVM$actualLoadDetailAweme$2(aweme, seriesRefreshVM, map, aLambdaS892S0100000_8, feedParam, null), this);
            if (objWithContext != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                objWithContext = Unit.INSTANCE;
            }
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
