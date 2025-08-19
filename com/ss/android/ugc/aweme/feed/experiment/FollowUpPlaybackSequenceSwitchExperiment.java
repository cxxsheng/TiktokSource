package com.ss.android.ugc.aweme.feed.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.Intrinsics;

@ABKey("follow_up_playback_sequence_switch")
/* loaded from: classes28.dex */
public final class FollowUpPlaybackSequenceSwitchExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(262));

    public static boolean LIZ() {
        if (LIZIZ() != 0) {
            return true;
        }
        return false;
    }

    public static int LIZIZ() {
        return ((Number) LIZ.getValue()).intValue();
    }

    public static boolean LIZJ(String str, String str2) {
        boolean z;
        if ((Intrinsics.areEqual(str, "personal_homepage") && Intrinsics.areEqual(str2, "collection")) || (Intrinsics.areEqual(str, "douyinselect_homepage_my_tab") && (Intrinsics.areEqual(str2, "preview_card_collection") || Intrinsics.areEqual(str2, "collection_second_page")))) {
            z = true;
        } else {
            z = false;
        }
        boolean zAreEqual = Intrinsics.areEqual(str, "watch_later_play");
        if (LIZIZ() == 1 && z) {
            return true;
        }
        if (LIZIZ() == 3 && z) {
            return true;
        }
        if (LIZIZ() != 2 || (!z && !zAreEqual)) {
            return false;
        }
        return true;
    }
}
