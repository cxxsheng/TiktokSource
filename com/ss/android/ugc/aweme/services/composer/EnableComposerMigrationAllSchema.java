package com.ss.android.ugc.aweme.services.composer;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;

@ABKey("enable_composer_migration_all_schema")
/* loaded from: classes.dex */
public final class EnableComposerMigrationAllSchema {

    @Group(isDefault = true, value = "默认值")
    public static final boolean DEFAULT = false;
    public static final EnableComposerMigrationAllSchema INSTANCE = new EnableComposerMigrationAllSchema();

    public final boolean enable() {
        return ABManager.getInstance().getBooleanValue(true, "enable_composer_migration_all_schema", 31744, false);
    }
}
