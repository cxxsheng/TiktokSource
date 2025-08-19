package com.ss.android.ugc.aweme.xtab.newtab.middleware;

import X.C09I5;
import X.C0APH;
import X.C0M4N;
import X.C933160aHX;
import X.C933170aHY;
import X.C933520aI7;
import X.C933550aIA;
import X.C933660aIL;
import X.InterfaceC933700aIP;
import android.os.SystemClock;
import com.ss.android.ugc.aweme.xtab.newtab.response.LiveTabFeedChannelResponse;
import com.ss.android.ugc.aweme.xtab.newtab.viewmodel.RefreshMethod;
import com.ss.android.ugc.aweme.xtab.newtab.viewmodel.RefreshType;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.ss.android.ugc.aweme.xtab.newtab.middleware.LiveTabFeedChannelRefreshDataMiddlewareKt$LiveTabFeedChannelDataMiddleware$1$doRefresh$2$tempJob$1", f = "LiveTabFeedChannelRefreshDataMiddleware.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes16.dex */
public final class LiveTabFeedChannelRefreshDataMiddlewareKt$LiveTabFeedChannelDataMiddleware$1$doRefresh$2$tempJob$1 extends SuspendLambda implements Function2<FlowCollector<? super C09I5<? extends LiveTabFeedChannelResponse>>, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C933520aI7 $action;
    public final /* synthetic */ C933160aHX $data;
    public final /* synthetic */ C0M4N $dispatcher;
    public final /* synthetic */ C933170aHY $oldData;
    public final /* synthetic */ boolean $usePreload;
    public int label;
    public final /* synthetic */ LiveTabFeedChannelRefreshDataMiddlewareKt$LiveTabFeedChannelDataMiddleware$1 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveTabFeedChannelRefreshDataMiddlewareKt$LiveTabFeedChannelDataMiddleware$1$doRefresh$2$tempJob$1(C933520aI7 c933520aI7, C933170aHY c933170aHY, boolean z, LiveTabFeedChannelRefreshDataMiddlewareKt$LiveTabFeedChannelDataMiddleware$1 liveTabFeedChannelRefreshDataMiddlewareKt$LiveTabFeedChannelDataMiddleware$1, C933160aHX c933160aHX, C0M4N c0m4n, Continuation<? super LiveTabFeedChannelRefreshDataMiddlewareKt$LiveTabFeedChannelDataMiddleware$1$doRefresh$2$tempJob$1> continuation) {
        super(2, continuation);
        this.$action = c933520aI7;
        this.$oldData = c933170aHY;
        this.$usePreload = z;
        this.this$0 = liveTabFeedChannelRefreshDataMiddlewareKt$LiveTabFeedChannelDataMiddleware$1;
        this.$data = c933160aHX;
        this.$dispatcher = c0m4n;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LiveTabFeedChannelRefreshDataMiddlewareKt$LiveTabFeedChannelDataMiddleware$1$doRefresh$2$tempJob$1(this.$action, this.$oldData, this.$usePreload, this.this$0, this.$data, this.$dispatcher, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super C09I5<? extends LiveTabFeedChannelResponse>> flowCollector, Continuation<? super Unit> continuation) {
        return invoke2((FlowCollector<? super C09I5<LiveTabFeedChannelResponse>>) flowCollector, continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(FlowCollector<? super C09I5<LiveTabFeedChannelResponse>> flowCollector, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        RefreshType refreshType;
        RefreshMethod refreshMethod;
        Integer numBoxInt;
        String str;
        String strName;
        RefreshMethod refreshMethod2;
        RefreshMethod refreshMethod3;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C933520aI7 c933520aI7 = this.$action;
            RefreshType refreshType2 = null;
            if (c933520aI7 != null) {
                refreshType = c933520aI7.LIZIZ;
            } else {
                refreshType = null;
            }
            if (refreshType == RefreshType.FULL) {
                C933550aIA c933550aIA = C933550aIA.LIZ;
                C933170aHY oldData = this.$oldData;
                boolean z = this.$usePreload;
                c933550aIA.getClass();
                Intrinsics.checkNotNullParameter(oldData, "oldData");
                if (c933520aI7 != null) {
                    refreshMethod3 = c933520aI7.LIZ;
                } else {
                    refreshMethod3 = null;
                }
                if (refreshMethod3 == RefreshMethod.REFRESH_AUTO && C933550aIA.LJIIIIZZ <= 0) {
                    C933550aIA.LJIIIIZZ = SystemClock.elapsedRealtime();
                    C0APH c0aph = oldData.LJ;
                    if (c0aph != null) {
                        C933550aIA.LJJII = c0aph.LIZ;
                        String name = c0aph.LIZJ;
                        Intrinsics.checkNotNullExpressionValue(name, "name");
                        C933550aIA.LJJIII = name;
                        C933550aIA.LJJIIJZLJL = z;
                    }
                }
            }
            InterfaceC933700aIP interfaceC933700aIPLIZ = this.this$0.LJ().LIZ(this.$action);
            if (interfaceC933700aIPLIZ != null) {
                C0APH c0aph2 = this.$data.LJFF;
                if (c0aph2 != null) {
                    numBoxInt = Boxing.boxInt(c0aph2.LIZ);
                } else {
                    numBoxInt = null;
                }
                C0APH c0aph3 = this.$data.LJFF;
                if (c0aph3 != null) {
                    str = c0aph3.LIZJ;
                } else {
                    str = null;
                }
                C933520aI7 c933520aI72 = this.$action;
                if (c933520aI72 != null && (refreshMethod2 = c933520aI72.LIZ) != null) {
                    strName = refreshMethod2.name();
                } else {
                    strName = null;
                }
                interfaceC933700aIPLIZ.LIZ(str, strName, this.$usePreload, false, numBoxInt);
            }
            C0M4N c0m4n = this.$dispatcher;
            C933520aI7 c933520aI73 = this.$action;
            if (c933520aI73 != null) {
                refreshMethod = c933520aI73.LIZ;
                refreshType2 = c933520aI73.LIZIZ;
            } else {
                refreshMethod = null;
            }
            c0m4n.wM(new C933660aIL(true, refreshMethod, refreshType2));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
