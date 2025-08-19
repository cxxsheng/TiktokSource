package com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.api;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class LongPressPanelConfig {

    @SerializedName("config_type")
    public Integer configType;

    @SerializedName("hostGuestType")
    public String hostGuestType;

    @SerializedName("panel_modules")
    public List<LPPModuleStruct> panelModules;

    public final LongPressPanelConfig copy(Integer num, List<LPPModuleStruct> list, String str) {
        return new LongPressPanelConfig(num, list, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LongPressPanelConfig)) {
            return false;
        }
        LongPressPanelConfig longPressPanelConfig = (LongPressPanelConfig) obj;
        return Intrinsics.areEqual(this.configType, longPressPanelConfig.configType) && Intrinsics.areEqual(this.panelModules, longPressPanelConfig.panelModules) && Intrinsics.areEqual(this.hostGuestType, longPressPanelConfig.hostGuestType);
    }

    public int hashCode() {
        Integer num = this.configType;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        List<LPPModuleStruct> list = this.panelModules;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str = this.hostGuestType;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LongPressPanelConfig(configType=");
        sb.append(this.configType);
        sb.append(", panelModules=");
        sb.append(this.panelModules);
        sb.append(", hostGuestType=");
        sb.append(this.hostGuestType);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getConfigType() {
        return this.configType;
    }

    public final String getHostGuestType() {
        return this.hostGuestType;
    }

    public final List<LPPModuleStruct> getPanelModules() {
        return this.panelModules;
    }

    public LongPressPanelConfig() {
        this(null, null, null);
    }

    public final void setConfigType(Integer num) {
        this.configType = num;
    }

    public final void setHostGuestType(String str) {
        this.hostGuestType = str;
    }

    public final void setPanelModules(List<LPPModuleStruct> list) {
        this.panelModules = list;
    }

    public LongPressPanelConfig(Integer num, List<LPPModuleStruct> list, String str) {
        this.configType = num;
        this.panelModules = list;
        this.hostGuestType = str;
    }
}
