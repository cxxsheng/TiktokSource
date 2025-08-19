package com.ss.android.ugc.aweme.search.helper;

import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;

/* loaded from: classes20.dex */
public final class SearchWordTypeManager {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(760));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(761));

    public static Keva LIZ() {
        return (Keva) LIZ.getValue();
    }

    public static Keva LIZJ() {
        return (Keva) LIZIZ.getValue();
    }

    public static String LIZIZ(String str) {
        if (str == null || !LIZJ().contains(str)) {
            return null;
        }
        return LIZJ().getString(str, "");
    }

    @JvmStatic
    public static final void LIZLLL(String str) {
        if (str == null) {
            return;
        }
        if (LIZ().contains(str)) {
            LIZ().storeString(str, "");
        }
        if (LIZJ().contains(str)) {
            LIZJ().storeString(str, "");
        }
    }
}
