package com.ss.android.ugc.aweme.feed.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.Intrinsics;

@ABKey("follow_up_playback_sequence")
/* loaded from: classes28.dex */
public final class FollowUpPlaybackSequenceExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(261));

    public static boolean LIZIZ() {
        if (LIZJ() != 0) {
            return true;
        }
        return false;
    }

    public static int LIZJ() {
        return ((Number) LIZ.getValue()).intValue();
    }

    public static boolean LIZ(String str, String str2) {
        boolean z;
        if ((!Intrinsics.areEqual(str, "personal_homepage") || !Intrinsics.areEqual(str2, "collection")) && !Intrinsics.areEqual(str, "douyinselect_homepage_my_tab")) {
            z = false;
        } else {
            z = true;
        }
        boolean zAreEqual = Intrinsics.areEqual(str, "watch_later_play");
        if (LIZJ() == 1 && z) {
            return true;
        }
        if (LIZJ() != 2 || (!z && !zAreEqual)) {
            return false;
        }
        return true;
    }
}
