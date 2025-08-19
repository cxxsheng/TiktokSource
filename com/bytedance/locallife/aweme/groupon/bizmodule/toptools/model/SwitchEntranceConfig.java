package com.bytedance.locallife.aweme.groupon.bizmodule.toptools.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class SwitchEntranceConfig {

    @SerializedName("entrance_config")
    public final List<EntranceConfig> entranceConfig;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    public final SwitchEntranceConfig copy(List<EntranceConfig> list, String str) {
        return new SwitchEntranceConfig(list, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SwitchEntranceConfig)) {
            return false;
        }
        SwitchEntranceConfig switchEntranceConfig = (SwitchEntranceConfig) obj;
        return Intrinsics.areEqual(this.entranceConfig, switchEntranceConfig.entranceConfig) && Intrinsics.areEqual(this.title, switchEntranceConfig.title);
    }

    public int hashCode() {
        List<EntranceConfig> list = this.entranceConfig;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.title;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SwitchEntranceConfig(entranceConfig=");
        sb.append(this.entranceConfig);
        sb.append(", title=");
        sb.append(this.title);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<EntranceConfig> getEntranceConfig() {
        return this.entranceConfig;
    }

    public final String getTitle() {
        return this.title;
    }

    public SwitchEntranceConfig() {
        this(null, null);
    }

    public SwitchEntranceConfig(List<EntranceConfig> list, String str) {
        this.entranceConfig = list;
        this.title = str;
    }
}
