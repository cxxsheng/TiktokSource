package com.ss.android.ugc.aweme.feed.ui.seekbar.exp;

import X.C1681490tkW;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;

@ABKey("bottom_tab_scroll")
/* loaded from: classes28.dex */
public final class BottomTabScrollExperiment {

    @Group(isDefault = true, value = "默认")
    public static final C1681490tkW LIZ = new C1681490tkW();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(414));

    public static boolean LIZ() {
        if (((C1681490tkW) LIZIZ.getValue()).LIZIZ() == 1) {
            return true;
        }
        return false;
    }
}
