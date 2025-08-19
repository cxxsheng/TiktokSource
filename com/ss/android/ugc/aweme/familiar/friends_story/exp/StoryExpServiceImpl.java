package com.ss.android.ugc.aweme.familiar.friends_story.exp;

import X.C19362310iI;
import com.ss.android.ugc.aweme.familiar.story.exp.FriendsStoryStyleExp;
import com.ss.android.ugc.aweme.familiar.story.exp.IStoryExpService;
import kotlin.Lazy;

/* loaded from: classes17.dex */
public final class StoryExpServiceImpl implements IStoryExpService {
    public static volatile StoryExpServiceImpl LIZ;

    public static StoryExpServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (StoryExpServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new StoryExpServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.familiar.story.exp.IStoryExpService
    public final boolean isNewStoryListEnable() {
        return StoryExpManager.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.familiar.story.exp.IStoryExpService
    public final boolean isNewStoryEnable() {
        Lazy lazy = StoryExpManager.LIZ;
        return C19362310iI.LIZIZ.LJIIIIZZ();
    }

    @Override // com.ss.android.ugc.aweme.familiar.story.exp.IStoryExpService
    public final boolean isNewStoryFullScreenEnable() {
        Lazy lazy = StoryExpManager.LIZ;
        return !((Boolean) FriendsStoryStyleExp.LIZ.getValue()).booleanValue();
    }
}
