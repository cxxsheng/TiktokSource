package com.ss.android.ugc.aweme.main.guide;

import X.C1979907iU;
import com.ss.android.ugc.aweme.profile.model.User;

/* loaded from: classes45.dex */
public final class FollowTabBubbleGuideHelperImpl implements IFollowTabBubbleGuideHelper {
    public static volatile FollowTabBubbleGuideHelperImpl LIZIZ;
    public final /* synthetic */ C1979907iU LIZ = C1979907iU.LIZ;

    public static FollowTabBubbleGuideHelperImpl LIZIZ() {
        if (LIZIZ == null) {
            synchronized (FollowTabBubbleGuideHelperImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new FollowTabBubbleGuideHelperImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.main.guide.IFollowTabBubbleGuideHelper
    public final String LIZ() {
        return this.LIZ.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.main.guide.IFollowTabBubbleGuideHelper
    public final void setUser(User user) {
        this.LIZ.getClass();
        C1979907iU.LIZJ = user;
    }
}
