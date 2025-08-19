package com.ss.android.ugc.aweme.im.sdk.core.init;

import X.C1754050vdY;
import X.C1846690y2y;
import X.C568800MCl;
import X.InterfaceC1237810iCu;
import com.aweme.im.platform.host.basic.performance.wrapper.RequestTypeStub;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserPreloader;
import com.ss.android.ugc.aweme.im.sdk.relations.core.fetch.RelationFetchManager;
import com.ss.android.ugc.aweme.im.sdk.relations.core.fetch.RelationFetchManager$forceFullFetch$1;
import com.ss.android.ugc.aweme.im.sdk.relations.core.fetch.def.RelationFetchScene;
import com.ss.android.ugc.aweme.im.sdk.relations.newsharedata.SimpleRecommendIMContact;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;

/* loaded from: classes31.dex */
public final class FetchIMFollowListRequest implements InterfaceC1237810iCu {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(224));

    @Override // X.InterfaceC1237810iCu
    public final RequestTypeStub type() {
        if (((Boolean) this.LIZ.getValue()).booleanValue()) {
            return RequestTypeStub.NORMAL;
        }
        if (IMInternalProxy.get().getContactService().LJJLIIIJL()) {
            return RequestTypeStub.IDLE;
        }
        return RequestTypeStub.NORMAL;
    }

    @Override // X.InterfaceC1237810iCu
    public final void request() {
        C1846690y2y.LIZIZ.LJI();
        if (!C568800MCl.LJ()) {
            return;
        }
        if (PlatformAbility.LIZIZ.getTeen().isChildrenMode()) {
            IMLog.i("FetchIMFollowList", "request cancel isChildrenMode=true");
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("request, type:");
        sb.append(type());
        sb.append(", maxTime:");
        sb.append(C1754050vdY.LJ().LJJIJIIJIL());
        IMLog.i("FetchIMFollowList", StringBuilderCache.release(sb));
        if (((Boolean) this.LIZ.getValue()).booleanValue()) {
            RelationFetchManager.LJFF(RelationFetchManager.a, RelationFetchScene.COLDUP_FULL, true, new RelationFetchManager$forceFullFetch$1(), 4);
        } else {
            RelationFetchManager relationFetchManager = RelationFetchManager.a;
            BDNetworkTagContextProviderAdapter bDNetworkTagContextProviderAdapter = new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.im.sdk.relations.core.fetch.RelationFetchManager$signalFromBoot$provider$1
                @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                public final int triggerType() {
                    return 0;
                }
            };
            RelationFetchManager relationFetchManager2 = RelationFetchManager.a;
            relationFetchManager2.LJIILIIL();
            RelationFetchScene relationFetchScene = RelationFetchScene.COLDUP_FULL;
            if (relationFetchManager2.LIZ(relationFetchScene)) {
                RelationFetchManager.LJFF(relationFetchManager2, relationFetchScene, false, bDNetworkTagContextProviderAdapter, 6);
            } else {
                RelationFetchManager.LJFF(relationFetchManager2, RelationFetchScene.COLDUP_DIFF, false, bDNetworkTagContextProviderAdapter, 6);
            }
        }
        SimpleRecommendIMContact.LIZLLL();
        IMUserPreloader.LIZ("FetchIMFollowListRequest");
    }
}
