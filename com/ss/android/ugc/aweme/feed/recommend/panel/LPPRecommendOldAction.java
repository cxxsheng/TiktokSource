package com.ss.android.ugc.aweme.feed.recommend.panel;

import com.ss.android.ugc.aweme.feed.ui.masklayer2.ActionsManager;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.LPPActionOldExtension;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class LPPRecommendOldAction implements LPPActionOldExtension {
    public static volatile LPPRecommendOldAction LIZ;

    public static LPPRecommendOldAction LIZIZ() {
        if (LIZ == null) {
            synchronized (LPPRecommendOldAction.class) {
                if (LIZ == null) {
                    LIZ = new LPPRecommendOldAction();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.masklayer2.LPPActionOldExtension
    public final void type() {
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.masklayer2.LPPActionOldExtension
    public final RecommendToFriendsAction LIZ(ActionsManager actionsManager) {
        Intrinsics.checkNotNullParameter(actionsManager, "actionsManager");
        return new RecommendToFriendsAction(actionsManager);
    }
}
