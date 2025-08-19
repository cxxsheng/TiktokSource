package com.ss.android.ugc.aweme.album.settings;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;

@ABKey("creative_tools_optimize_album_scan")
/* loaded from: classes45.dex */
public final class AlbumOptiScan {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(175));

    public static boolean LIZ() {
        if ((((Number) LIZ.getValue()).intValue() & 1) != 0) {
            return true;
        }
        return false;
    }
}
