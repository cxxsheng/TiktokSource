package com.ss.android.ugc.aweme.profile.model;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.settings.ProfilePostReachModuleDataFix;
import com.ss.ugc.aweme.BottomToolBar;
import com.ss.ugc.aweme.CoverTopLeftCorner;
import com.ss.ugc.aweme.PostReachModule;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class ProfileAwemeExtKt {
    public static final CoverTopLeftCorner LIZIZ(Aweme aweme, boolean z) {
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        Lazy lazy = ProfilePostReachModuleDataFix.LIZ;
        if (((Boolean) ProfilePostReachModuleDataFix.LIZ.getValue()).booleanValue() && z) {
            return aweme.getCoverTopLeftCornerInfo();
        }
        PostReachModule postReachModule = aweme.postReachModule;
        if (postReachModule != null) {
            return postReachModule.getCoverTopLeftCorner();
        }
        return null;
    }

    public static final void LIZ(Aweme aweme, Aweme aweme2) {
        BottomToolBar bottomToolbarInfo;
        Long id;
        Long id2;
        CoverTopLeftCorner coverTopLeftCornerLIZIZ;
        Long id3;
        Long id4;
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        CoverTopLeftCorner coverTopLeftCornerLIZIZ2 = LIZIZ(aweme, true);
        if (coverTopLeftCornerLIZIZ2 != null && (id4 = coverTopLeftCornerLIZIZ2.getId()) != null) {
            aweme.postReachPatch.getReplaceCornerIds().add(Long.valueOf(id4.longValue()));
        }
        if (aweme2 != null && (coverTopLeftCornerLIZIZ = LIZIZ(aweme2, true)) != null && (id3 = coverTopLeftCornerLIZIZ.getId()) != null) {
            aweme.postReachPatch.getReplaceCornerIds().add(Long.valueOf(id3.longValue()));
        }
        BottomToolBar bottomToolbarInfo2 = aweme.getBottomToolbarInfo();
        if (bottomToolbarInfo2 != null && (id2 = bottomToolbarInfo2.getId()) != null) {
            aweme.postReachPatch.getReplaceBottomIds().add(Long.valueOf(id2.longValue()));
        }
        if (aweme2 != null && (bottomToolbarInfo = aweme2.getBottomToolbarInfo()) != null && (id = bottomToolbarInfo.getId()) != null) {
            aweme.postReachPatch.getReplaceBottomIds().add(Long.valueOf(id.longValue()));
        }
    }

    public static final boolean LIZJ(Aweme aweme, long j, int i) {
        boolean z;
        CoverTopLeftCorner coverTopLeftCornerLIZIZ;
        Long id;
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        if (aweme.postReachPatch.getReplaceCornerIds().contains(Long.valueOf(j)) || ((coverTopLeftCornerLIZIZ = LIZIZ(aweme, z)) != null && (id = coverTopLeftCornerLIZIZ.getId()) != null && id.longValue() == j)) {
            return true;
        }
        return false;
    }
}
