package com.ss.android.ugc.aweme.legoImp.dex2oat;

import X.C468000IGt;
import X.C777100UTp;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.dataplatform.ExperimentManager;
import com.bytedance.dataplatform.client.ClientDataSource;
import com.bytedance.dataplatform.client.ClientGroup;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.legoImp.dex2oat.ab.AdaptiveDowngradeAB;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes21.dex */
public final class AdaptiveDowngradeService {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS317S0000000_19.get$arr$(743));

    public static Keva LIZIZ() {
        return (Keva) LIZ.getValue();
    }

    public static void LIZ() {
        C777100UTp c777100UTp = AdaptiveDowngradeAB.LIZ;
        String string = Keva.getRepo("dex2oat_adaptive_downgrade_repo").getString("key_vid", "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        if (string.length() > 0) {
            ExperimentManager.getExperimentValue("dex2oat_adapter_downgrade_expose_vid", Integer.TYPE, 0, false, true, new ClientDataSource("com.ss.android.ugc.aweme.legoImp.dex2oat.ab.AdaptiveDowngradeAB", 0.0d, "launch", new String[]{"dex2oat_adapter_downgrade_expose_vid"}, new ClientGroup(string, 1.0d, 0)));
        }
    }

    public static void LIZJ(int i, Context context) {
        long jLongValue;
        long jLongValue2;
        if (i != 0) {
            if (i == 1 && context != null) {
                Lazy lazy = AdaptiveDowngradeAB.LIZIZ;
                Boolean boolLIZ = ((C777100UTp) lazy.getValue()).LIZ();
                if (boolLIZ != null && boolLIZ.booleanValue()) {
                    String strLIZ = C468000IGt.LIZIZ(context).LIZ("release_build", "default_version");
                    if (!TextUtils.equals(strLIZ, LIZIZ().getString("last_fails_version", "default_version"))) {
                        Long lLIZLLL = ((C777100UTp) lazy.getValue()).LIZLLL();
                        if (lLIZLLL != null) {
                            jLongValue = lLIZLLL.longValue();
                        } else {
                            jLongValue = 1;
                        }
                        Long lLIZJ = ((C777100UTp) lazy.getValue()).LIZJ();
                        if (lLIZJ != null) {
                            jLongValue2 = lLIZJ.longValue();
                        } else {
                            jLongValue2 = 16;
                        }
                        long jCoerceIn = RangesKt___RangesKt.coerceIn(LIZIZ().getLong("total_gap", 0L) * 2, jLongValue, jLongValue2);
                        LIZIZ().storeLong("total_gap", jCoerceIn);
                        LIZIZ().storeLong("remaining_gap", jCoerceIn);
                        LIZIZ().storeString("last_fails_version", strLIZ);
                        LIZIZ().storeString("last_update_version", strLIZ);
                    }
                }
                Keva repo = Keva.getRepo("dex2oat_adaptive_downgrade_repo");
                String strLIZIZ = ((C777100UTp) lazy.getValue()).LIZIZ();
                if (strLIZIZ == null) {
                    strLIZIZ = "";
                }
                repo.storeString("key_vid", strLIZIZ);
                LIZ();
                return;
            }
            return;
        }
        LIZIZ().clear();
    }
}
