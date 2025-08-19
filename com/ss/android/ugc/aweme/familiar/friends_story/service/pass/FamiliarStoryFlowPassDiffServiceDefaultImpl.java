package com.ss.android.ugc.aweme.familiar.friends_story.service.pass;

import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.familiar.service.FamiliarStoryFlowService;
import com.ss.android.ugc.aweme.familiar.service.IFamiliarStoryFlowPassDiffService;

/* loaded from: classes12.dex */
public final class FamiliarStoryFlowPassDiffServiceDefaultImpl implements IFamiliarStoryFlowPassDiffService {
    public static volatile FamiliarStoryFlowPassDiffServiceDefaultImpl LIZ;

    public static FamiliarStoryFlowPassDiffServiceDefaultImpl LIZ() {
        if (LIZ == null) {
            synchronized (FamiliarStoryFlowPassDiffServiceDefaultImpl.class) {
                if (LIZ == null) {
                    LIZ = new FamiliarStoryFlowPassDiffServiceDefaultImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarStoryFlowPassDiffService
    public final boolean isStoryFlowDetailPage(FragmentActivity fragmentActivity) {
        return FamiliarStoryFlowService.INSTANCE.isStoryFlowDetailPage(fragmentActivity);
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarStoryFlowPassDiffService
    public final String storyFlowDetailPageMob(FragmentActivity fragmentActivity, Boolean bool) {
        return FamiliarStoryFlowService.INSTANCE.storyFlowDetailPageMob(fragmentActivity, bool);
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarStoryFlowPassDiffService
    public final boolean storyFlowPageMob(FragmentActivity fragmentActivity, Boolean bool) {
        return FamiliarStoryFlowService.INSTANCE.storyFlowPageMob(fragmentActivity, bool);
    }
}
