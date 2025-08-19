package com.bytedance.android.ug.expore.exp;

import X.C461730Hwu;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.aweme.experiment.LaunchCostOptAB;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;

@ABKey("ug_launch_guess_experiment")
/* loaded from: classes.dex */
public final class UGLaunchGuessExperiment {

    @Group(english = "default", isDefault = true, value = "默认")
    public static final C461730Hwu LIZ = new C461730Hwu();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((UGLaunchGuessExperiment$configFromKeva$2) new Function0<C461730Hwu>() { // from class: com.bytedance.android.ug.expore.exp.UGLaunchGuessExperiment$configFromKeva$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C461730Hwu invoke() {
            Lazy lazy = LaunchCostOptAB.LIZ;
            Object objFromJson = null;
            String string = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("launch_cost_opt_ab_repo", 1).getString("key_ug_launch_guess", null);
            if (!TextUtils.isEmpty(string)) {
                objFromJson = GsonProtectorUtils.fromJson(GsonUtil.getGson(), string, (Class<Object>) C461730Hwu.class);
            }
            C461730Hwu c461730Hwu = (C461730Hwu) objFromJson;
            if (c461730Hwu == null) {
                C461730Hwu c461730Hwu2 = UGLaunchGuessExperiment.LIZ;
                return UGLaunchGuessExperiment.LIZ;
            }
            return c461730Hwu;
        }
    });

    @JvmStatic
    public static final C461730Hwu LIZ() {
        if ((((Number) LaunchCostOptAB.LIZ.getValue()).intValue() & 1) > 0) {
            return (C461730Hwu) LIZIZ.getValue();
        }
        return (C461730Hwu) ABManager.getInstance().getValueSafely(true, "ug_launch_guess_experiment", 31744, C461730Hwu.class, LIZ);
    }
}
