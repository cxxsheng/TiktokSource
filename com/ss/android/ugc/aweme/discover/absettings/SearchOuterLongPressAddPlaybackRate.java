package com.ss.android.ugc.aweme.discover.absettings;

import X.C21629519e6;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.ISearchService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;

@ABKey("search_outer_long_press_add_playback_rate")
/* loaded from: classes15.dex */
public final class SearchOuterLongPressAddPlaybackRate {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(144));

    public static boolean LIZIZ() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }

    public static boolean LIZ(Aweme aweme) {
        if (!LIZIZ() || aweme == null || aweme.isAd()) {
            return false;
        }
        ISearchService.LIZ.getClass();
        ISearchService iSearchServiceLIZIZ = ISearchService.Companion.LIZIZ();
        if (iSearchServiceLIZIZ == null || iSearchServiceLIZIZ.LLJILLL(aweme) != 0) {
            return false;
        }
        if (!C21629519e6.LJJLIIJ(aweme) && !aweme.isAwemeFromXiGua()) {
            return false;
        }
        return true;
    }
}
