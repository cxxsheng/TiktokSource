package com.ss.android.ugc.aweme.experiment;

import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.feed.Feed0VVManagerUtils;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.security.SecureRandom;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class JXNewUserFirstLaunchOptAB {
    public static final Keva LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync("ab_repo_cold_boot", 1);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((JXNewUserFirstLaunchOptAB$mFirstInstallAndFirstLaunch$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.experiment.JXNewUserFirstLaunchOptAB$mFirstInstallAndFirstLaunch$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            Keva keva = JXNewUserFirstLaunchOptAB.LIZ;
            Keva keva2 = JXNewUserFirstLaunchOptAB.LIZ;
            boolean zBooleanValue = false;
            if (keva2.getInt("new_user_first_install", 0) == 0) {
                Boolean boolIsFirstInstallAndFirstLaunch = Feed0VVManagerUtils.isFirstInstallAndFirstLaunch();
                Intrinsics.checkNotNullExpressionValue(boolIsFirstInstallAndFirstLaunch, "isFirstInstallAndFirstLaunch(...)");
                zBooleanValue = boolIsFirstInstallAndFirstLaunch.booleanValue();
                if (!zBooleanValue) {
                    keva2.storeInt("new_user_first_install", 1);
                }
            }
            return Boolean.valueOf(zBooleanValue);
        }
    });
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy((JXNewUserFirstLaunchOptAB$jxNewUserOpt721$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.experiment.JXNewUserFirstLaunchOptAB$jxNewUserOpt721$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            return Integer.valueOf(JXNewUserFirstLaunchOptAB.LIZJ(1.0f, "jx_new_user_1"));
        }
    });
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy((JXNewUserFirstLaunchOptAB$jxNewUserOpt804$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.experiment.JXNewUserFirstLaunchOptAB$jxNewUserOpt804$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            return Integer.valueOf(JXNewUserFirstLaunchOptAB.LIZJ(0.1f, "jx_new_user_2"));
        }
    });

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [T, java.lang.Boolean] */
    public static boolean LIZ() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        return ((Boolean) callScope.getCallResult().value).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [T, java.lang.Boolean] */
    public static boolean LIZIZ() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        return ((Boolean) callScope.getCallResult().value).booleanValue();
    }

    public static int LIZJ(float f, String str) {
        int i = -1;
        if (((Boolean) LIZIZ.getValue()).booleanValue()) {
            Keva keva = LIZ;
            int i2 = keva.getInt(str, -1);
            if (i2 == -1) {
                int iNextInt = new SecureRandom().nextInt(1200);
                int i3 = (int) ((f * 1200) / 4);
                if (iNextInt < i3) {
                    i = 0;
                } else {
                    int i4 = i3 + i3;
                    if (iNextInt < i4) {
                        i = 1;
                    } else {
                        int i5 = i4 + i3;
                        if (iNextInt < i5) {
                            i = 2;
                        } else if (iNextInt < i5 + i3) {
                            i = 3;
                        }
                    }
                }
                keva.storeInt(str, i);
            } else {
                return i2;
            }
        }
        return i;
    }
}
