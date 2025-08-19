package com.ss.android.ugc.aweme.feed.experiment;

import X.C780750UdC;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

@ABKey("feed_cold_boot_module_add_opt")
/* loaded from: classes13.dex */
public final class FeedColdBootModuleAddOpt {

    @Group(isDefault = true, value = "线上对照")
    public static final C780750UdC LIZ = new C780750UdC(false, 0, false, false, false, null, null, CollectionsKt__CollectionsKt.emptyList());
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(541));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(545));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(540));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(542));
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(543));
    public static final Lazy LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(544));

    public static C780750UdC LIZ() {
        return (C780750UdC) LIZIZ.getValue();
    }

    public static final boolean LIZIZ() {
        return ((Boolean) LIZJ.getValue()).booleanValue();
    }

    public static boolean LIZJ(int i, String str) {
        if (i == 0) {
            return true;
        }
        if (str == null) {
            return false;
        }
        return LIZ().LIZLLL().contains(str);
    }
}
