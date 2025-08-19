package com.bytedance.ies.im.core.exp;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.im.core.abtest.DbSchemaCheckAndFixConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;

@SettingsKey("im_sdk_db_schema_check_and_fix_config")
/* loaded from: classes37.dex */
public final class ImSdkDbSchemaCheckAndFixSettings {
    public static final ImSdkDbSchemaCheckAndFixSettings INSTANCE = new ImSdkDbSchemaCheckAndFixSettings();

    @Group("默认24h频控，最大修复次数5")
    public static final DbSchemaCheckAndFixConfig DEFAULT = new DbSchemaCheckAndFixConfig(0, 86400000, 15000, 5);
    public static final Lazy config$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(44));

    public final DbSchemaCheckAndFixConfig getConfig() {
        return (DbSchemaCheckAndFixConfig) config$delegate.getValue();
    }
}
