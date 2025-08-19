package com.bytedance.bdp.bdpbase.event;

import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapphost.AppBrandLogger;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class PreloadLineData {
    public final ArrayList<PreloadLineItem> LIZ;
    public final HashSet<String> LIZIZ;
    public final boolean canCollectMemCpuInfo;
    public final PreloadEntryType entryType;
    public long finishRt;
    public Integer finishTaskId;
    public final String specialType;

    public final boolean addItem(PreloadLineItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        String name = item.LIZ;
        Intrinsics.checkNotNullParameter(name, "name");
        if (this.LIZIZ.contains(name)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("has added item:");
            sb.append(item.LIZ);
            AppBrandLogger.i("PreloadTimeLine", StringBuilderCache.release(sb));
            return false;
        }
        this.LIZ.add(item);
        this.LIZIZ.add(item.LIZ);
        return true;
    }

    public final JSONArray getReportJsonArray(boolean z) throws JSONException {
        JSONArray jSONArray = new JSONArray();
        Iterator<PreloadLineItem> it = this.LIZ.iterator();
        boolean z2 = false;
        JSONObject jSONObject = null;
        while (it.hasNext()) {
            PreloadLineItem next = it.next();
            if (!z2 && next.isLowValue) {
                z2 = false;
            } else {
                z2 = true;
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("name", next.LIZ);
            jSONObject2.put("type", next.LIZIZ.LIZ);
            jSONObject2.put("timestamp", next.timestamp);
            JSONObject jSONObject3 = next.LIZJ;
            if (jSONObject3 != null) {
                jSONObject2.put("params", jSONObject3);
            }
            JSONObject jSONObject4 = next.LIZLLL;
            if (jSONObject4 != null) {
                jSONObject2.put("common", jSONObject4);
            }
            if (Intrinsics.areEqual(next.LIZ, "ev_preload_start")) {
                jSONObject = next.LIZLLL;
            }
            jSONArray.put(jSONObject2);
        }
        if (jSONObject != null) {
            jSONObject.put("is_high_value_data", z2);
        }
        if (z && !z2) {
            return null;
        }
        return jSONArray;
    }

    public PreloadLineData(String preloadId, PreloadEntryType entryType, String mpType) {
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        Intrinsics.checkNotNullParameter(entryType, "entryType");
        Intrinsics.checkNotNullParameter(mpType, "mpType");
        this.entryType = entryType;
        this.LIZ = new ArrayList<>();
        this.LIZIZ = new HashSet<>();
        int iHashCode = mpType.hashCode();
        String str = "micro_game";
        if (iHashCode == 1355178125 ? !mpType.equals("micro_game") : iHashCode == 1590178303 ? !mpType.equals("interaction_game") : !(iHashCode == 1908893825 && mpType.equals("sc_game"))) {
            str = "micro_app";
        }
        this.specialType = str;
        this.canCollectMemCpuInfo = BdpPreloadTimelineUtil.INSTANCE.needCollectMemCpu(preloadId);
    }
}
