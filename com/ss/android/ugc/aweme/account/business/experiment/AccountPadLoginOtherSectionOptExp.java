package com.ss.android.ugc.aweme.account.business.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

@ABKey("account_pad_page_bottom_up")
/* loaded from: classes13.dex */
public final class AccountPadLoginOtherSectionOptExp {
    public static final Lazy LIZ;
    public static final boolean LIZIZ;

    static {
        boolean z;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(203));
        LIZ = lazy;
        if (((Number) lazy.getValue()).intValue() > 0) {
            z = true;
        } else {
            z = false;
        }
        LIZIZ = z;
    }
}
