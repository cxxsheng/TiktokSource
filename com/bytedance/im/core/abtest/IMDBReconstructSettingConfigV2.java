package com.bytedance.im.core.abtest;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class IMDBReconstructSettingConfigV2 {
    public static final Companion Companion = new Companion();

    @SerializedName("clean_disk_and_restart")
    public boolean cleanDiskAndRestartApp;

    @SerializedName("delay_ms_restart_app")
    public final long delayMilliSecondsToRestartApp;

    @SerializedName("repair_when_db_error")
    public boolean enableReConstructWhenDBError;

    @SerializedName("del_db_when_upgrade_fail")
    public boolean enableReConstructWhenUpgradeFailed;

    @SerializedName("ignore_interval")
    public boolean ignoreIntervalToRepairDB;

    @SerializedName("max_retry_count")
    public int maxRetryCount;

    @SerializedName("repair_again_sec_interval")
    public long repairAgainInterval;

    @SerializedName("show_interval")
    public long showInterval;

    @SerializedName("tips_btn_clean")
    public final String tips_btn_clean;

    @SerializedName("tips_btn_restart_app")
    public final String tips_btn_restart_app;

    @SerializedName("tips_desc_clean_app_cache")
    public final String tips_desc_clean_app_cache;

    @SerializedName("tips_desc_clean_app_disk")
    public final String tips_desc_clean_app_disk;

    @SerializedName("tips_desc_clean_go_settings")
    public final String tips_desc_clean_go_settings;

    @SerializedName("tips_desc_disk_enough_db_error")
    public final String tips_desc_disk_enough_db_error;

    @SerializedName("tips_desc_disk_enough_to_repair")
    public final String tips_desc_disk_enough_to_repair;

    @SerializedName("tips_desc_recover_soon")
    public final String tips_desc_recover_soon;

    @SerializedName("tips_desc_repairing")
    public final String tips_desc_reparing;

    @SerializedName("tips_title_disk_enough_to_repair")
    public final String tips_title_disk_enough_to_repair;

    @SerializedName("tips_title_disk_not_enough")
    public final String tips_title_disk_not_enough;

    @SerializedName("tips_title_recover_soon")
    public final String tips_title_recover_soon;

    public static final class Companion {
    }

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.enableReConstructWhenDBError), Boolean.valueOf(this.enableReConstructWhenUpgradeFailed), Boolean.valueOf(this.ignoreIntervalToRepairDB), Boolean.valueOf(this.cleanDiskAndRestartApp), Long.valueOf(this.showInterval), Long.valueOf(this.repairAgainInterval), Integer.valueOf(this.maxRetryCount), Long.valueOf(this.delayMilliSecondsToRestartApp), this.tips_title_disk_not_enough, this.tips_desc_clean_app_cache, this.tips_desc_clean_app_disk, this.tips_desc_clean_go_settings, this.tips_btn_clean, this.tips_btn_restart_app, this.tips_title_disk_enough_to_repair, this.tips_desc_disk_enough_db_error, this.tips_desc_disk_enough_to_repair, this.tips_desc_reparing, this.tips_title_recover_soon, this.tips_desc_recover_soon};
    }

    public final IMDBReconstructSettingConfigV2 copy(boolean z, boolean z2, boolean z3, boolean z4, long j, long j2, int i, long j3, String tips_title_disk_not_enough, String tips_desc_clean_app_cache, String tips_desc_clean_app_disk, String tips_desc_clean_go_settings, String tips_btn_clean, String tips_btn_restart_app, String tips_title_disk_enough_to_repair, String tips_desc_disk_enough_db_error, String tips_desc_disk_enough_to_repair, String tips_desc_reparing, String tips_title_recover_soon, String tips_desc_recover_soon) {
        Intrinsics.checkNotNullParameter(tips_title_disk_not_enough, "tips_title_disk_not_enough");
        Intrinsics.checkNotNullParameter(tips_desc_clean_app_cache, "tips_desc_clean_app_cache");
        Intrinsics.checkNotNullParameter(tips_desc_clean_app_disk, "tips_desc_clean_app_disk");
        Intrinsics.checkNotNullParameter(tips_desc_clean_go_settings, "tips_desc_clean_go_settings");
        Intrinsics.checkNotNullParameter(tips_btn_clean, "tips_btn_clean");
        Intrinsics.checkNotNullParameter(tips_btn_restart_app, "tips_btn_restart_app");
        Intrinsics.checkNotNullParameter(tips_title_disk_enough_to_repair, "tips_title_disk_enough_to_repair");
        Intrinsics.checkNotNullParameter(tips_desc_disk_enough_db_error, "tips_desc_disk_enough_db_error");
        Intrinsics.checkNotNullParameter(tips_desc_disk_enough_to_repair, "tips_desc_disk_enough_to_repair");
        Intrinsics.checkNotNullParameter(tips_desc_reparing, "tips_desc_reparing");
        Intrinsics.checkNotNullParameter(tips_title_recover_soon, "tips_title_recover_soon");
        Intrinsics.checkNotNullParameter(tips_desc_recover_soon, "tips_desc_recover_soon");
        return new IMDBReconstructSettingConfigV2(z, z2, z3, z4, j, j2, i, j3, tips_title_disk_not_enough, tips_desc_clean_app_cache, tips_desc_clean_app_disk, tips_desc_clean_go_settings, tips_btn_clean, tips_btn_restart_app, tips_title_disk_enough_to_repair, tips_desc_disk_enough_db_error, tips_desc_disk_enough_to_repair, tips_desc_reparing, tips_title_recover_soon, tips_desc_recover_soon);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof IMDBReconstructSettingConfigV2) {
            return CheckNpe.checkEqual(((IMDBReconstructSettingConfigV2) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("IMDBReconstructSettingConfigV2:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final boolean getCleanDiskAndRestartApp() {
        return this.cleanDiskAndRestartApp;
    }

    public final long getDelayMilliSecondsToRestartApp() {
        return this.delayMilliSecondsToRestartApp;
    }

    public final boolean getEnableReConstructWhenDBError() {
        return this.enableReConstructWhenDBError;
    }

    public final boolean getEnableReConstructWhenUpgradeFailed() {
        return this.enableReConstructWhenUpgradeFailed;
    }

    public final boolean getIgnoreIntervalToRepairDB() {
        return this.ignoreIntervalToRepairDB;
    }

    public final int getMaxRetryCount() {
        return this.maxRetryCount;
    }

    public final long getRepairAgainInterval() {
        return this.repairAgainInterval;
    }

    public final long getShowInterval() {
        return this.showInterval;
    }

    public final String getTips_btn_clean() {
        return this.tips_btn_clean;
    }

    public final String getTips_btn_restart_app() {
        return this.tips_btn_restart_app;
    }

    public final String getTips_desc_clean_app_cache() {
        return this.tips_desc_clean_app_cache;
    }

    public final String getTips_desc_clean_app_disk() {
        return this.tips_desc_clean_app_disk;
    }

    public final String getTips_desc_clean_go_settings() {
        return this.tips_desc_clean_go_settings;
    }

    public final String getTips_desc_disk_enough_db_error() {
        return this.tips_desc_disk_enough_db_error;
    }

    public final String getTips_desc_disk_enough_to_repair() {
        return this.tips_desc_disk_enough_to_repair;
    }

    public final String getTips_desc_recover_soon() {
        return this.tips_desc_recover_soon;
    }

    public final String getTips_desc_reparing() {
        return this.tips_desc_reparing;
    }

    public final String getTips_title_disk_enough_to_repair() {
        return this.tips_title_disk_enough_to_repair;
    }

    public final String getTips_title_disk_not_enough() {
        return this.tips_title_disk_not_enough;
    }

    public final String getTips_title_recover_soon() {
        return this.tips_title_recover_soon;
    }

    public IMDBReconstructSettingConfigV2() {
        this(true, false, false, false, 21600000L, 1L, 3, 800L, "检测到聊天数据受损", "清理 %s 手机空间后，重启%s尝试修复聊天数据", "继续清理 %s 手机空间后，尝试修复聊天数据。", "去系统设置页清理", "清理缓存%s", "重启%s", "%s聊天数据有损坏", "%s聊天数据有损坏，部分会话和消息可能会丢失，现在尝试修复数据。", "重启%s尝试恢复聊天数据。", "请将%s保持在前台，通常在30s内完成，提前离开将导致聊天数据丢失!", "即将修复完成", "请将%s保持在前台，拉取消息中，提前离开将导致恢复的消息不完整！");
    }

    public final void setCleanDiskAndRestartApp(boolean z) {
        this.cleanDiskAndRestartApp = z;
    }

    public final void setEnableReConstructWhenDBError(boolean z) {
        this.enableReConstructWhenDBError = z;
    }

    public final void setEnableReConstructWhenUpgradeFailed(boolean z) {
        this.enableReConstructWhenUpgradeFailed = z;
    }

    public final void setIgnoreIntervalToRepairDB(boolean z) {
        this.ignoreIntervalToRepairDB = z;
    }

    public final void setMaxRetryCount(int i) {
        this.maxRetryCount = i;
    }

    public final void setRepairAgainInterval(long j) {
        this.repairAgainInterval = j;
    }

    public final void setShowInterval(long j) {
        this.showInterval = j;
    }

    public IMDBReconstructSettingConfigV2(boolean z, boolean z2, boolean z3, boolean z4, long j, long j2, int i, long j3, String tips_title_disk_not_enough, String tips_desc_clean_app_cache, String tips_desc_clean_app_disk, String tips_desc_clean_go_settings, String tips_btn_clean, String tips_btn_restart_app, String tips_title_disk_enough_to_repair, String tips_desc_disk_enough_db_error, String tips_desc_disk_enough_to_repair, String tips_desc_reparing, String tips_title_recover_soon, String tips_desc_recover_soon) {
        Intrinsics.checkNotNullParameter(tips_title_disk_not_enough, "tips_title_disk_not_enough");
        Intrinsics.checkNotNullParameter(tips_desc_clean_app_cache, "tips_desc_clean_app_cache");
        Intrinsics.checkNotNullParameter(tips_desc_clean_app_disk, "tips_desc_clean_app_disk");
        Intrinsics.checkNotNullParameter(tips_desc_clean_go_settings, "tips_desc_clean_go_settings");
        Intrinsics.checkNotNullParameter(tips_btn_clean, "tips_btn_clean");
        Intrinsics.checkNotNullParameter(tips_btn_restart_app, "tips_btn_restart_app");
        Intrinsics.checkNotNullParameter(tips_title_disk_enough_to_repair, "tips_title_disk_enough_to_repair");
        Intrinsics.checkNotNullParameter(tips_desc_disk_enough_db_error, "tips_desc_disk_enough_db_error");
        Intrinsics.checkNotNullParameter(tips_desc_disk_enough_to_repair, "tips_desc_disk_enough_to_repair");
        Intrinsics.checkNotNullParameter(tips_desc_reparing, "tips_desc_reparing");
        Intrinsics.checkNotNullParameter(tips_title_recover_soon, "tips_title_recover_soon");
        Intrinsics.checkNotNullParameter(tips_desc_recover_soon, "tips_desc_recover_soon");
        this.enableReConstructWhenDBError = z;
        this.enableReConstructWhenUpgradeFailed = z2;
        this.ignoreIntervalToRepairDB = z3;
        this.cleanDiskAndRestartApp = z4;
        this.showInterval = j;
        this.repairAgainInterval = j2;
        this.maxRetryCount = i;
        this.delayMilliSecondsToRestartApp = j3;
        this.tips_title_disk_not_enough = tips_title_disk_not_enough;
        this.tips_desc_clean_app_cache = tips_desc_clean_app_cache;
        this.tips_desc_clean_app_disk = tips_desc_clean_app_disk;
        this.tips_desc_clean_go_settings = tips_desc_clean_go_settings;
        this.tips_btn_clean = tips_btn_clean;
        this.tips_btn_restart_app = tips_btn_restart_app;
        this.tips_title_disk_enough_to_repair = tips_title_disk_enough_to_repair;
        this.tips_desc_disk_enough_db_error = tips_desc_disk_enough_db_error;
        this.tips_desc_disk_enough_to_repair = tips_desc_disk_enough_to_repair;
        this.tips_desc_reparing = tips_desc_reparing;
        this.tips_title_recover_soon = tips_title_recover_soon;
        this.tips_desc_recover_soon = tips_desc_recover_soon;
    }
}
