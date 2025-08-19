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
public final class WindowVideoHolderFactory extends C0NJ3 {
    public static final WindowVideoHolderFactory LIZ;
    public static final Map<Integer, Function2<Fragment, C606080Nj9, C0NL6<? extends C0NPE>>> LIZIZ;

    @Override // X.C0NJ3
    public final Map<Integer, Function2<Fragment, C606080Nj9, C0NL6<? extends C0NPE>>> LIZIZ() {
        return LIZIZ;
    }

    static {
        WindowVideoHolderFactory windowVideoHolderFactory = new WindowVideoHolderFactory();
        LIZ = windowVideoHolderFactory;
        LIZIZ = MapsKt__MapsKt.mapOf(TuplesKt.to(201, new WindowVideoHolderFactory$windowHolderCreators$1(windowVideoHolderFactory)), TuplesKt.to(202, new WindowVideoHolderFactory$windowHolderCreators$2(windowVideoHolderFactory)), TuplesKt.to(203, new WindowVideoHolderFactory$windowHolderCreators$3(windowVideoHolderFactory)), TuplesKt.to(204, new WindowVideoHolderFactory$windowHolderCreators$4(windowVideoHolderFactory)), TuplesKt.to(205, new WindowVideoHolderFactory$windowHolderCreators$5(windowVideoHolderFactory)), TuplesKt.to(206, new WindowVideoHolderFactory$windowHolderCreators$6(windowVideoHolderFactory)), TuplesKt.to(207, new WindowVideoHolderFactory$windowHolderCreators$7(windowVideoHolderFactory)), TuplesKt.to(208, new WindowVideoHolderFactory$windowHolderCreators$8(windowVideoHolderFactory)));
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
