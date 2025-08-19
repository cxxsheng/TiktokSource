package com.ss.android.ugc.aweme.homepage.experiment;

import X.C1FK1;
import X.C1FK6;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("homepage_tab_badge_config")
/* loaded from: classes47.dex */
public final class HomePageTabDotSizeV2ExpProxy implements C1FK6 {
    public static final HomePageTabDotSizeV2ExpProxy LIZ = new HomePageTabDotSizeV2ExpProxy();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(338));
    public static final Lazy LIZJ;
    public static final Lazy LIZLLL;
    public static final Lazy LJ;

    @Override // X.C1FK6
    public final C1FK1 LIZIZ() {
        return (C1FK1) LJ.getValue();
    }

    @Override // X.C1FK6
    public final boolean isEnable() {
        return ((Boolean) LIZLLL.getValue()).booleanValue();
    }

    static {
        AFLambdaS348S0000000_50 initializer = AFLambdaS348S0000000_50.get$arr$(339);
        Intrinsics.checkNotNullParameter(initializer, "initializer");
        LIZJ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) initializer);
        LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(337));
        LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(336));
    }

    @Override // X.C1FK6
    public final C1FK1 LIZ(float f) {
        C1FK1[] c1fk1Arr;
        float fFloatValue;
        Object obj = null;
        if (!((Boolean) LIZLLL.getValue()).booleanValue() || (c1fk1Arr = (C1FK1[]) LIZIZ.getValue()) == null || c1fk1Arr.length == 0) {
            return null;
        }
        List listSortedWith = ArraysKt___ArraysKt.sortedWith(c1fk1Arr, (Comparator) LIZJ.getValue());
        Iterator it = listSortedWith.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            Float fLJIIZILJ = ((C1FK1) next).LJIIZILJ();
            if (fLJIIZILJ != null) {
                fFloatValue = fLJIIZILJ.floatValue();
            } else {
                fFloatValue = 0.0f;
            }
            if (fFloatValue > f) {
                obj = next;
                break;
            }
        }
        C1FK1 c1fk1 = (C1FK1) obj;
        if (c1fk1 == null) {
            return (C1FK1) CollectionsKt___CollectionsKt.last(listSortedWith);
        }
        return c1fk1;
    }
}
