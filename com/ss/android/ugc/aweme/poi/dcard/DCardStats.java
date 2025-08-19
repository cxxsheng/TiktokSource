package com.ss.android.ugc.aweme.poi.dcard;

import X.C1011970cKe;
import X.C1012160cKx;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class DCardStats implements Serializable {
    public static final C1011970cKe Companion = new C1011970cKe();
    public static HashMap<String, DCardStats> allStats;
    public static final Keva repo;

    @SerializedName("is_dislike")
    public boolean isDislike;

    @SerializedName("is_skip")
    public boolean isSkip;

    @SerializedName("last_select_timestamp")
    public long lastSelectTimestamp;

    @SerializedName(Scene.SCENE_SERVICE)
    public String scene = "";

    @SerializedName("aweme_id")
    public String awemeId = "";

    @SerializedName("poi_ids")
    public ArrayList<String> poiIds = new ArrayList<>();

    @SerializedName("biz_stats")
    public final HashMap<String, Object> bizStats = new HashMap<>();

    public final String getAwemeId() {
        return this.awemeId;
    }

    public final HashMap<String, Object> getBizStats() {
        return this.bizStats;
    }

    public final long getLastSelectTimestamp() {
        return this.lastSelectTimestamp;
    }

    public final ArrayList<String> getPoiIds() {
        return this.poiIds;
    }

    public final String getScene() {
        return this.scene;
    }

    public final boolean isDislike() {
        return this.isDislike;
    }

    public final boolean isSkip() {
        return this.isSkip;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DCardStats(scene='");
        sb.append(this.scene);
        sb.append("', awemeId='");
        sb.append(this.awemeId);
        sb.append("', poiIds=");
        sb.append(this.poiIds);
        sb.append(", isDislike=");
        sb.append(this.isDislike);
        sb.append(", isSkip=");
        sb.append(this.isSkip);
        sb.append(", lastSelectTimestamp=");
        sb.append(this.lastSelectTimestamp);
        sb.append(", bizStats=");
        sb.append(this.bizStats);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    static {
        Keva repo2 = Keva.getRepo("dcard_stats");
        repo = repo2;
        allStats = new HashMap<>();
        long jCurrentTimeMillis = System.currentTimeMillis() - 2592000000L;
        ArrayList arrayList = new ArrayList();
        Map<String, ?> all = repo2.getAll();
        Intrinsics.checkNotNullExpressionValue(all, "getAll(...)");
        for (Map.Entry<String, ?> entry : all.entrySet()) {
            if (entry.getValue() instanceof String) {
                Object value = entry.getValue();
                Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.String");
                String str = (String) value;
                String key = entry.getKey();
                if (C1012160cKx.LIZIZ(str)) {
                    try {
                        DCardStats dCardStats = (DCardStats) GsonUtil.getGson().fromJson(str, DCardStats.class);
                        allStats.put(key, dCardStats);
                        if (dCardStats.lastSelectTimestamp < jCurrentTimeMillis) {
                            arrayList.add(entry.getKey());
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.dc.DCardStats", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
                        ALog.e("DCardStats", "Failed to init stats: " + th);
                    }
                }
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            repo.erase((String) it.next());
        }
    }

    public final void setDislike(boolean z) {
        this.isDislike = z;
    }

    public final void setLastSelectTimestamp(long j) {
        this.lastSelectTimestamp = j;
    }

    public final void setScene(String str) {
        this.scene = str;
    }

    public final void setSkip(boolean z) {
        this.isSkip = z;
    }

    public final void setAwemeId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.awemeId = str;
    }

    public final void setPoiIds(ArrayList<String> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.poiIds = arrayList;
    }
}
