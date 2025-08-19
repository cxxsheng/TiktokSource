package com.ss.android.ugc.aweme.flowfeed.utils;

import X.C21629519e6;
import com.ss.android.ugc.aweme.feed.model.Aweme;

/* loaded from: classes15.dex */
public final class i {
    public static boolean LIZ(Aweme aweme) {
        if (aweme.getAwemeType() != 2 && !C21629519e6.LJJJJI(aweme) && !C21629519e6.LJJJLIIL(aweme)) {
            return false;
        }
        return true;
    }

    public static boolean LIZJ(Aweme aweme) {
        if (aweme == null) {
            return false;
        }
        if (aweme.getAwemeType() != 100 && aweme.getAwemeType() != 107) {
            return false;
        }
        return true;
    }

    public static boolean LIZIZ(Aweme aweme) {
        if (aweme == null) {
            return false;
        }
        if (aweme.getAwemeType() != 0 && aweme.getAwemeType() != 51 && aweme.getAwemeType() != 52 && aweme.getAwemeType() != 33 && aweme.getAwemeType() != 1 && aweme.getAwemeType() != 12 && aweme.getAwemeType() != 30 && aweme.getAwemeType() != 31 && aweme.getAwemeType() != 34 && aweme.getAwemeType() != 54 && aweme.getAwemeType() != 53 && aweme.getAwemeType() != 61 && aweme.getAwemeType() != 109 && aweme.getAwemeType() != 56 && aweme.getAwemeType() != 55 && aweme.getAwemeType() != 62 && aweme.getAwemeType() != 66 && aweme.getAwemeType() != 67 && aweme.getAwemeType() != 59 && aweme.getAwemeType() != 110 && aweme.getAwemeType() != 117 && aweme.getAwemeType() != 128) {
            return false;
        }
        return true;
    }
}
