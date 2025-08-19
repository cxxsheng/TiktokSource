package com.ss.android.ugc.aweme.awemepaas_adapt.douyin;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.dux.badge.DuxBadgeView;
import com.ss.android.ugc.aweme.awemepaas_adapt.service.IStoryFlowFlavorService;
import com.ss.android.ugc.aweme.familiar.service.FamiliarStoryFlowService;

/* loaded from: classes12.dex */
public final class StoryFlowFlavorServiceImpl implements IStoryFlowFlavorService {
    public static volatile StoryFlowFlavorServiceImpl LIZ;

    public static StoryFlowFlavorServiceImpl LIZJ() {
        if (LIZ == null) {
            synchronized (StoryFlowFlavorServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new StoryFlowFlavorServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.service.IStoryFlowFlavorService
    public final void LIZ(DuxBadgeView duxBadgeView) {
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.service.IStoryFlowFlavorService
    public final String LIZIZ(FragmentActivity fragmentActivity) {
        return FamiliarStoryFlowService.INSTANCE.storyFlowDetailPageMob(fragmentActivity, Boolean.FALSE);
    }
}
