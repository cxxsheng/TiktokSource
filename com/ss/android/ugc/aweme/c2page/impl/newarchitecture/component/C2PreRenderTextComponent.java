package com.ss.android.ugc.aweme.c2page.impl.newarchitecture.component;

import X.AbstractC552260LeX;
import X.C1B8J;
import X.C1BH6;
import X.C407720Frz;
import X.InterfaceC552180LeP;
import Y.ACallableS400S0100000_13;
import android.os.Bundle;
import android.view.View;
import bolts.Task;
import com.ss.android.ugc.aweme.c2feed.flow.C2RecommendOuterFlow;
import com.ss.android.ugc.aweme.c2page.common.flow.C2FeedAbsFlow;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class C2PreRenderTextComponent extends C1B8J {
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 83));

    @Override // X.C1B8J
    public final void LJJIII(View view, Bundle bundle) {
        C2FeedAbsFlow c2FeedAbsFlow;
        Intrinsics.checkNotNullParameter(view, "view");
        AbstractC552260LeX abstractC552260LeX = (AbstractC552260LeX) this.b.getValue();
        if ((abstractC552260LeX instanceof C2RecommendOuterFlow) && (c2FeedAbsFlow = (C2FeedAbsFlow) abstractC552260LeX) != null) {
            c2FeedAbsFlow.Il1(new InterfaceC552180LeP<C1BH6, FeedItemList, C407720Frz>() { // from class: X.0LeO
                @Override // X.InterfaceC552180LeP
                public final void onRequestFailed(Throwable throwable) {
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                }

                @Override // X.InterfaceC552180LeP
                public final void beforeRequest(C2FeedAbsFlow c2FeedAbsFlow2, InterfaceC551120Lch interfaceC551120Lch) {
                    C551130Lci.LIZIZ(c2FeedAbsFlow2, interfaceC551120Lch);
                }

                @Override // X.InterfaceC552180LeP
                public final void beforeLoadMoreSuccess(C2FeedAbsFlow<C1BH6, FeedItemList, C407720Frz> flow, List<Aweme> list) {
                    Intrinsics.checkNotNullParameter(flow, "flow");
                }

                @Override // X.InterfaceC552180LeP
                public final void beforeRefreshSuccess(C2FeedAbsFlow<C1BH6, FeedItemList, C407720Frz> flow, List<Aweme> list) {
                    Intrinsics.checkNotNullParameter(flow, "flow");
                }

                @Override // X.InterfaceC552180LeP
                public final void afterLoadMoreSuccess(C2FeedAbsFlow<C1BH6, FeedItemList, C407720Frz> flow, List<Aweme> list) {
                    Intrinsics.checkNotNullParameter(flow, "flow");
                    this.a.getClass();
                    Task.callInBackground(new ACallableS400S0100000_13(list, 1));
                }

                @Override // X.InterfaceC552180LeP
                public final void afterRefreshSuccess(C2FeedAbsFlow<C1BH6, FeedItemList, C407720Frz> flow, List<Aweme> list) {
                    Intrinsics.checkNotNullParameter(flow, "flow");
                    this.a.getClass();
                    Task.callInBackground(new ACallableS400S0100000_13(list, 1));
                }

                @Override // X.InterfaceC552180LeP
                public final void afterRequest(InterfaceC551120Lch interfaceC551120Lch, C2FeedAbsFlow c2FeedAbsFlow2, FeedItemList feedItemList) {
                    C551130Lci.LIZ(c2FeedAbsFlow2, interfaceC551120Lch);
                }

                @Override // X.InterfaceC552180LeP
                public final void processNewResponse(FeedItemList feedItemList, C2FeedAbsFlow c2FeedAbsFlow2, InterfaceC551120Lch interfaceC551120Lch) {
                    C551130Lci.LIZJ(c2FeedAbsFlow2, interfaceC551120Lch);
                }
            });
        }
    }
}
