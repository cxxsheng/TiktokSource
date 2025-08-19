package com.bytedance.android.window.shop.holder.factory;

import X.C0NJ3;
import X.C0NL6;
import X.C0NPE;
import X.C606080Nj9;
import androidx.fragment.app.Fragment;
import com.bytedance.android.window.shop.holder.WindowDynamicHolder;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes7.dex */
public final class WindowDynamicHolderFactory extends C0NJ3 {
    public static final WindowDynamicHolderFactory LIZ = new WindowDynamicHolderFactory();
    public static final Lazy LIZIZ;
    public static final Map<Integer, Function2<Fragment, C606080Nj9, C0NL6<? extends C0NPE>>> LIZJ;

    @Override // X.C0NJ3
    public final Map<Integer, Function2<Fragment, C606080Nj9, C0NL6<? extends C0NPE>>> LIZIZ() {
        return LIZJ;
    }

    static {
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(451));
        LIZIZ = lazy;
        List list = (List) lazy.getValue();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10)), 16));
        for (Object obj : list) {
            ((Number) obj).intValue();
            linkedHashMap.put(obj, new WindowDynamicHolderFactory$windowHolderCreators$1$1(LIZ));
        }
        LIZJ = linkedHashMap;
    }

    @Override // X.C0NJ3
    public final C0NL6<? extends C0NPE> LIZ(int i, Fragment fragment, C606080Nj9 config) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(config, "config");
        if (!((List) LIZIZ.getValue()).contains(Integer.valueOf(i))) {
            return null;
        }
        return new WindowDynamicHolder(fragment);
    }
}
