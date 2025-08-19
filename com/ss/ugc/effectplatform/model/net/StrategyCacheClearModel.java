package com.ss.ugc.effectplatform.model.net;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class StrategyCacheClearModel implements Serializable {
    public final List<StrategyCacheClearCmd> management_cmd;

    public final StrategyCacheClearModel copy(List<StrategyCacheClearCmd> list) {
        return new StrategyCacheClearModel(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof StrategyCacheClearModel) && Intrinsics.areEqual(this.management_cmd, ((StrategyCacheClearModel) obj).management_cmd);
    }

    public int hashCode() {
        List<StrategyCacheClearCmd> list = this.management_cmd;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StrategyCacheClearModel(management_cmd=");
        sb.append(this.management_cmd);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<StrategyCacheClearCmd> getManagement_cmd() {
        return this.management_cmd;
    }

    public StrategyCacheClearModel() {
        this(null);
    }

    public StrategyCacheClearModel(List<StrategyCacheClearCmd> list) {
        this.management_cmd = list;
    }
}
