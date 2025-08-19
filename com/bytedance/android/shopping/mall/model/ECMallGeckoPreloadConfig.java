package com.bytedance.android.shopping.mall.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECMallGeckoPreloadConfig implements Serializable {

    @SerializedName("event_execute_enable")
    public final boolean eventExecuteEnable;

    @SerializedName("exposure_execute_enable")
    public final boolean exposureExecuteEnable;

    @SerializedName("item_config_map")
    public final Map<String, ItemConfig> itemConfigMap;

    public static final class ItemConfig {

        @SerializedName("access_key_debug")
        public final String accessKeyDebug;

        @SerializedName("access_key_online")
        public final String accessKeyOnline;

        @SerializedName("channel_name")
        public final String channelName;

        @SerializedName("component_id")
        public final String componentId;

        public final ItemConfig copy(String str, String str2, String str3, String str4) {
            return new ItemConfig(str, str2, str3, str4);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ItemConfig)) {
                return false;
            }
            ItemConfig itemConfig = (ItemConfig) obj;
            return Intrinsics.areEqual(this.channelName, itemConfig.channelName) && Intrinsics.areEqual(this.accessKeyOnline, itemConfig.accessKeyOnline) && Intrinsics.areEqual(this.accessKeyDebug, itemConfig.accessKeyDebug) && Intrinsics.areEqual(this.componentId, itemConfig.componentId);
        }

        public int hashCode() {
            String str = this.channelName;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.accessKeyOnline;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.accessKeyDebug;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.componentId;
            return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ItemConfig(channelName=");
            sb.append(this.channelName);
            sb.append(", accessKeyOnline=");
            sb.append(this.accessKeyOnline);
            sb.append(", accessKeyDebug=");
            sb.append(this.accessKeyDebug);
            sb.append(", componentId=");
            sb.append(this.componentId);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final String getAccessKeyDebug() {
            return this.accessKeyDebug;
        }

        public final String getAccessKeyOnline() {
            return this.accessKeyOnline;
        }

        public final String getChannelName() {
            return this.channelName;
        }

        public final String getComponentId() {
            return this.componentId;
        }

        public ItemConfig() {
            this(null, null, null, null);
        }

        public ItemConfig(String str, String str2, String str3, String str4) {
            this.channelName = str;
            this.accessKeyOnline = str2;
            this.accessKeyDebug = str3;
            this.componentId = str4;
        }
    }

    public final boolean getEventExecuteEnable() {
        return this.eventExecuteEnable;
    }

    public final boolean getExposureExecuteEnable() {
        return this.exposureExecuteEnable;
    }

    public final Map<String, ItemConfig> getItemConfigMap() {
        return this.itemConfigMap;
    }
}
