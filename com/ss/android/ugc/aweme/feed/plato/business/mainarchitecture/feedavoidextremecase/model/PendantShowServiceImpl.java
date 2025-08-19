package com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.feedavoidextremecase.model;

import X.C0UGJ;
import X.C1FQA;
import com.ss.android.ugc.aweme.feed.panel.FeedFragmentPanelServiceImpl;
import com.ss.android.ugc.aweme.feed.service.RecommendFeedComponentServiceImpl;
import com.ss.android.ugc.aweme.specact.pendant.IGlobalAcViewModel;
import com.ss.android.ugc.aweme.specact.pendant.IRecommendFeedComponentService;
import com.ss.android.ugc.aweme.specact.pendant.manager.GlobalAcViewModelImpl;
import com.ss.android.ugc.aweme.spi.IPendantShowService;
import com.ss.android.ugc.campaign.api.coin.ICoinGlobalManager;
import com.ss.android.ugc.campaign.coin.manager.CoinGlobalManager;

/* loaded from: classes19.dex */
public final class PendantShowServiceImpl implements IPendantShowService {
    public static volatile PendantShowServiceImpl LIZ;

    public static PendantShowServiceImpl LIZJ() {
        if (LIZ == null) {
            synchronized (PendantShowServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new PendantShowServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.spi.IPendantShowService
    public final String LIZ() {
        String activityId;
        C0UGJ.LIZ.getClass();
        ICoinGlobalManager iCoinGlobalManagerLIZ = CoinGlobalManager.LIZ();
        if (iCoinGlobalManagerLIZ != null && iCoinGlobalManagerLIZ.isCoinVisible()) {
            return "coin";
        }
        IGlobalAcViewModel iGlobalAcViewModelLJIIJJI = GlobalAcViewModelImpl.LJIIJJI();
        if (iGlobalAcViewModelLJIIJJI != null && (activityId = iGlobalAcViewModelLJIIJJI.getActivityId()) != null) {
            return activityId;
        }
        return "else";
    }

    @Override // com.ss.android.ugc.aweme.spi.IPendantShowService
    public final boolean LIZIZ() {
        IRecommendFeedComponentService iRecommendFeedComponentServiceLIZIZ;
        FeedFragmentPanelServiceImpl feedFragmentPanelServiceImplLIZ;
        C1FQA lastFissionFeedPendantManager;
        C0UGJ.LIZ.getClass();
        ICoinGlobalManager iCoinGlobalManagerLIZ = CoinGlobalManager.LIZ();
        if ((iCoinGlobalManagerLIZ == null || !iCoinGlobalManagerLIZ.isCoinVisible()) && ((iRecommendFeedComponentServiceLIZIZ = RecommendFeedComponentServiceImpl.LIZIZ()) == null || (feedFragmentPanelServiceImplLIZ = iRecommendFeedComponentServiceLIZIZ.LIZ()) == null || (lastFissionFeedPendantManager = feedFragmentPanelServiceImplLIZ.getLastFissionFeedPendantManager()) == null || !lastFissionFeedPendantManager.LIZJ())) {
            return false;
        }
        return true;
    }
}
