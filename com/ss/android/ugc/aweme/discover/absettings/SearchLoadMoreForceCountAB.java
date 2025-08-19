package com.ss.android.ugc.aweme.discover.absettings;

import X.C1171990gUk;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;

@ABKey("search_load_more_force_count")
/* loaded from: classes20.dex */
public final class SearchLoadMoreForceCountAB {
    public static final SearchLoadMoreForceCountAB LIZ = new SearchLoadMoreForceCountAB();

    @Group("默认值")
    public static final Map<String, C1171990gUk> LIZIZ = MapsKt__MapsKt.emptyMap();
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(106));

    @JvmStatic
    public static final C1171990gUk LIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        LIZ.getClass();
        C1171990gUk c1171990gUk = (C1171990gUk) ((Map) LIZJ.getValue()).get(key);
        if (c1171990gUk == null) {
            return new C1171990gUk(0, 8, 10);
        }
        return c1171990gUk;
    }

    public static int LIZIZ(int i, Object obj) {
        if (obj instanceof Integer) {
            return ((Number) obj).intValue();
        }
        if (!(obj instanceof Double)) {
            return i;
        }
        return (int) ((Number) obj).doubleValue();
    }
}
