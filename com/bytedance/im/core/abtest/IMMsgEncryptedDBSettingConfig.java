package com.bytedance.im.core.abtest;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes37.dex */
public final class IMMsgEncryptedDBSettingConfig {

    @SerializedName("allow_delete_old_msg_db")
    public boolean allowDeleteOldMsgDb;

    @SerializedName("migrate_db_size_limit")
    public long migrateDbSizeLimit;

    @SerializedName("migrate_free_space_limit")
    public long migrateFreeSpaceLimit;

    @SerializedName("migrate_total_retry_times")
    public long migrateTotalRetryTimes;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.allowDeleteOldMsgDb), Long.valueOf(this.migrateDbSizeLimit), Long.valueOf(this.migrateFreeSpaceLimit), Long.valueOf(this.migrateTotalRetryTimes)};
    }

    public final IMMsgEncryptedDBSettingConfig copy(boolean z, long j, long j2, long j3) {
        return new IMMsgEncryptedDBSettingConfig(z, j, j2, j3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof IMMsgEncryptedDBSettingConfig) {
            return CheckNpe.checkEqual(((IMMsgEncryptedDBSettingConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("IMMsgEncryptedDBSettingConfig:%s,%s,%s,%s", getObjects());
    }

    public final boolean getAllowDeleteOldMsgDb() {
        return this.allowDeleteOldMsgDb;
    }

    public final long getMigrateDbSizeLimit() {
        return this.migrateDbSizeLimit;
    }

    public final long getMigrateFreeSpaceLimit() {
        return this.migrateFreeSpaceLimit;
    }

    public final long getMigrateTotalRetryTimes() {
        return this.migrateTotalRetryTimes;
    }

    public IMMsgEncryptedDBSettingConfig() {
        this(false, 104857600L, 3L, 3L);
    }

    public final void setAllowDeleteOldMsgDb(boolean z) {
        this.allowDeleteOldMsgDb = z;
    }

    public final void setMigrateDbSizeLimit(long j) {
        this.migrateDbSizeLimit = j;
    }

    public final void setMigrateFreeSpaceLimit(long j) {
        this.migrateFreeSpaceLimit = j;
    }

    public final void setMigrateTotalRetryTimes(long j) {
        this.migrateTotalRetryTimes = j;
    }

    public IMMsgEncryptedDBSettingConfig(boolean z, long j, long j2, long j3) {
        this.allowDeleteOldMsgDb = z;
        this.migrateDbSizeLimit = j;
        this.migrateFreeSpaceLimit = j2;
        this.migrateTotalRetryTimes = j3;
    }
}
