package com.ss.android.ugc.aweme.im.abtest;

import X.C1919210zvw;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;

@ABKey("im_new_title_bar_refactor_exp_2")
/* loaded from: classes33.dex */
public final class IMNewTitleBarRefactorExp2 {

    @Group(isDefault = true, value = "线上")
    public static final C1919210zvw LIZ = new C1919210zvw(Boolean.FALSE, Boolean.FALSE, Boolean.FALSE, Boolean.FALSE);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(364));

    public static boolean LIZ(boolean z) {
        if (z) {
            Boolean boolLIZIZ = ((C1919210zvw) LIZIZ.getValue()).LIZIZ();
            if (boolLIZIZ != null) {
                return boolLIZIZ.booleanValue();
            }
            return false;
        }
        Boolean boolLIZ = ((C1919210zvw) LIZIZ.getValue()).LIZ();
        if (boolLIZ != null) {
            return boolLIZ.booleanValue();
        }
        return false;
    }

    public static boolean LIZIZ(boolean z) {
        if (z) {
            Boolean boolLIZLLL = ((C1919210zvw) LIZIZ.getValue()).LIZLLL();
            if (boolLIZLLL != null) {
                return boolLIZLLL.booleanValue();
            }
            return false;
        }
        Boolean boolLIZJ = ((C1919210zvw) LIZIZ.getValue()).LIZJ();
        if (boolLIZJ != null) {
            return boolLIZJ.booleanValue();
        }
        return false;
    }
}
