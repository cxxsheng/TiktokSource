package com.ss.android.ugc.aweme.recuserbiz.experiment;

import X.C19322410br;
import X.C19322510bs;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.common.follow.FollowUserButtonTextCombinedConfig;
import com.ss.android.ugc.aweme.common.follow.FollowUserButtonTextConfig;
import com.ss.android.ugc.aweme.common.follow.RecommendScene;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;

@SettingsKey("recommend_user_follow_user_button_text")
/* loaded from: classes33.dex */
public final class RecommendUserFollowUserButtonTextSettings {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(634));

    public static FollowUserButtonTextCombinedConfig LIZJ() {
        return (FollowUserButtonTextCombinedConfig) LIZ.getValue();
    }

    public static FollowUserButtonTextConfig LIZIZ(RecommendScene recommendScene) {
        String followedText;
        String doubleFollowedText;
        String requestedText;
        String followText;
        String followBackText;
        if (recommendScene == null) {
            return new C19322510bs().LIZ();
        }
        C19322510bs c19322510bs = new C19322510bs();
        FollowUserButtonTextConfig followUserButtonTextConfigLIZ = LIZ(LIZJ(), recommendScene);
        String followBackText2 = null;
        if (followUserButtonTextConfigLIZ == null || (followedText = followUserButtonTextConfigLIZ.getFollowedText()) == null) {
            FollowUserButtonTextConfig followUserButtonTextConfigLIZ2 = LIZ(LIZJ(), RecommendScene.DEFAULT);
            if (followUserButtonTextConfigLIZ2 != null) {
                followedText = followUserButtonTextConfigLIZ2.getFollowedText();
            } else {
                followedText = null;
            }
        }
        c19322510bs.LIZ = followedText;
        FollowUserButtonTextConfig followUserButtonTextConfigLIZ3 = LIZ(LIZJ(), recommendScene);
        if (followUserButtonTextConfigLIZ3 == null || (doubleFollowedText = followUserButtonTextConfigLIZ3.getDoubleFollowedText()) == null) {
            FollowUserButtonTextConfig followUserButtonTextConfigLIZ4 = LIZ(LIZJ(), RecommendScene.DEFAULT);
            if (followUserButtonTextConfigLIZ4 != null) {
                doubleFollowedText = followUserButtonTextConfigLIZ4.getDoubleFollowedText();
            } else {
                doubleFollowedText = null;
            }
        }
        c19322510bs.LIZIZ = doubleFollowedText;
        FollowUserButtonTextConfig followUserButtonTextConfigLIZ5 = LIZ(LIZJ(), recommendScene);
        if (followUserButtonTextConfigLIZ5 == null || (requestedText = followUserButtonTextConfigLIZ5.getRequestedText()) == null) {
            FollowUserButtonTextConfig followUserButtonTextConfigLIZ6 = LIZ(LIZJ(), RecommendScene.DEFAULT);
            if (followUserButtonTextConfigLIZ6 != null) {
                requestedText = followUserButtonTextConfigLIZ6.getRequestedText();
            } else {
                requestedText = null;
            }
        }
        c19322510bs.LIZJ = requestedText;
        FollowUserButtonTextConfig followUserButtonTextConfigLIZ7 = LIZ(LIZJ(), recommendScene);
        if (followUserButtonTextConfigLIZ7 == null || (followText = followUserButtonTextConfigLIZ7.getFollowText()) == null) {
            FollowUserButtonTextConfig followUserButtonTextConfigLIZ8 = LIZ(LIZJ(), RecommendScene.DEFAULT);
            if (followUserButtonTextConfigLIZ8 != null) {
                followText = followUserButtonTextConfigLIZ8.getFollowText();
            } else {
                followText = null;
            }
        }
        c19322510bs.LIZLLL = followText;
        FollowUserButtonTextConfig followUserButtonTextConfigLIZ9 = LIZ(LIZJ(), recommendScene);
        if (followUserButtonTextConfigLIZ9 != null && (followBackText = followUserButtonTextConfigLIZ9.getFollowBackText()) != null) {
            followBackText2 = followBackText;
        } else {
            FollowUserButtonTextConfig followUserButtonTextConfigLIZ10 = LIZ(LIZJ(), RecommendScene.DEFAULT);
            if (followUserButtonTextConfigLIZ10 != null) {
                followBackText2 = followUserButtonTextConfigLIZ10.getFollowBackText();
            }
        }
        c19322510bs.LJ = followBackText2;
        return c19322510bs.LIZ();
    }

    public static FollowUserButtonTextConfig LIZ(FollowUserButtonTextCombinedConfig followUserButtonTextCombinedConfig, RecommendScene recommendScene) {
        if (followUserButtonTextCombinedConfig == null || recommendScene == null) {
            return null;
        }
        int i = C19322410br.LIZ[recommendScene.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            return null;
                        }
                        return followUserButtonTextCombinedConfig.getDefault();
                    }
                    return followUserButtonTextCombinedConfig.getContactList();
                }
                return followUserButtonTextCombinedConfig.getRecommendUserBigCard();
            }
            return followUserButtonTextCombinedConfig.getRecommendUserHorizontal();
        }
        return followUserButtonTextCombinedConfig.getRecommendUserVertical();
    }
}
