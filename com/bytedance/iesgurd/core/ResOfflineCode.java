package com.bytedance.iesgurd.core;

/* loaded from: classes26.dex */
public enum ResOfflineCode {
    INVALID_PARAMS(-1),
    BLOCK_BY_ON_DEMAND(1),
    BLOCK_BY_CLEAN_BLOCK_LIST(2),
    BLOCK_BY_LOW_STORAGE(3),
    BLOCK_BY_OCCASION_UPDATE(4),
    NO_PREPARE_META(10),
    WAIT_UPDATE(11),
    UPDATING(12),
    VERSION_IS_FORBIDDEN(13),
    NO_VERSION_FILE(14),
    NO_BUNDLE_FILE(15),
    CHECK_FILE_BROKEN(16),
    ACCESS_KEY_DIR_NOT_REGISTER(99);

    public final int type;

    public final int getType() {
        return this.type;
    }

    ResOfflineCode(int i) {
        this.type = i;
    }
}
