package com.ss.android.ugc.aweme.mate.obd.experiment;

import X.C118G;
import X.C118I;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;

@SettingsKey("mate_onboarding_config")
/* loaded from: classes33.dex */
public final class MateObdConfigSettings {

    @Group(isDefault = true, value = "默认配置")
    public static final C118I LIZ = new C118I();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS336S0000000_38.get$arr$(439));

    public static C118I LIZ() {
        return (C118I) LIZIZ.getValue();
    }

    public static String LIZJ(int i) {
        String strLJIIIIZZ = LIZIZ(i).LJIIIIZZ();
        if (strLJIIIIZZ == null) {
            return "发送朋友申请";
        }
        return strLJIIIIZZ;
    }

    public static C118G LIZIZ(int i) {
        if (i != 2) {
            if (i != 4) {
                C118G c118gLIZIZ = LIZ().LIZIZ();
                if (c118gLIZIZ == null) {
                    return C118I.LJ;
                }
                return c118gLIZIZ;
            }
            C118G c118gLIZLLL = LIZ().LIZLLL();
            if (c118gLIZLLL != null) {
                return c118gLIZLLL;
            }
            return C118I.LJI;
        }
        C118G c118gLIZJ = LIZ().LIZJ();
        if (c118gLIZJ != null) {
            return c118gLIZJ;
        }
        return C118I.LJFF;
    }
}
