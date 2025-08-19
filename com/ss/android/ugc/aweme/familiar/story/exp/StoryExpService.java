package com.ss.android.ugc.aweme.familiar.story.exp;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.familiar.friends_story.exp.StoryExpServiceImpl;

/* loaded from: classes17.dex */
public final class StoryExpService implements IStoryExpService {
    public static final StoryExpService INSTANCE = new StoryExpService();
    public final /* synthetic */ IStoryExpService $$delegate_0;

    @Override // com.ss.android.ugc.aweme.familiar.story.exp.IStoryExpService
    public boolean isNewStoryEnable() {
        return this.$$delegate_0.isNewStoryEnable();
    }

    @Override // com.ss.android.ugc.aweme.familiar.story.exp.IStoryExpService
    public boolean isNewStoryFullScreenEnable() {
        return this.$$delegate_0.isNewStoryFullScreenEnable();
    }

    @Override // com.ss.android.ugc.aweme.familiar.story.exp.IStoryExpService
    public boolean isNewStoryListEnable() {
        return this.$$delegate_0.isNewStoryListEnable();
    }

    public StoryExpService() {
        IStoryExpService iStoryExpServiceLIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IStoryExpService.class, false);
        if (serviceFromMap != null) {
            iStoryExpServiceLIZ = (IStoryExpService) serviceFromMap;
        } else {
            iStoryExpServiceLIZ = StoryExpServiceImpl.LIZ();
        }
        this.$$delegate_0 = iStoryExpServiceLIZ;
    }
}
