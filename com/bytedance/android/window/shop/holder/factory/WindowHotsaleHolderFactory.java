package com.bytedance.android.window.shop.holder.factory;

import X.C0NJ3;
import X.C0NL6;
import X.C0NPE;
import X.C606080Nj9;
import androidx.fragment.app.Fragment;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class WindowHotsaleHolderFactory extends C0NJ3 {
    public static final WindowHotsaleHolderFactory LIZ;
    public static final Map<Integer, Function2<Fragment, C606080Nj9, C0NL6<? extends C0NPE>>> LIZIZ;

    @Override // X.C0NJ3
    public final Map<Integer, Function2<Fragment, C606080Nj9, C0NL6<? extends C0NPE>>> LIZIZ() {
        return LIZIZ;
    }

    static {
        WindowHotsaleHolderFactory windowHotsaleHolderFactory = new WindowHotsaleHolderFactory();
        LIZ = windowHotsaleHolderFactory;
        LIZIZ = MapsKt__MapsKt.mapOf(TuplesKt.to(303, new WindowHotsaleHolderFactory$windowHolderCreators$1(windowHotsaleHolderFactory)), TuplesKt.to(302, new WindowHotsaleHolderFactory$windowHolderCreators$2(windowHotsaleHolderFactory)), TuplesKt.to(301, new WindowHotsaleHolderFactory$windowHolderCreators$3(windowHotsaleHolderFactory)), TuplesKt.to(2506, new WindowHotsaleHolderFactory$windowHolderCreators$4(windowHotsaleHolderFactory)), TuplesKt.to(305, new WindowHotsaleHolderFactory$windowHolderCreators$5(windowHotsaleHolderFactory)), TuplesKt.to(307, new WindowHotsaleHolderFactory$windowHolderCreators$6(windowHotsaleHolderFactory)), TuplesKt.to(308, new WindowHotsaleHolderFactory$windowHolderCreators$7(windowHotsaleHolderFactory)), TuplesKt.to(2505, new WindowHotsaleHolderFactory$windowHolderCreators$8(windowHotsaleHolderFactory)));
    }

    @Override // X.C0NJ3
    public final C0NL6<? extends C0NPE> LIZ(int i, Fragment fragment, C606080Nj9 config) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(config, "config");
        Function2<Fragment, C606080Nj9, C0NL6<? extends C0NPE>> function2 = LIZIZ.get(Integer.valueOf(i));
        if (function2 != null) {
            return function2.invoke(fragment, config);
        }
        return null;
    }
}
