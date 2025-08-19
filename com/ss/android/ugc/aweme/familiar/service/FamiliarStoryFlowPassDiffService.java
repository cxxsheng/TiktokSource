package com.ss.android.ugc.aweme.familiar.service;

import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.familiar.friends_story.service.pass.FamiliarStoryFlowPassDiffServiceDefaultImpl;

/* loaded from: classes12.dex */
public final class FamiliarStoryFlowPassDiffService implements IFamiliarStoryFlowPassDiffService {
    public static final FamiliarStoryFlowPassDiffService INSTANCE = new FamiliarStoryFlowPassDiffService();
    public final /* synthetic */ IFamiliarStoryFlowPassDiffService $$delegate_0;

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarStoryFlowPassDiffService
    public boolean isStoryFlowDetailPage(FragmentActivity fragmentActivity) {
        return this.$$delegate_0.isStoryFlowDetailPage(fragmentActivity);
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarStoryFlowPassDiffService
    public String storyFlowDetailPageMob(FragmentActivity fragmentActivity, Boolean bool) {
        return this.$$delegate_0.storyFlowDetailPageMob(fragmentActivity, bool);
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarStoryFlowPassDiffService
    public boolean storyFlowPageMob(FragmentActivity fragmentActivity, Boolean bool) {
        return this.$$delegate_0.storyFlowPageMob(fragmentActivity, bool);
    }

    public FamiliarStoryFlowPassDiffService() {
        IFamiliarStoryFlowPassDiffService iFamiliarStoryFlowPassDiffServiceLIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IFamiliarStoryFlowPassDiffService.class, false);
        if (serviceFromMap != null) {
            iFamiliarStoryFlowPassDiffServiceLIZ = (IFamiliarStoryFlowPassDiffService) serviceFromMap;
        } else {
            iFamiliarStoryFlowPassDiffServiceLIZ = FamiliarStoryFlowPassDiffServiceDefaultImpl.LIZ();
        }
        this.$$delegate_0 = iFamiliarStoryFlowPassDiffServiceLIZ;
    }
}
