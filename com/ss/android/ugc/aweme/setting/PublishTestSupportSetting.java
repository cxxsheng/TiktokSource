package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

@SettingsKey("publish_support_test2")
/* loaded from: classes21.dex */
public interface PublishTestSupportSetting {

    @Group
    public static final PublishTestSupportConfig VALUE = null;

    /* renamed from: com.ss.android.ugc.aweme.setting.PublishTestSupportSetting$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static PublishTestSupportConfig getValue() {
            return (PublishTestSupportConfig) SettingsManager.getInstance().getValueSafely("publish_support_test2", PublishTestSupportConfig.class, PublishTestSupportSetting.VALUE);
        }
    }

    public static class PublishTestSupportConfig {

        @SerializedName("reportOnDelete")
        public boolean reportOnDelete;

        @SerializedName("testTriggerProbability")
        public long testTriggerProbability;

        @SerializedName("testTriggerRange")
        public int testTriggerRange;

        @SerializedName("crashType")
        public String crashType = "java";

        @SerializedName("crashStack")
        public String crashStack = "";

        @SerializedName("testTriggerDelay")
        public long testTriggerDelay = -1;

        @SerializedName("crashMsg")
        public String crashMsg = "PUBLISH_FUSED_TEST_EXCEPTION";

        @SerializedName("customerDataTags")
        public String customerDataTags = "";

        @SerializedName("customerFilters")
        public String customerFilters = "";

        @SerializedName("logType")
        public String logType = "LOG_TYPE_PUBLISH_FUSED_TEST";

        @SerializedName("appLogEvent")
        public String appLogEvent = "";

        @SerializedName("appLogWithDataTags")
        public String appLogWithDataTags = "";

        @SerializedName("apmEvent")
        public String apmEvent = "";

        @SerializedName("apmEventKV")
        public String apmEventKV = "";

        @SerializedName("drillPath")
        public String drillPath = "";

        @SerializedName("syncWithException")
        public boolean syncWithException = true;

        @SerializedName("expireTime")
        public long expireTime = Long.MAX_VALUE;

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("PublishTestSupportConfig{crashType='");
            sb.append(this.crashType);
            sb.append('\'');
            sb.append(", crashStack='");
            sb.append(this.crashStack);
            sb.append('\'');
            sb.append(", testTriggerDelay=");
            sb.append(this.testTriggerDelay);
            sb.append(", testTriggerProbability=");
            sb.append(this.testTriggerProbability);
            sb.append(", testTriggerRange=");
            sb.append(this.testTriggerRange);
            sb.append(", crashMsg='");
            sb.append(this.crashMsg);
            sb.append('\'');
            sb.append(", customerDataTags='");
            sb.append(this.customerDataTags);
            sb.append('\'');
            sb.append(", customerFilters='");
            sb.append(this.customerFilters);
            sb.append('\'');
            sb.append(", logType='");
            sb.append(this.logType);
            sb.append('\'');
            sb.append(", appLogEvent='");
            sb.append(this.appLogEvent);
            sb.append('\'');
            sb.append(", drillPath='");
            sb.append(this.drillPath);
            sb.append('\'');
            sb.append(", syncWithException=");
            sb.append(this.syncWithException);
            sb.append('\'');
            sb.append(", expireTime=");
            sb.append(this.expireTime);
            sb.append('\'');
            sb.append(", reportOnDelete=");
            sb.append(this.reportOnDelete);
            sb.append('}');
            return StringBuilderCache.release(sb);
        }
    }
}
