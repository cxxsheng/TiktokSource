package com.ss.android.ugc.aweme.im.abtest;

import X.C1740710vI2;
import X.C1754760veh;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;

@ABKey("im_conversation_enhance_delete_tips")
/* loaded from: classes29.dex */
public final class IMDeleteSessionTipsExpr {

    @Group(isDefault = true, value = "线上对照")
    public static final C1754760veh LIZ = new C1754760veh();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(172));

    public static C1754760veh LIZLLL() {
        return (C1754760veh) LIZIZ.getValue();
    }

    public static String LIZIZ() {
        String strLIZLLL;
        if (!LIZLLL().LJIIIIZZ() || (strLIZLLL = LIZLLL().LIZLLL()) == null || strLIZLLL.length() == 0) {
            return "去处理";
        }
        return strLIZLLL;
    }

    public static String LIZ() {
        String strLIZIZ;
        if (!LIZLLL().LJIIIIZZ() || (strLIZIZ = LIZLLL().LIZIZ()) == null || strLIZIZ.length() == 0) {
            return C1740710vI2.LIZJ().getString(R.string.__res_0x7f1145d2);
        }
        return strLIZIZ;
    }

    public static String LIZJ() {
        String strLJIIIZ;
        if (!LIZLLL().LJIIIIZZ() || (strLJIIIZ = LIZLLL().LJIIIZ()) == null || strLJIIIZ.length() == 0) {
            return C1740710vI2.LIZJ().getString(R.string.__res_0x7f113d65);
        }
        return strLJIIIZ;
    }
}
