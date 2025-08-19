package com.ss.android.ugc.aweme.utils;

import X.C840820Wrt;
import Y.AObjectS29S0000000_20;
import android.content.SharedPreferences;
import com.ss.android.ugc.aweme.ability.IAppContextAbility;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class PrivacyPolicyAgreementUtils {
    public static final PrivacyPolicyAgreementUtils LIZ = new PrivacyPolicyAgreementUtils();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new AObjectS29S0000000_20(2));

    @JvmStatic
    public static final boolean isUserAgreePrivacyPolicy() {
        IAppContextAbility iAppContextAbility = C840820Wrt.LIZ;
        if (C840820Wrt.LIZ == null) {
            C840820Wrt.LIZ = (IAppContextAbility) ServiceManager.get().getService(IAppContextAbility.class, false, false, true);
        }
        if (C840820Wrt.LIZ == null) {
            return true;
        }
        LIZ.getClass();
        Intrinsics.checkNotNullExpressionValue(LIZIZ.getValue(), "getValue(...)");
        return !((SharedPreferences) r1).getBoolean("shouldShowPrivacyPolicyDialog", true);
    }
}
