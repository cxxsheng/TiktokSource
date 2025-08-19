package com.ss.android.ugc.aweme.discover.absettings;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;

@ABKey("search_album_style")
/* loaded from: classes15.dex */
public final class SearchAlbumStyleAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(105));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(106));

    public static boolean LIZ() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }

    public static int LIZIZ() {
        return ((Number) LIZIZ.getValue()).intValue();
    }

    public static boolean LIZJ() {
        if (LIZIZ() == 0) {
            return true;
        }
        return false;
    }

    public static boolean LIZLLL() {
        if (LIZIZ() == 1) {
            return true;
        }
        return false;
    }

    public static boolean LJ() {
        if (LIZIZ() == 2) {
            return true;
        }
        return false;
    }
}
