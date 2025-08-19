package com.bytedance.ies.im.core.exp;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.im.core.abtest.SplitDbMigrateConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;

@SettingsKey("im_split_db_migrate_config")
/* loaded from: classes37.dex */
public final class SplitDbMigrateSettings {
    public static final SplitDbMigrateSettings INSTANCE = new SplitDbMigrateSettings();

    @Group(isDefault = true, value = "默认配置")
    public static final SplitDbMigrateConfig DEFAULT = new SplitDbMigrateConfig(0, 3, 3, 3, 104857600, 0);
    public static final Lazy config$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(49));

    public final SplitDbMigrateConfig getDEFAULT() {
        return DEFAULT;
    }

    public final SplitDbMigrateConfig getConfig() {
        return (SplitDbMigrateConfig) config$delegate.getValue();
    }
}
