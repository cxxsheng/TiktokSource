package com.ss.android.ugc.aweme.feed.presenter.handler;

import X.AbstractC1020580cYX;
import X.C1020630cYc;
import X.InterfaceC1020310cY6;
import X.InterfaceC1020340cY9;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;

/* loaded from: classes17.dex */
public abstract class RecommendFeedFetchHandler implements InterfaceC1020310cY6<AbstractC1020580cYX, C1020630cYc> {
    @Override // X.InterfaceC1020310cY6
    public CoroutineDispatcher dispatcher() {
        return null;
    }

    @Override // X.InterfaceC1020310cY6
    public boolean canHandle(InterfaceC1020340cY9<AbstractC1020580cYX, C1020630cYc> chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        return true;
    }
}
