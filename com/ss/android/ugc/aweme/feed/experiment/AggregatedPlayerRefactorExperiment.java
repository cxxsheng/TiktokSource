package com.ss.android.ugc.aweme.feed.experiment;

import X.C21629519e6;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.familiar.feed.api.model.MixGroupStruct;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.Intrinsics;

@ABKey("aggregated_player_refactor")
/* loaded from: classes45.dex */
public final class AggregatedPlayerRefactorExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(356));

    public static final int LIZ() {
        return ((Number) LIZ.getValue()).intValue();
    }

    @JvmStatic
    public static final boolean LJFF() {
        if (LIZ() == 1) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LIZIZ(int i) {
        if (LIZ() == 1 && i != 7 && i != 9) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LIZJ(IFeedViewHolder iFeedViewHolder) {
        if (LIZ() == 1) {
            if (iFeedViewHolder != null) {
                if (iFeedViewHolder.getViewHolderType() != 7 && iFeedViewHolder.getViewHolderType() != 9) {
                    return true;
                }
            } else {
                return true;
            }
        }
        return false;
    }

    @JvmStatic
    public static final boolean LJ(VideoItemParams videoItemParams) {
        if (LIZ() == 1 && videoItemParams != null && videoItemParams.LJJJIL() != 7 && videoItemParams.LJJJIL() != 9) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LIZLLL(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (LIZ() == 1 && !C21629519e6.LJIJI(aweme) && C21629519e6.LJJLIIIJLJLI(aweme)) {
            if ((aweme.getStoryGroup() instanceof MixGroupStruct) || aweme.isStory()) {
                return true;
            }
            return false;
        }
        return false;
    }
}
