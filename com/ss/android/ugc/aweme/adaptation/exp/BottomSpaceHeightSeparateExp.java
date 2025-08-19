package com.ss.android.ugc.aweme.adaptation.exp;

import X.C14HG;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;

@ABKey("bottom_space_height_separate")
/* loaded from: classes36.dex */
public final class BottomSpaceHeightSeparateExp {

    @Group(isDefault = true, value = "线上对照")
    public static final C14HG LIZ = new C14HG(false, 49);
    public static final Lazy LIZIZ;

    public static boolean LIZ() {
        C14HG c14hg = (C14HG) LIZIZ.getValue();
        if (c14hg == null || !c14hg.LIZIZ() || !BottomTabHeightOptimizeExp.LIZIZ()) {
            return false;
        }
        return true;
    }

    static {
        new C14HG(true, 49);
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(134));
    }
}
