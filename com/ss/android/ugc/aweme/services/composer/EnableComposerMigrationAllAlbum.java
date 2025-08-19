package com.ss.android.ugc.aweme.services.composer;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;

@ABKey("enable_composer_migration_all_album")
/* loaded from: classes2.dex */
public final class EnableComposerMigrationAllAlbum {

    @Group(isDefault = true, value = "默认值")
    public static final boolean DEFAULT = false;
    public static final EnableComposerMigrationAllAlbum INSTANCE = new EnableComposerMigrationAllAlbum();

    public final boolean enable() {
        return ABManager.getInstance().getBooleanValue(true, "enable_composer_migration_all_album", 31744, false);
    }
}
