package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;

@SettingsKey("algorithm_report_settings")
/* loaded from: classes38.dex */
public final class AlgorithmReportSettings {
    public static final AlgorithmReportSettings INSTANCE = new AlgorithmReportSettings();

    @Group(isDefault = true, value = "default")
    public static final AlgorithmReportData DEFAULT = new AlgorithmReportData(true, "", "");
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS340S0000000_42.get$arr$(281));

    public final AlgorithmReportData getDEFAULT() {
        return DEFAULT;
    }

    public final AlgorithmReportData getValue() {
        return (AlgorithmReportData) value$delegate.getValue();
    }
}
