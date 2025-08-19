package com.bytedance.ies.security.logbook;

import X.C1237280iC3;
import X.C1241910iJW;
import X.C1242090iJo;
import X.InterfaceC1241370iIe;
import com.bytedance.squirtle.security.logbook.ILogbookService;
import java.io.File;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class SecLogbookBooster implements InterfaceC1241370iIe {
    public static boolean LIZIZ;
    public static final SecLogbookBooster LIZ = new SecLogbookBooster();
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(40));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(41));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(42));

    @Override // X.InterfaceC1241370iIe
    public final void LIZ() {
        if (!LIZIZ) {
            Lazy lazy = LIZJ;
            Object value = lazy.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            Lazy lazy2 = LJ;
            ((ILogbookService) value).LJFF((C1241910iJW) lazy2.getValue());
            Object value2 = lazy.getValue();
            Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
            Lazy lazy3 = LIZLLL;
            ((ILogbookService) value2).LIZ((C1242090iJo) lazy3.getValue());
            if (((C1242090iJo) lazy3.getValue()).LIZ() || ((C1241910iJW) lazy2.getValue()).LIZ()) {
                File fileLIZ = C1237280iC3.LIZ("router_rules.json");
                File fileLIZ2 = C1237280iC3.LIZ("hybrid_rules.json");
                Object value3 = lazy.getValue();
                Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
                ((ILogbookService) value3).LJI(fileLIZ, fileLIZ2);
            }
            LIZIZ = true;
        }
    }
}
