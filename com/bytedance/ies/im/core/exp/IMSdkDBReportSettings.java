package com.bytedance.ies.im.core.exp;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.im.core.abtest.DBCostReportConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS350S0000000_52;

@SettingsKey("im_sdk_db_report_config")
/* loaded from: classes49.dex */
public final class IMSdkDBReportSettings {
    public static final IMSdkDBReportSettings INSTANCE = new IMSdkDBReportSettings();

    @Group(isDefault = true, value = "默认配置")
    public static final DBCostReportConfig DEFAULT = new DBCostReportConfig(3000);
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS350S0000000_52.get$arr$(191));

    public final DBCostReportConfig getDEFAULT() {
        return DEFAULT;
    }

    public final DBCostReportConfig getValue() {
        return (DBCostReportConfig) value$delegate.getValue();
    }
}
