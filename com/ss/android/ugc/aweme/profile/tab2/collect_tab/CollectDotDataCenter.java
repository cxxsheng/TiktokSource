package com.ss.android.ugc.aweme.profile.tab2.collect_tab;

import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;

/* loaded from: classes33.dex */
public final class CollectDotDataCenter {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(594));

    public static Object LIZ(int i) {
        Object obj = ((Map) LIZ.getValue()).get(Integer.valueOf(i));
        if (obj == null) {
            return null;
        }
        return obj;
    }
}
