package com.ss.android.ugc.aweme.setting.performance;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;

@ABKey("assemble_advanced_settings_when_publish")
/* loaded from: classes11.dex */
public final class AssembleAdvancedSettingsWhenPublish {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(362));

    public static boolean LIZ() {
        if (((Boolean) LIZ.getValue()).booleanValue() && ((Boolean) PublishPrivacyParamsOpt.LIZ.getValue()).booleanValue()) {
            return true;
        }
        return false;
    }
}
