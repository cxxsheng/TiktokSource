package com.ss.ugc.effectplatform.model.net;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class StrategyCacheClearCmd implements Serializable {
    public final List<String> allow_keys;
    public final List<String> delete_keys;
    public final String panel;
    public final String strategy;
    public final String time_threshold;
    public final String type;

    public final StrategyCacheClearCmd copy(String str, String str2, List<String> list, List<String> list2, String str3, String str4) {
        return new StrategyCacheClearCmd(str, str2, list, list2, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StrategyCacheClearCmd)) {
            return false;
        }
        StrategyCacheClearCmd strategyCacheClearCmd = (StrategyCacheClearCmd) obj;
        return Intrinsics.areEqual(this.type, strategyCacheClearCmd.type) && Intrinsics.areEqual(this.panel, strategyCacheClearCmd.panel) && Intrinsics.areEqual(this.delete_keys, strategyCacheClearCmd.delete_keys) && Intrinsics.areEqual(this.allow_keys, strategyCacheClearCmd.allow_keys) && Intrinsics.areEqual(this.strategy, strategyCacheClearCmd.strategy) && Intrinsics.areEqual(this.time_threshold, strategyCacheClearCmd.time_threshold);
    }

    public int hashCode() {
        String str = this.type;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.panel;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<String> list = this.delete_keys;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.allow_keys;
        int iHashCode4 = (iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str3 = this.strategy;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.time_threshold;
        return iHashCode5 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StrategyCacheClearCmd(type=");
        sb.append((Object) this.type);
        sb.append(", panel=");
        sb.append((Object) this.panel);
        sb.append(", delete_keys=");
        sb.append(this.delete_keys);
        sb.append(", allow_keys=");
        sb.append(this.allow_keys);
        sb.append(", strategy=");
        sb.append((Object) this.strategy);
        sb.append(", time_threshold=");
        sb.append((Object) this.time_threshold);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> getAllow_keys() {
        return this.allow_keys;
    }

    public final List<String> getDelete_keys() {
        return this.delete_keys;
    }

    public final String getPanel() {
        return this.panel;
    }

    public final String getStrategy() {
        return this.strategy;
    }

    public final String getTime_threshold() {
        return this.time_threshold;
    }

    public final String getType() {
        return this.type;
    }

    public StrategyCacheClearCmd() {
        this(null, null, null, null, null, null);
    }

    public StrategyCacheClearCmd(String str, String str2, List<String> list, List<String> list2, String str3, String str4) {
        this.type = str;
        this.panel = str2;
        this.delete_keys = list;
        this.allow_keys = list2;
        this.strategy = str3;
        this.time_threshold = str4;
    }
}
