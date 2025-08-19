package com.ss.android.ugc.aweme.basic.experiment;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class TtiOPtConfig {

    @SerializedName("anniex_black_list")
    public final List<List<String>> anniexBlackList;

    @SerializedName("append_param")
    public final Map<String, String> appendParam;

    @SerializedName("default_delay")
    public final Boolean defaultDelay;

    @SerializedName("delay_diamond_enable")
    public final Boolean delayDiamondEnable;

    @SerializedName("group_on_opt")
    public final boolean enableGrouponTabId;

    @SerializedName("use_anniex")
    public final Boolean useAnnieX;

    public final TtiOPtConfig copy(boolean z, Boolean bool, Boolean bool2, Boolean bool3, List<? extends List<String>> list, Map<String, String> map) {
        return new TtiOPtConfig(z, bool, bool2, bool3, list, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TtiOPtConfig)) {
            return false;
        }
        TtiOPtConfig ttiOPtConfig = (TtiOPtConfig) obj;
        return this.enableGrouponTabId == ttiOPtConfig.enableGrouponTabId && Intrinsics.areEqual(this.delayDiamondEnable, ttiOPtConfig.delayDiamondEnable) && Intrinsics.areEqual(this.defaultDelay, ttiOPtConfig.defaultDelay) && Intrinsics.areEqual(this.useAnnieX, ttiOPtConfig.useAnnieX) && Intrinsics.areEqual(this.anniexBlackList, ttiOPtConfig.anniexBlackList) && Intrinsics.areEqual(this.appendParam, ttiOPtConfig.appendParam);
    }

    public int hashCode() {
        int i = (this.enableGrouponTabId ? 1231 : 1237) * 31;
        Boolean bool = this.delayDiamondEnable;
        int iHashCode = (i + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.defaultDelay;
        int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.useAnnieX;
        int iHashCode3 = (iHashCode2 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        List<List<String>> list = this.anniexBlackList;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        Map<String, String> map = this.appendParam;
        return iHashCode4 + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TtiOPtConfig(enableGrouponTabId=");
        sb.append(this.enableGrouponTabId);
        sb.append(", delayDiamondEnable=");
        sb.append(this.delayDiamondEnable);
        sb.append(", defaultDelay=");
        sb.append(this.defaultDelay);
        sb.append(", useAnnieX=");
        sb.append(this.useAnnieX);
        sb.append(", anniexBlackList=");
        sb.append(this.anniexBlackList);
        sb.append(", appendParam=");
        sb.append(this.appendParam);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<List<String>> getAnniexBlackList() {
        return this.anniexBlackList;
    }

    public final Map<String, String> getAppendParam() {
        return this.appendParam;
    }

    public final Boolean getDefaultDelay() {
        return this.defaultDelay;
    }

    public final Boolean getDelayDiamondEnable() {
        return this.delayDiamondEnable;
    }

    public final boolean getEnableGrouponTabId() {
        return this.enableGrouponTabId;
    }

    public final Boolean getUseAnnieX() {
        return this.useAnnieX;
    }

    public TtiOPtConfig() {
        this(false, Boolean.FALSE, Boolean.FALSE, Boolean.FALSE, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TtiOPtConfig(boolean z, Boolean bool, Boolean bool2, Boolean bool3, List<? extends List<String>> list, Map<String, String> map) {
        this.enableGrouponTabId = z;
        this.delayDiamondEnable = bool;
        this.defaultDelay = bool2;
        this.useAnnieX = bool3;
        this.anniexBlackList = list;
        this.appendParam = map;
    }
}
