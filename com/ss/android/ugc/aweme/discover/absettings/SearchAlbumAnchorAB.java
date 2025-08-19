package com.ss.android.ugc.aweme.discover.absettings;

import X.C21629519e6;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;

@ABKey("search_album_shield_anchor")
/* loaded from: classes15.dex */
public final class SearchAlbumAnchorAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(100));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(101));

    public static boolean LIZ() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }

    public static boolean LIZIZ(Aweme aweme) {
        if (!LIZ() || !C21629519e6.LJJJIL(aweme) || C21629519e6.LJJJLL(aweme) || aweme == null || aweme.isAd() || aweme.getMixInfo() != null) {
            return false;
        }
        return true;
    }
}
