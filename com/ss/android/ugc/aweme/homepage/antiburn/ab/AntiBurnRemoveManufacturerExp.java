package com.ss.android.ugc.aweme.homepage.antiburn.ab;

import X.C837710Wms;
import X.C837750Wmw;
import android.os.Build;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.Intrinsics;

@ABKey("anti_burn_remove_manufacturer_strategy")
/* loaded from: classes14.dex */
public final class AntiBurnRemoveManufacturerExp {

    @Group(isDefault = true, value = "线上对照")
    public static final C837750Wmw LIZ = new C837750Wmw(null, null, null, null);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) AFLambdaS318S0000000_20.get$arr$(414));

    public static C837710Wms LIZ() {
        C837750Wmw c837750Wmw = (C837750Wmw) LIZIZ.getValue();
        if (c837750Wmw != null) {
            return c837750Wmw.LIZLLL();
        }
        return null;
    }

    public static boolean LIZIZ() {
        List<String> listLIZ;
        String BRAND = Build.BRAND;
        Intrinsics.checkNotNullExpressionValue(BRAND, "BRAND");
        String lowerCase = BRAND.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        C837750Wmw c837750Wmw = (C837750Wmw) LIZIZ.getValue();
        if (c837750Wmw != null && (listLIZ = c837750Wmw.LIZ()) != null) {
            if ((listLIZ instanceof Collection) && listLIZ.isEmpty()) {
                return false;
            }
            Iterator<T> it = listLIZ.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(it.next(), lowerCase)) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }
}
