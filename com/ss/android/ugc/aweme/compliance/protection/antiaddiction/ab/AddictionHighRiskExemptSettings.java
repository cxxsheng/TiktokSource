package com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ab;

import X.C1316370kFc;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;

@SettingsKey("anti_addiction_high_risk_exempt")
/* loaded from: classes22.dex */
public final class AddictionHighRiskExemptSettings {

    @Group(isDefault = true, value = "默认值")
    public static final C1316370kFc LIZ = new C1316370kFc(false, true, true, true, true);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(129));

    public static C1316370kFc LIZ() {
        return (C1316370kFc) LIZIZ.getValue();
    }
}
