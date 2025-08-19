package com.ss.android.ugc.aweme.xtab.newtab.middleware;

import X.C0M4N;
import X.C933160aHX;
import X.C933520aI7;
import com.ss.android.ugc.aweme.xtab.newtab.viewmodel.RequestSourceType;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final /* synthetic */ class LiveTabFeedChannelRefreshDataMiddlewareKt$LiveTabFeedChannelDataMiddleware$1$refreshRevisit$1$1 extends FunctionReferenceImpl implements Function4<C933160aHX, C0M4N, C933520aI7, Function3<? super RequestSourceType, ? super Boolean, ? super Boolean, ? extends Unit>, Unit> {
    public LiveTabFeedChannelRefreshDataMiddlewareKt$LiveTabFeedChannelDataMiddleware$1$refreshRevisit$1$1(Object obj) {
        super(4, obj, LiveTabFeedChannelRefreshDataMiddlewareKt$LiveTabFeedChannelDataMiddleware$1.class, "realRefreshRevisit", "realRefreshRevisit(Lcom/ss/android/ugc/aweme/xtab/newtab/viewmodel/LiveTabFeedChannelPageUIState;Lcom/ss/android/ugc/aweme/kiwi/redux/IDispatcher;Lcom/ss/android/ugc/aweme/xtab/newtab/middleware/RefreshAction;Lkotlin/jvm/functions/Function3;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function4
    public /* bridge */ /* synthetic */ Unit invoke(C933160aHX c933160aHX, C0M4N c0m4n, C933520aI7 c933520aI7, Function3<? super RequestSourceType, ? super Boolean, ? super Boolean, ? extends Unit> function3) {
        invoke2(c933160aHX, c0m4n, c933520aI7, (Function3<? super RequestSourceType, ? super Boolean, ? super Boolean, Unit>) function3);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C933160aHX p0, C0M4N p1, C933520aI7 c933520aI7, Function3<? super RequestSourceType, ? super Boolean, ? super Boolean, Unit> p3) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        Intrinsics.checkNotNullParameter(p3, "p3");
        ((LiveTabFeedChannelRefreshDataMiddlewareKt$LiveTabFeedChannelDataMiddleware$1) this.receiver).LJFF(p0, p1, c933520aI7, p3);
    }
}
