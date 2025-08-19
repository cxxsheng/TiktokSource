package com.ss.android.ugc.aweme.tab;

import X.C10VN;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.familiar.tab.ISocialProfileTabService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.storytab.exp.Story2EnableStoryTabPublicVisibility;
import com.ss.android.ugc.aweme.storytab.logic.publish.StoryTabPublishManager;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class SocialProfileTabServiceImp implements ISocialProfileTabService {
    public static volatile SocialProfileTabServiceImp LIZ;

    public static SocialProfileTabServiceImp LIZIZ() {
        if (LIZ == null) {
            synchronized (SocialProfileTabServiceImp.class) {
                if (LIZ == null) {
                    LIZ = new SocialProfileTabServiceImp();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.familiar.tab.ISocialProfileTabService
    public final C10VN LIZ() {
        return new C10VN() { // from class: X.1D08
            @Override // X.C10VN
            public final void LIZIZ() {
            }

            @Override // X.C10VN
            public final void LIZLLL() {
            }

            @Override // X.C10VN
            public final void LJII() {
            }

            @Override // X.C10VN
            public final void LJIIIZ() {
            }

            @Override // X.C10VN
            public final boolean LJI() {
                if (((Boolean) Story2EnableStoryTabPublicVisibility.LIZ.getValue()).booleanValue() && C19362310iI.LIZIZ.LJIIIIZZ() && !AccountProxyService.userService().getCurUser().isBusinessAccount()) {
                    return true;
                }
                return false;
            }

            @Override // X.C10VN
            public final void LIZJ(String str) {
                StoryTabPublishManager.LJ(str);
            }

            @Override // X.C10VN
            public final boolean LIZ(User user) {
                return C1D01.LIZLLL(user);
            }

            @Override // X.C10VN
            public final boolean LJIIIIZZ(Aweme aweme) {
                return C1D01.LJ(aweme);
            }

            @Override // X.C10VN
            public final boolean LJ(User user) {
                C19362310iI c19362310iI = C19362310iI.LIZIZ;
                if (c19362310iI.LJIIIIZZ()) {
                    return LJI();
                }
                if (((Boolean) Story2EnableStoryTabPublicVisibility.LIZ.getValue()).booleanValue() && c19362310iI.LJIIJ() && C10VP.LIZ.LIZ(user)) {
                    return true;
                }
                return false;
            }

            @Override // X.C10VN
            public final boolean LJFF(FeedParam feedParam) {
                if (feedParam == null) {
                    return false;
                }
                if (!Intrinsics.areEqual(feedParam.getFrom(), "from_profile_self") && !Intrinsics.areEqual(feedParam.getFrom(), "from_profile_other") && !Intrinsics.areEqual(feedParam.getEnterFrom(), "story_all_tab") && !Intrinsics.areEqual(feedParam.getEnterFrom(), "story_tab") && !Intrinsics.areEqual(feedParam.getEnterFrom(), "moment_tab")) {
                    return false;
                }
                return true;
            }
        };
    }
}
