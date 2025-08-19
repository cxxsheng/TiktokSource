package com.ss.android.ugc.aweme.im.incentive_chat.api.group.settings;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class IncentiveChatCircleGroupConfig {

    @SerializedName("enable")
    public final boolean enable;

    @SerializedName("enable_check_group_category")
    public final boolean enableCheckGroup;

    @SerializedName("enable_check_group_on_setting_and_scan_db")
    public final boolean enableCheckGroupOnSetting;

    @SerializedName("enable_query_db")
    public final boolean enableQueryDb;

    @SerializedName("enable_upload_to_server_after_ext_change")
    public final boolean enableUploadAfterExt;

    @SerializedName("enable_upload_to_server_after_merge_data_finish")
    public final boolean enableUploadAfterQueryDb;

    @SerializedName("enable_upload_to_server")
    public final boolean enableUploadToServer;

    @SerializedName("group_off")
    public final List<String> groupOff;

    @SerializedName("group_on")
    public final List<String> groupOn;

    @SerializedName("query_db_interval_hour")
    public final int queryDbIntervalHour;

    @SerializedName("scan_db_page_size")
    public final int queryPageSize;

    @SerializedName("scan_db_retry_count")
    public final int queryRetryCount;

    @SerializedName("upload_group_interval_hour")
    public final int uploadGroupIntervalHour;

    public final IncentiveChatCircleGroupConfig copy(boolean z, boolean z2, List<String> list, List<String> list2, int i, int i2, boolean z3, boolean z4, boolean z5, int i3, int i4, boolean z6, boolean z7) {
        return new IncentiveChatCircleGroupConfig(z, z2, list, list2, i, i2, z3, z4, z5, i3, i4, z6, z7);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IncentiveChatCircleGroupConfig)) {
            return false;
        }
        IncentiveChatCircleGroupConfig incentiveChatCircleGroupConfig = (IncentiveChatCircleGroupConfig) obj;
        return this.enable == incentiveChatCircleGroupConfig.enable && this.enableQueryDb == incentiveChatCircleGroupConfig.enableQueryDb && Intrinsics.areEqual(this.groupOn, incentiveChatCircleGroupConfig.groupOn) && Intrinsics.areEqual(this.groupOff, incentiveChatCircleGroupConfig.groupOff) && this.queryDbIntervalHour == incentiveChatCircleGroupConfig.queryDbIntervalHour && this.uploadGroupIntervalHour == incentiveChatCircleGroupConfig.uploadGroupIntervalHour && this.enableUploadToServer == incentiveChatCircleGroupConfig.enableUploadToServer && this.enableUploadAfterQueryDb == incentiveChatCircleGroupConfig.enableUploadAfterQueryDb && this.enableUploadAfterExt == incentiveChatCircleGroupConfig.enableUploadAfterExt && this.queryPageSize == incentiveChatCircleGroupConfig.queryPageSize && this.queryRetryCount == incentiveChatCircleGroupConfig.queryRetryCount && this.enableCheckGroup == incentiveChatCircleGroupConfig.enableCheckGroup && this.enableCheckGroupOnSetting == incentiveChatCircleGroupConfig.enableCheckGroupOnSetting;
    }

    public int hashCode() {
        int i = (((this.enable ? 1231 : 1237) * 31) + (this.enableQueryDb ? 1231 : 1237)) * 31;
        List<String> list = this.groupOn;
        int iHashCode = (i + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.groupOff;
        return ((((((((((((((((((iHashCode + (list2 != null ? list2.hashCode() : 0)) * 31) + this.queryDbIntervalHour) * 31) + this.uploadGroupIntervalHour) * 31) + (this.enableUploadToServer ? 1231 : 1237)) * 31) + (this.enableUploadAfterQueryDb ? 1231 : 1237)) * 31) + (this.enableUploadAfterExt ? 1231 : 1237)) * 31) + this.queryPageSize) * 31) + this.queryRetryCount) * 31) + (this.enableCheckGroup ? 1231 : 1237)) * 31) + (this.enableCheckGroupOnSetting ? 1231 : 1237);
    }

    public String toString() {
        return "IncentiveChatCircleGroupConfig(enable=" + this.enable + ", enableQueryDb=" + this.enableQueryDb + ", groupOn=" + this.groupOn + ", groupOff=" + this.groupOff + ", queryDbIntervalHour=" + this.queryDbIntervalHour + ", uploadGroupIntervalHour=" + this.uploadGroupIntervalHour + ", enableUploadToServer=" + this.enableUploadToServer + ", enableUploadAfterQueryDb=" + this.enableUploadAfterQueryDb + ", enableUploadAfterExt=" + this.enableUploadAfterExt + ", queryPageSize=" + this.queryPageSize + ", queryRetryCount=" + this.queryRetryCount + ", enableCheckGroup=" + this.enableCheckGroup + ", enableCheckGroupOnSetting=" + this.enableCheckGroupOnSetting + ')';
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final boolean getEnableCheckGroup() {
        return this.enableCheckGroup;
    }

    public final boolean getEnableCheckGroupOnSetting() {
        return this.enableCheckGroupOnSetting;
    }

    public final boolean getEnableQueryDb() {
        return this.enableQueryDb;
    }

    public final boolean getEnableUploadAfterExt() {
        return this.enableUploadAfterExt;
    }

    public final boolean getEnableUploadAfterQueryDb() {
        return this.enableUploadAfterQueryDb;
    }

    public final boolean getEnableUploadToServer() {
        return this.enableUploadToServer;
    }

    public final List<String> getGroupOff() {
        return this.groupOff;
    }

    public final List<String> getGroupOn() {
        return this.groupOn;
    }

    public final int getQueryDbIntervalHour() {
        return this.queryDbIntervalHour;
    }

    public final int getQueryPageSize() {
        return this.queryPageSize;
    }

    public final int getQueryRetryCount() {
        return this.queryRetryCount;
    }

    public final int getUploadGroupIntervalHour() {
        return this.uploadGroupIntervalHour;
    }

    public IncentiveChatCircleGroupConfig() {
        this(true, true, CollectionsKt__CollectionsJVMKt.listOf("boat_on"), CollectionsKt__CollectionsJVMKt.listOf("boat_off"), 24, 24, true, true, false, 50, 3, true, true);
    }

    public IncentiveChatCircleGroupConfig(boolean z, boolean z2, List<String> list, List<String> list2, int i, int i2, boolean z3, boolean z4, boolean z5, int i3, int i4, boolean z6, boolean z7) {
        this.enable = z;
        this.enableQueryDb = z2;
        this.groupOn = list;
        this.groupOff = list2;
        this.queryDbIntervalHour = i;
        this.uploadGroupIntervalHour = i2;
        this.enableUploadToServer = z3;
        this.enableUploadAfterQueryDb = z4;
        this.enableUploadAfterExt = z5;
        this.queryPageSize = i3;
        this.queryRetryCount = i4;
        this.enableCheckGroup = z6;
        this.enableCheckGroupOnSetting = z7;
    }
}
