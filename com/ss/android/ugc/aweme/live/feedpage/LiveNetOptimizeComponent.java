package com.ss.android.ugc.aweme.live.feedpage;

import X.C14LS;
import X.InterfaceC1659530tB6;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.networkopt.NetworkDancer;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class LiveNetOptimizeComponent extends AbsFeedComponent {
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "LiveNetOptimizeComponent";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveNetOptimizeComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        NetworkDancer networkDancerLIZIZ = NetworkDancer.LIZIZ();
        if (networkDancerLIZIZ != null) {
            networkDancerLIZIZ.LJIIIIZZ = new WeakReference<>(C14LS.LIZ);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00a3  */
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onPageSelected(int r7) {
        /*
            r6 = this;
            super.onPageSelected(r7)
            int r1 = X.C214700lS.LIZ
            r3 = 0
            r4 = 1
            if (r1 <= 0) goto La5
            r0 = r1 & 1
            if (r0 <= 0) goto La5
            r0 = r1 & 2
            if (r0 <= 0) goto La5
            X.0tB6 r0 = r6.a
            com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext r0 = r0.feedDataContext()
            java.util.List r1 = r0.v3()
            int r0 = r6.LJJLIL()
            java.lang.Object r0 = kotlin.collections.CollectionsKt.getOrNull(r1, r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = (com.ss.android.ugc.aweme.feed.model.Aweme) r0
            if (r0 == 0) goto La5
            boolean r5 = r0.isLive()
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.base.common.ServiceCache.LIZ
            java.lang.Class<com.ss.android.ugc.aweme.proxy.service.ILiveSDKService> r0 = com.ss.android.ugc.aweme.proxy.service.ILiveSDKService.class
            X.0a5P r0 = com.ss.android.ugc.aweme.base.common.ServiceCache.LIZJ(r0, r3)
            com.ss.android.ugc.aweme.proxy.service.ILiveSDKService r0 = (com.ss.android.ugc.aweme.proxy.service.ILiveSDKService) r0
            boolean r0 = r0.isLiveValid()
            if (r0 == 0) goto La3
            com.bytedance.ies.abmock.ABManager r2 = com.bytedance.ies.abmock.ABManager.getInstance()
            r1 = 31744(0x7c00, float:4.4483E-41)
            java.lang.String r0 = "first_feed_bind_lock_opt"
            boolean r0 = r2.getBooleanValue(r4, r0, r1, r4)
            if (r0 == 0) goto L92
            com.bytedance.android.livesdkapi.service.ILiveService r0 = com.ss.android.ugc.aweme.live.Live.getServiceWithoutInit()
            if (r0 == 0) goto La3
            com.bytedance.android.livesdkapi.service.ILiveNetworkPredict r0 = r0.getLiveNetworkPredict()
            if (r0 == 0) goto La3
            int r4 = r0.LLJIJIL()
        L59:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "enter position "
            r1.append(r0)
            r1.append(r7)
            java.lang.String r0 = ", net result: "
            r1.append(r0)
            r1.append(r4)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r1 = 4
            java.lang.String r0 = "FeedNetPredictHolder"
            X.C1EWD.LIZJ(r1, r0, r2)
            java.util.List<X.031n> r1 = X.C919370ZvI.LIZ
            X.031n r0 = new X.031n
            r0.<init>(r7, r5, r4)
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            r1.add(r0)
        L83:
            java.util.List<X.031n> r2 = X.C919370ZvI.LIZ
            java.util.ArrayList r2 = (java.util.ArrayList) r2
            int r1 = r2.size()
            r0 = 3
            if (r1 <= r0) goto La5
            r2.remove(r3)
            goto L83
        L92:
            com.bytedance.android.livesdkapi.service.ILiveService r0 = com.ss.android.ugc.aweme.live.Live.getService()
            if (r0 == 0) goto La3
            com.bytedance.android.livesdkapi.service.ILiveNetworkPredict r0 = r0.getLiveNetworkPredict()
            if (r0 == 0) goto La3
            int r4 = r0.LLJIJIL()
            goto L59
        La3:
            r4 = -1
            goto L59
        La5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.live.feedpage.LiveNetOptimizeComponent.onPageSelected(int):void");
    }
}
