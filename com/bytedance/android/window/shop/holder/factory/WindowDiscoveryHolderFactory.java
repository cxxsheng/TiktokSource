package com.bytedance.android.window.shop.holder.factory;

import X.C0NJ3;
import X.C0NL6;
import X.C0NPE;
import X.C606080Nj9;
import androidx.fragment.app.Fragment;
import com.bytedance.android.window.shop.holder.WindowExploreProductHolder;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class WindowDiscoveryHolderFactory extends C0NJ3 {
    public static final WindowDiscoveryHolderFactory LIZ;
    public static final Map<Integer, Function2<Fragment, C606080Nj9, C0NL6<? extends C0NPE>>> LIZIZ;

    @Override // X.C0NJ3
    public final Map<Integer, Function2<Fragment, C606080Nj9, C0NL6<? extends C0NPE>>> LIZIZ() {
        return LIZIZ;
    }

    static {
        WindowDiscoveryHolderFactory windowDiscoveryHolderFactory = new WindowDiscoveryHolderFactory();
        LIZ = windowDiscoveryHolderFactory;
        LIZIZ = MapsKt__MapsJVMKt.mapOf(TuplesKt.to(402, new WindowDiscoveryHolderFactory$windowHolderCreators$1(windowDiscoveryHolderFactory)));
    }

    @Override // X.C0NJ3
    public final C0NL6<? extends C0NPE> LIZ(int i, Fragment fragment, C606080Nj9 config) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(config, "config");
        if (i == 402) {
            return new WindowExploreProductHolder(fragment);
        }
        return null;
    }
}
