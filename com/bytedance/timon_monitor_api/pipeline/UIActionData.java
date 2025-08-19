package com.bytedance.timon_monitor_api.pipeline;

import X.C1248780iUb;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes21.dex */
public final class UIActionData implements Serializable {
    public static final C1248780iUb Companion = new Object() { // from class: X.0iUb
    };
    public static final long serialVersionUID = 0;

    @SerializedName("action_type")
    public String action_type;

    @SerializedName("extra_info")
    public Map<String, String> extra_info;

    @SerializedName("ts")
    public long ts;

    public final Object[] LIZ() {
        return new Object[]{this.action_type, Long.valueOf(this.ts), this.extra_info};
    }

    public final UIActionData copy(String str, long j, Map<String, String> map) {
        return new UIActionData(str, j, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof UIActionData) {
            return CheckNpe.checkEqual(((UIActionData) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("UIActionData:%s,%s,%s", LIZ());
    }

    public final String getAction_type() {
        return this.action_type;
    }

    public final Map<String, String> getExtra_info() {
        return this.extra_info;
    }

    public final long getTs() {
        return this.ts;
    }

    public final void setAction_type(String str) {
        this.action_type = str;
    }

    public final void setExtra_info(Map<String, String> map) {
        this.extra_info = map;
    }

    public final void setTs(long j) {
        this.ts = j;
    }

    public UIActionData(String str, long j, Map<String, String> map) {
        this.action_type = str;
        this.ts = j;
        this.extra_info = map;
    }
}
