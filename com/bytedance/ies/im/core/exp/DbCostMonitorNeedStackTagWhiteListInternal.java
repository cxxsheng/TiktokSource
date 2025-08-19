package com.bytedance.ies.im.core.exp;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.im.core.abtest.DBCostReportConfig;
import com.bytedance.vcloud.vctrace.BuildConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS350S0000000_52;

@SettingsKey("im_sdk_db_cost_event_need_stack_settings")
/* loaded from: classes49.dex */
public final class DbCostMonitorNeedStackTagWhiteListInternal {
    public static final DbCostMonitorNeedStackTagWhiteListInternal INSTANCE = new DbCostMonitorNeedStackTagWhiteListInternal();

    @Group(isDefault = true)
    public static final DBCostReportConfig DEFAULT = new DBCostReportConfig(3000);
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS350S0000000_52.get$arr$(BuildConfig.VERSION_CODE));

    public final DBCostReportConfig getDEFAULT() {
        return DEFAULT;
    }

    public final DBCostReportConfig getConfig() {
        return getValue();
    }

    public final DBCostReportConfig getValue() {
        return (DBCostReportConfig) value$delegate.getValue();
    }
}
