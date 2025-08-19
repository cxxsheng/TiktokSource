package com.ss.android.ugc.aweme.xtab.newtab.middleware;

import X.C0APH;
import X.C0M4N;
import X.C932530aGW;
import X.C933160aHX;
import X.C933170aHY;
import X.C933520aI7;
import X.C933560aIB;
import com.ss.android.ugc.aweme.xtab.newtab.viewmodel.RequestSourceType;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS100S0400000_22;
import kotlin.jvm.internal.ALambdaS25S0600000_22;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.xtab.newtab.middleware.LiveTabFeedChannelRefreshDataMiddlewareKt$LiveTabFeedChannelDataMiddleware$1$doRefreshFeed$1", f = "LiveTabFeedChannelRefreshDataMiddleware.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes16.dex */
public final class LiveTabFeedChannelRefreshDataMiddlewareKt$LiveTabFeedChannelDataMiddleware$1$doRefreshFeed$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C933520aI7 $action;
    public final /* synthetic */ C0APH $curTabItem;
    public final /* synthetic */ C933160aHX $data;
    public final /* synthetic */ C0M4N $dispatcher;
    public final /* synthetic */ Function3<RequestSourceType, Boolean, Boolean, Unit> $invokeCompletion;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ LiveTabFeedChannelRefreshDataMiddlewareKt$LiveTabFeedChannelDataMiddleware$1 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public LiveTabFeedChannelRefreshDataMiddlewareKt$LiveTabFeedChannelDataMiddleware$1$doRefreshFeed$1(LiveTabFeedChannelRefreshDataMiddlewareKt$LiveTabFeedChannelDataMiddleware$1 liveTabFeedChannelRefreshDataMiddlewareKt$LiveTabFeedChannelDataMiddleware$1, C933160aHX c933160aHX, C933520aI7 c933520aI7, C0M4N c0m4n, C0APH c0aph, Function3<? super RequestSourceType, ? super Boolean, ? super Boolean, Unit> function3, Continuation<? super LiveTabFeedChannelRefreshDataMiddlewareKt$LiveTabFeedChannelDataMiddleware$1$doRefreshFeed$1> continuation) {
        super(2, continuation);
        this.this$0 = liveTabFeedChannelRefreshDataMiddlewareKt$LiveTabFeedChannelDataMiddleware$1;
        this.$data = c933160aHX;
        this.$action = c933520aI7;
        this.$dispatcher = c0m4n;
        this.$curTabItem = c0aph;
        this.$invokeCompletion = function3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        LiveTabFeedChannelRefreshDataMiddlewareKt$LiveTabFeedChannelDataMiddleware$1$doRefreshFeed$1 liveTabFeedChannelRefreshDataMiddlewareKt$LiveTabFeedChannelDataMiddleware$1$doRefreshFeed$1 = new LiveTabFeedChannelRefreshDataMiddlewareKt$LiveTabFeedChannelDataMiddleware$1$doRefreshFeed$1(this.this$0, this.$data, this.$action, this.$dispatcher, this.$curTabItem, this.$invokeCompletion, continuation);
        liveTabFeedChannelRefreshDataMiddlewareKt$LiveTabFeedChannelDataMiddleware$1$doRefreshFeed$1.L$0 = obj;
        return liveTabFeedChannelRefreshDataMiddlewareKt$LiveTabFeedChannelDataMiddleware$1$doRefreshFeed$1;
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
            C932530aGW.LJ(this.this$0.LIZ, "doRefresh split feed");
            LiveTabFeedChannelRefreshDataMiddlewareKt$LiveTabFeedChannelDataMiddleware$1 liveTabFeedChannelRefreshDataMiddlewareKt$LiveTabFeedChannelDataMiddleware$1 = this.this$0;
            C933160aHX c933160aHX = this.$data;
            liveTabFeedChannelRefreshDataMiddlewareKt$LiveTabFeedChannelDataMiddleware$1.getClass();
            C933170aHY c933170aHYLIZJ = LiveTabFeedChannelRefreshDataMiddlewareKt$LiveTabFeedChannelDataMiddleware$1.LIZJ(c933160aHX);
            if (C933560aIB.LJ != null) {
                z = true;
            } else {
                z = false;
            }
            this.this$0.LJFF = FlowKt.launchIn(com.bytedance.ies.ugc.aha.util.coroutines.ResultKt.LJFF(com.bytedance.ies.ugc.aha.util.coroutines.ResultKt.LJI(FlowKt.onStart(this.this$0.LIZIZ.LIZ(c933170aHYLIZJ, this.$action), new LiveTabFeedChannelRefreshDataMiddlewareKt$LiveTabFeedChannelDataMiddleware$1$doRefreshFeed$1$feedRefreshJob$1(this.$action, c933170aHYLIZJ, z, this.this$0, this.$data, this.$dispatcher, null)), new ALambdaS25S0600000_22(this.this$0, (LiveTabFeedChannelRefreshDataMiddlewareKt$LiveTabFeedChannelDataMiddleware$1) this.$curTabItem, (C0APH) this.$dispatcher, (C0M4N) this.$data, (C933160aHX) this.$action, (C933520aI7) this.$invokeCompletion, (Function3<? super RequestSourceType, ? super Boolean, ? super Boolean, Unit>) 3)), new ALambdaS100S0400000_22(this.this$0, (LiveTabFeedChannelRefreshDataMiddlewareKt$LiveTabFeedChannelDataMiddleware$1) this.$dispatcher, (C0M4N) this.$action, (C933520aI7) this.$invokeCompletion, (Function3<? super RequestSourceType, ? super Boolean, ? super Boolean, Unit>) 15)), coroutineScope);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
