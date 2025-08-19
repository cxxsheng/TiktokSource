package com.bytedance.android.livesdk.log.model;

import X.C0E5W;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class LiveSearchLog {
    public static final Companion Companion = new Companion();
    public static final String[] LJIIIIZZ = {"is_recommend", "channel_id", "is_default_search", "previous_page"};
    public long LIZ;
    public final Map<Long, String> LIZIZ = Collections.synchronizedMap(new HashMap());
    public final Map<Long, String> LIZJ = Collections.synchronizedMap(new HashMap());
    public final Map<Long, String> LIZLLL = Collections.synchronizedMap(new HashMap());
    public final Map<Long, String> LJ = Collections.synchronizedMap(new HashMap());
    public String LJFF;
    public String LJI;
    public String LJII;

    public static final class Companion {
        public final String[] getLIVE_SEARCH_LOG_KEYS() {
            return LiveSearchLog.LJIIIIZZ;
        }
    }

    public final String getCurrentBtmPageId() {
        return this.LJI;
    }

    public final long getCurrentRoomId() {
        return this.LIZ;
    }

    public final String getLogExtra() {
        return this.LJII;
    }

    public final Map<Long, String> getSearchIds() {
        return this.LIZJ;
    }

    public final Map<Long, String> getSearchJumps() {
        return this.LJ;
    }

    public final String getSearchParams() {
        return this.LJFF;
    }

    public final Map<Long, String> getSearchParamsMap() {
        return this.LIZLLL;
    }

    public final Map<Long, String> getSearchResultIds() {
        return this.LIZIZ;
    }

    public final Map<String, String> getSearchMap() {
        String str = this.LJFF;
        HashMap map = new HashMap();
        try {
            Set<Map.Entry<String, JsonElement>> setEntrySet = C0E5W.LIZLLL.parse(str).getAsJsonObject().entrySet();
            Intrinsics.checkNotNullExpressionValue(setEntrySet, "entrySet(...)");
            Iterator<T> it = setEntrySet.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                map.put(entry.getKey(), ((JsonElement) entry.getValue()).getAsString());
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.log.mo.liv585", "gseapma", "java/lang/Throwable", ProfileManager.VERSION);
        }
        Map<String, String> mapSynchronizedMap = Collections.synchronizedMap(map);
        Intrinsics.checkNotNullExpressionValue(mapSynchronizedMap, "synchronizedMap(...)");
        return mapSynchronizedMap;
    }

    public final LiveSearchLog setBtmPageId(String str) {
        this.LJI = str;
        return this;
    }

    public final void setLogExtra(String str) {
        this.LJII = str;
    }

    public final LiveSearchLog setRoomId(long j) {
        this.LIZ = j;
        return this;
    }

    public final void setSearchParams(String str) {
        this.LJFF = str;
    }
}
