package com.ss.android.ugc.aweme.discover.absettings;

import X.C21629519e6;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.Intrinsics;

@ABKey("search_album_title_action")
/* loaded from: classes15.dex */
public final class SearchAlbumTitleAction {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(108));

    public static boolean LIZIZ() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }

    public static boolean LIZ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (LIZIZ() && C21629519e6.LJJJIL(aweme) && !C21629519e6.LJJJLL(aweme) && !aweme.isAd() && aweme.getMixInfo() == null) {
            return true;
        }
        return false;
    }
}
