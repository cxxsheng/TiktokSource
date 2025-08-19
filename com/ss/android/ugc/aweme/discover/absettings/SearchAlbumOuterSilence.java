package com.ss.android.ugc.aweme.discover.absettings;

import X.C21629519e6;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;

@ABKey("search_album_outer_silence")
/* loaded from: classes15.dex */
public final class SearchAlbumOuterSilence {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(104));
    public static boolean LIZIZ;

    public static boolean LIZ(Aweme aweme) {
        if (!C21629519e6.LJJJIL(aweme) || C21629519e6.LJJJLL(aweme) || aweme == null || aweme.isAd() || aweme.getMixInfo() != null) {
            return true;
        }
        return ((Boolean) LIZ.getValue()).booleanValue();
    }
}
