package com.ss.android.ugc.aweme.follow.presenter.newmodel.handler;

import X.C20218813x9;
import X.InterfaceC1020310cY6;
import X.InterfaceC1020340cY9;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.follow.presenter.newmodel.FollowFeedModelV2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;

/* loaded from: classes36.dex */
public abstract class FollowFeedFetchHandler implements InterfaceC1020310cY6<C20218813x9, FollowFeedModelV2> {
    @Override // X.InterfaceC1020310cY6
    public CoroutineDispatcher dispatcher() {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
    }

    @Override // X.InterfaceC1020310cY6
    public boolean canHandle(InterfaceC1020340cY9<C20218813x9, FollowFeedModelV2> chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        return true;
    }
}
