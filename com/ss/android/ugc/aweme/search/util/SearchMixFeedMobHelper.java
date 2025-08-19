package com.ss.android.ugc.aweme.search.util;

import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchMixFeedMobHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(550));

    @JvmStatic
    public static final ItemMobParam LIZ(int i, int i2) {
        Reference reference;
        Map map = (Map) ((Map) LIZ.getValue()).get(Integer.valueOf(i));
        if (map != null && (reference = (Reference) map.get(Integer.valueOf(i2))) != null) {
            return (ItemMobParam) reference.get();
        }
        return null;
    }

    @JvmStatic
    public static final void LIZIZ(int i, int i2, ItemMobParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        Map map = (Map) ((Map) LIZ.getValue()).get(Integer.valueOf(i));
        if (map == null) {
            return;
        }
        map.put(Integer.valueOf(i2), new WeakReference(param));
    }
}
