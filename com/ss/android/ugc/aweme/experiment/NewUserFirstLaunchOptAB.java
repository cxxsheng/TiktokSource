package com.ss.android.ugc.aweme.experiment;

import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.ClientExpManager;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.feed.Feed0VVManagerUtils;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.security.SecureRandom;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final class NewUserFirstLaunchOptAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((NewUserFirstLaunchOptAB$kevaRepo$2) new Function0<Keva>() { // from class: com.ss.android.ugc.aweme.experiment.NewUserFirstLaunchOptAB$kevaRepo$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Keva invoke() {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ab_repo_cold_boot", 1);
        }
    });
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((NewUserFirstLaunchOptAB$expResult$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.experiment.NewUserFirstLaunchOptAB$expResult$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            int i = -1;
            if (Feed0VVManagerUtils.isFirstInstallAndFirstLaunch().booleanValue()) {
                Lazy lazy = NewUserFirstLaunchOptAB.LIZ;
                int i2 = ((Keva) lazy.getValue()).getInt("key_new_user_first_launch_opt_ab", -1);
                if (i2 == -1) {
                    int iNextInt = new SecureRandom().nextInt(1200);
                    if (iNextInt < 300) {
                        i = 0;
                    } else if (iNextInt < 600) {
                        i = 1;
                    } else if (iNextInt < 900) {
                        i = 2;
                    } else if (iNextInt < 1200) {
                        i = 3;
                    }
                    ((Keva) lazy.getValue()).storeInt("key_new_user_first_launch_opt_ab", i);
                } else {
                    i = i2;
                }
            }
            return Integer.valueOf(i);
        }
    });

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [T, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r0v6, types: [T, java.lang.Boolean] */
    public static boolean LIZIZ() {
        boolean z;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        CallResult callResult = callScope.getCallResult();
        if (((Number) LIZIZ.getValue()).intValue() > 1) {
            z = true;
        } else {
            z = false;
        }
        callResult.value = Boolean.valueOf(z);
        callScope.setHasMatched(true);
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        return ((Boolean) callScope.getCallResult().value).booleanValue();
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [T, java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r0v7, types: [T, kotlin.Unit] */
    @JvmStatic
    public static final void LIZ() {
        int intValue;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        CallResult callResult = callScope.getCallResult();
        int i = ((Keva) LIZ.getValue()).getInt("key_new_user_first_launch_opt_ab", -1);
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        return;
                    } else {
                        intValue = ABManager.getInstance().getIntValue(true, "new_user_first_launch_opt_5_4", ClientExpManager.new_user_first_launch_opt_5_4());
                    }
                } else {
                    intValue = ABManager.getInstance().getIntValue(true, "new_user_first_launch_opt_5_3", ClientExpManager.new_user_first_launch_opt_5_3());
                }
            } else {
                intValue = ABManager.getInstance().getIntValue(true, "new_user_first_launch_opt_5_2", ClientExpManager.new_user_first_launch_opt_5_2());
            }
        } else {
            intValue = ABManager.getInstance().getIntValue(true, "new_user_first_launch_opt_5_1", ClientExpManager.new_user_first_launch_opt_5_1());
        }
        callResult.value = Integer.valueOf(intValue);
        callScope.setHasMatched(true);
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }
}
