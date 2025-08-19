package com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.exp;

import X.C1091360eOh;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.Intrinsics;

@ABKey("lpp_function_config_v2")
/* loaded from: classes18.dex */
public final class LPPFunctionConfigV2 {

    @Group(isDefault = true, value = "线上对照")
    public static final C1091360eOh LIZ = new C1091360eOh(false, new String[0], false);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(424));

    public static boolean LIZIZ() {
        Lazy lazy = LIZIZ;
        if (!((C1091360eOh) lazy.getValue()).LIZ()) {
            return false;
        }
        String[] strArrLIZJ = ((C1091360eOh) lazy.getValue()).LIZJ();
        if (strArrLIZJ == null) {
            strArrLIZJ = new String[0];
        }
        if (!ArraysKt___ArraysKt.contains(strArrLIZJ, "default")) {
            return false;
        }
        return true;
    }

    public static boolean LIZLLL(String enterFromWithSubScene) {
        Intrinsics.checkNotNullParameter(enterFromWithSubScene, "enterFromWithSubScene");
        if (!LIZJ(enterFromWithSubScene) && !LIZIZ()) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ(java.lang.String r4) {
        /*
            java.lang.String r0 = "enterFromWithSubScene"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            kotlin.Lazy r1 = com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.exp.LPPFunctionConfigV2.LIZIZ
            java.lang.Object r0 = r1.getValue()
            X.0eOh r0 = (X.C1091360eOh) r0
            boolean r0 = r0.LIZ()
            r3 = 1
            r2 = 0
            if (r0 == 0) goto L2c
            java.lang.Object r0 = r1.getValue()
            X.0eOh r0 = (X.C1091360eOh) r0
            java.lang.String[] r1 = r0.LIZJ()
            if (r1 != 0) goto L23
            java.lang.String[] r1 = new java.lang.String[r2]
        L23:
            java.lang.String r0 = "common"
            boolean r0 = kotlin.collections.ArraysKt.contains(r1, r0)
            if (r0 == 0) goto L2c
        L2b:
            return r3
        L2c:
            boolean r0 = LIZLLL(r4)
            if (r0 != 0) goto L2b
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.exp.LPPFunctionConfigV2.LIZ(java.lang.String):boolean");
    }

    public static boolean LIZJ(String enterFromWithSubScene) {
        Intrinsics.checkNotNullParameter(enterFromWithSubScene, "enterFromWithSubScene");
        Lazy lazy = LIZIZ;
        if (!((C1091360eOh) lazy.getValue()).LIZ()) {
            return false;
        }
        String[] strArrLIZJ = ((C1091360eOh) lazy.getValue()).LIZJ();
        if (strArrLIZJ == null) {
            strArrLIZJ = new String[0];
        }
        if (!ArraysKt___ArraysKt.contains(strArrLIZJ, enterFromWithSubScene)) {
            return false;
        }
        return true;
    }
}
