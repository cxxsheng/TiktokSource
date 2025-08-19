package com.bytedance.android.livesdkapi.room.handler.enterroom;

import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class PreviewReportData {
    public final Map<String, String> LIZ;
    public final DataCenter LIZIZ;
    public DataCenter LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PreviewReportData)) {
            return false;
        }
        PreviewReportData previewReportData = (PreviewReportData) obj;
        return Intrinsics.areEqual(this.LIZ, previewReportData.LIZ) && Intrinsics.areEqual(this.LIZIZ, previewReportData.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        DataCenter dataCenter = this.LIZIZ;
        return iHashCode + (dataCenter == null ? 0 : dataCenter.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreviewReportData(map=");
        sb.append(this.LIZ);
        sb.append(", dc=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final DataCenter getDataCenter() {
        return this.LIZJ;
    }

    public final Map<String, String> getReportMap() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(this.LIZ);
        return linkedHashMap;
    }

    public final void setDataCenter(DataCenter dataCenter) {
        this.LIZJ = dataCenter;
    }

    public PreviewReportData(Map map) {
        Intrinsics.checkNotNullParameter(map, "map");
        this.LIZ = map;
        this.LIZIZ = null;
    }
}
