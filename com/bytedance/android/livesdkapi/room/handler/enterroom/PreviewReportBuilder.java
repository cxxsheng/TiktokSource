package com.bytedance.android.livesdkapi.room.handler.enterroom;

import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class PreviewReportBuilder {
    public final Map<String, Object> LIZ = new LinkedHashMap();

    public final PreviewReportData build() {
        String string;
        Map<String, Object> map = this.LIZ;
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map.size()));
        for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value == null || (string = value.toString()) == null) {
                string = "";
            }
            linkedHashMap.put(key, string);
        }
        return new PreviewReportData(linkedHashMap);
    }

    public PreviewReportBuilder(DataCenter dataCenter) {
    }

    public final PreviewReportBuilder put(String key, Object obj) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (obj != null) {
            this.LIZ.put(key, obj);
        }
        return this;
    }
}
