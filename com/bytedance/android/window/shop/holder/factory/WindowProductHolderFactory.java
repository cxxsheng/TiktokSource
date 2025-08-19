package com.bytedance.android.window.shop.holder.factory;

import X.C0NJ3;
import X.C0NL6;
import X.C0NPE;
import X.C596700NLt;
import X.C606080Nj9;
import androidx.fragment.app.Fragment;
import com.vivo.push.BuildConfig;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class WindowProductHolderFactory extends C0NJ3 {
    public static final WindowProductHolderFactory LIZ;
    public static final Map<Integer, Function2<Fragment, C606080Nj9, C0NL6<? extends C0NPE>>> LIZIZ;

    @Override // X.C0NJ3
    public final Map<Integer, Function2<Fragment, C606080Nj9, C0NL6<? extends C0NPE>>> LIZIZ() {
        return LIZIZ;
    }

    static {
        WindowProductHolderFactory windowProductHolderFactory = new WindowProductHolderFactory();
        LIZ = windowProductHolderFactory;
        LIZIZ = MapsKt__MapsKt.mapOf(TuplesKt.to(3003, new WindowProductHolderFactory$windowHolderCreators$1(windowProductHolderFactory)), TuplesKt.to(3004, new WindowProductHolderFactory$windowHolderCreators$2(windowProductHolderFactory)), TuplesKt.to(3002, new WindowProductHolderFactory$windowHolderCreators$3(windowProductHolderFactory)), TuplesKt.to(3005, new WindowProductHolderFactory$windowHolderCreators$4(windowProductHolderFactory)), TuplesKt.to(2508, new WindowProductHolderFactory$windowHolderCreators$5(windowProductHolderFactory)), TuplesKt.to(2507, new WindowProductHolderFactory$windowHolderCreators$6(windowProductHolderFactory)), TuplesKt.to(101, new WindowProductHolderFactory$windowHolderCreators$7(windowProductHolderFactory)), TuplesKt.to(103, new WindowProductHolderFactory$windowHolderCreators$8(windowProductHolderFactory)), TuplesKt.to(Integer.valueOf(BuildConfig.VERSION_CODE), new WindowProductHolderFactory$windowHolderCreators$9(windowProductHolderFactory)), TuplesKt.to(505, new WindowProductHolderFactory$windowHolderCreators$10(windowProductHolderFactory)), TuplesKt.to(501, new WindowProductHolderFactory$windowHolderCreators$11(windowProductHolderFactory)), TuplesKt.to(102, new WindowProductHolderFactory$windowHolderCreators$12(windowProductHolderFactory)), TuplesKt.to(302, new WindowProductHolderFactory$windowHolderCreators$13(windowProductHolderFactory)), TuplesKt.to(402, new WindowProductHolderFactory$windowHolderCreators$14(windowProductHolderFactory)), TuplesKt.to(309, new WindowProductHolderFactory$windowHolderCreators$15(C596700NLt.w)));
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
