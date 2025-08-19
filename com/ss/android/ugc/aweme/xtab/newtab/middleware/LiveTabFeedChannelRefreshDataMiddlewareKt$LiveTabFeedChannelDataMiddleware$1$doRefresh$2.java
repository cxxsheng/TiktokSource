package com.ss.android.ugc.aweme.xtab.newtab.middleware;

import X.C0APH;
import X.C0M4N;
import X.C933160aHX;
import X.C933170aHY;
import X.C933520aI7;
import X.C933560aIB;
import com.ss.android.ugc.aweme.xtab.newtab.viewmodel.RefreshType;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS245S0300000_22;
import kotlin.jvm.internal.ALambdaS32S0500000_22;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.xtab.newtab.middleware.LiveTabFeedChannelRefreshDataMiddlewareKt$LiveTabFeedChannelDataMiddleware$1$doRefresh$2", f = "LiveTabFeedChannelRefreshDataMiddleware.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes16.dex */
public final class LiveTabFeedChannelRefreshDataMiddlewareKt$LiveTabFeedChannelDataMiddleware$1$doRefresh$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C933520aI7 $action;
    public final /* synthetic */ C0APH $curTabItem;
    public final /* synthetic */ C933160aHX $data;
    public final /* synthetic */ C0M4N $dispatcher;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ LiveTabFeedChannelRefreshDataMiddlewareKt$LiveTabFeedChannelDataMiddleware$1 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveTabFeedChannelRefreshDataMiddlewareKt$LiveTabFeedChannelDataMiddleware$1$doRefresh$2(LiveTabFeedChannelRefreshDataMiddlewareKt$LiveTabFeedChannelDataMiddleware$1 liveTabFeedChannelRefreshDataMiddlewareKt$LiveTabFeedChannelDataMiddleware$1, C933160aHX c933160aHX, C933520aI7 c933520aI7, C0M4N c0m4n, C0APH c0aph, Continuation<? super LiveTabFeedChannelRefreshDataMiddlewareKt$LiveTabFeedChannelDataMiddleware$1$doRefresh$2> continuation) {
        super(2, continuation);
        this.this$0 = liveTabFeedChannelRefreshDataMiddlewareKt$LiveTabFeedChannelDataMiddleware$1;
        this.$data = c933160aHX;
        this.$action = c933520aI7;
        this.$dispatcher = c0m4n;
        this.$curTabItem = c0aph;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        LiveTabFeedChannelRefreshDataMiddlewareKt$LiveTabFeedChannelDataMiddleware$1$doRefresh$2 liveTabFeedChannelRefreshDataMiddlewareKt$LiveTabFeedChannelDataMiddleware$1$doRefresh$2 = new LiveTabFeedChannelRefreshDataMiddlewareKt$LiveTabFeedChannelDataMiddleware$1$doRefresh$2(this.this$0, this.$data, this.$action, this.$dispatcher, this.$curTabItem, continuation);
        liveTabFeedChannelRefreshDataMiddlewareKt$LiveTabFeedChannelDataMiddleware$1$doRefresh$2.L$0 = obj;
        return liveTabFeedChannelRefreshDataMiddlewareKt$LiveTabFeedChannelDataMiddleware$1$doRefresh$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            LiveTabFeedChannelRefreshDataMiddlewareKt$LiveTabFeedChannelDataMiddleware$1 liveTabFeedChannelRefreshDataMiddlewareKt$LiveTabFeedChannelDataMiddleware$1 = this.this$0;
            C933160aHX c933160aHX = this.$data;
            liveTabFeedChannelRefreshDataMiddlewareKt$LiveTabFeedChannelDataMiddleware$1.getClass();
            C933170aHY c933170aHYLIZJ = LiveTabFeedChannelRefreshDataMiddlewareKt$LiveTabFeedChannelDataMiddleware$1.LIZJ(c933160aHX);
            if (C933560aIB.LJ != null) {
                z = true;
            } else {
                z = false;
            }
            RefreshType refreshType = null;
            Job jobLaunchIn = FlowKt.launchIn(com.bytedance.ies.ugc.aha.util.coroutines.ResultKt.LJFF(com.bytedance.ies.ugc.aha.util.coroutines.ResultKt.LJI(FlowKt.onStart(this.this$0.LIZIZ.LIZ(c933170aHYLIZJ, this.$action), new LiveTabFeedChannelRefreshDataMiddlewareKt$LiveTabFeedChannelDataMiddleware$1$doRefresh$2$tempJob$1(this.$action, c933170aHYLIZJ, z, this.this$0, this.$data, this.$dispatcher, null)), new ALambdaS32S0500000_22(this.$action, this.this$0, this.$curTabItem, this.$dispatcher, this.$data, 6)), new ALambdaS245S0300000_22(this.this$0, this.$dispatcher, this.$action, 42)), coroutineScope);
            C933520aI7 c933520aI7 = this.$action;
            RefreshType refreshType2 = null;
            if (c933520aI7 != null) {
                refreshType = c933520aI7.LIZIZ;
            }
            if (refreshType == RefreshType.FULL) {
                this.this$0.LIZLLL = jobLaunchIn;
            } else {
                if (c933520aI7 != null) {
                    refreshType2 = c933520aI7.LIZIZ;
                }
                if (refreshType2 == RefreshType.REVISIT) {
                    this.this$0.LJ = jobLaunchIn;
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
