package com.ss.android.ugc.aweme.feed.service;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.panel.FeedFragmentPanelServiceImpl;
import com.ss.android.ugc.aweme.specact.pendant.IRecommendFeedComponentService;

/* loaded from: classes19.dex */
public class RecommendFeedComponentServiceImpl implements IRecommendFeedComponentService {
    public static final FeedFragmentPanelServiceImpl LIZ = new FeedFragmentPanelServiceImpl();
    public static volatile RecommendFeedComponentServiceImpl LIZIZ;

    public static RecommendFeedComponentServiceImpl LIZJ() {
        if (LIZIZ == null) {
            synchronized (RecommendFeedComponentServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new RecommendFeedComponentServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.specact.pendant.IRecommendFeedComponentService
    public final FeedFragmentPanelServiceImpl LIZ() {
        return LIZ;
    }

    public static IRecommendFeedComponentService LIZIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IRecommendFeedComponentService.class, false);
        if (serviceFromMap != null) {
            return (IRecommendFeedComponentService) serviceFromMap;
        }
        return LIZJ();
    }
}
