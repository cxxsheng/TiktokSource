package com.ss.android.ugc.aweme.feed.experiment;

import X.C1671410tUG;
import X.C21629519e6;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.Intrinsics;

@ABKey("feed_enter_detail_page_cover_all")
/* loaded from: classes40.dex */
public final class FeedEnterDetailPageCoverAllExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(512));
    public static final boolean LIZIZ;
    public static final boolean LIZJ;
    public static final boolean LIZLLL;
    public static final boolean LJ;
    public static final boolean LJFF;
    public static final boolean LJI;

    public static int LIZIZ() {
        return ((Number) LIZ.getValue()).intValue();
    }

    static {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6 = false;
        if (LIZIZ() == 1) {
            z = true;
        } else {
            z = false;
        }
        LIZIZ = z;
        if (LIZIZ() == 2) {
            z2 = true;
        } else {
            z2 = false;
        }
        LIZJ = z2;
        if (LIZIZ() == 3) {
            z3 = true;
        } else {
            z3 = false;
        }
        LIZLLL = z3;
        if (LIZIZ() == 4) {
            z4 = true;
        } else {
            z4 = false;
        }
        LJ = z4;
        if (!z3 && !z4) {
            z5 = false;
        } else {
            z5 = true;
        }
        LJFF = z5;
        if (LIZIZ() != 0) {
            z6 = true;
        }
        LJI = z6;
    }

    public static boolean LIZJ(Aweme aweme, String str) {
        if (LIZ(aweme, str) && LJFF) {
            return true;
        }
        return false;
    }

    public static boolean LIZ(Aweme aweme, String str) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        if (aweme == null) {
            return false;
        }
        boolean zIsAd = aweme.isAd();
        boolean zIsMusicVideo = aweme.isMusicVideo();
        if (zIsAd || zIsMusicVideo || C21629519e6.LJJJZ(aweme)) {
            return false;
        }
        if (!C1671410tUG.LIZLLL(aweme) && !Intrinsics.areEqual(str, "homepage_hot") && !Intrinsics.areEqual(str, "homepage_follow")) {
            z = false;
        } else {
            z = true;
        }
        if (aweme.getAwemeType() != 0 && aweme.getAwemeType() != 4) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (aweme.getAwemeType() != 127 && aweme.getAwemeType() != 128) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (aweme.getAwemeType() == 51) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (!z || (!z2 && !z3 && !z4 && !C1671410tUG.LIZLLL(aweme))) {
            return false;
        }
        return true;
    }
}
