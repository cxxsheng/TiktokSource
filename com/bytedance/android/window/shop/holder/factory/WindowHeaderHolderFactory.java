package com.bytedance.android.window.shop.holder.factory;

import X.C0NJ3;
import X.C0NL6;
import X.C0NPE;
import X.C606080Nj9;
import androidx.fragment.app.Fragment;
import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS951S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class WindowHeaderHolderFactory extends C0NJ3 {
    public static final WindowHeaderHolderFactory LIZ;
    public static final Map<Integer, Function2<Fragment, C606080Nj9, C0NL6<? extends C0NPE>>> LIZIZ;

    @Override // X.C0NJ3
    public final Map<Integer, Function2<Fragment, C606080Nj9, C0NL6<? extends C0NPE>>> LIZIZ() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<Integer, Function2<Fragment, C606080Nj9, C0NL6<? extends C0NPE>>> entry : LIZIZ.entrySet()) {
            linkedHashMap.put(Integer.valueOf(entry.getKey().intValue()), new ALambdaS951S0100000_14(entry.getValue(), (Function2<? super ECUIPromotion, ? super Integer, Unit>) 41));
        }
        return linkedHashMap;
    }

    static {
        WindowHeaderHolderFactory windowHeaderHolderFactory = new WindowHeaderHolderFactory();
        LIZ = windowHeaderHolderFactory;
        LIZIZ = MapsKt__MapsKt.mapOf(TuplesKt.to(701, new WindowHeaderHolderFactory$windowHolderCreators$1(windowHeaderHolderFactory)), TuplesKt.to(702, new WindowHeaderHolderFactory$windowHolderCreators$2(windowHeaderHolderFactory)), TuplesKt.to(704, new WindowHeaderHolderFactory$windowHolderCreators$3(windowHeaderHolderFactory)), TuplesKt.to(705, new WindowHeaderHolderFactory$windowHolderCreators$4(windowHeaderHolderFactory)), TuplesKt.to(998, new WindowHeaderHolderFactory$windowHolderCreators$5(windowHeaderHolderFactory)), TuplesKt.to(703, new WindowHeaderHolderFactory$windowHolderCreators$6(windowHeaderHolderFactory)), TuplesKt.to(999, new WindowHeaderHolderFactory$windowHolderCreators$7(windowHeaderHolderFactory)));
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
