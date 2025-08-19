package defpackage;

import X.C02R0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class m2 {
    public static final void LIZ(C02R0 c02r0, List<C02R0> list, C02R0 c02r02) {
        Collection<C02R0> collectionValues = c02r02.LIZJ.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        for (C02R0 c02r03 : collectionValues) {
            if (c02r03.LIZJ.isEmpty()) {
                if (!Intrinsics.areEqual(c02r0, c02r02)) {
                    ((ArrayList) list).add(c02r02);
                }
            } else {
                Intrinsics.checkNotNull(c02r03);
                LIZ(c02r0, list, c02r03);
            }
        }
    }
}
