package com.ss.android.ugc.aweme.player.sdk.util;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class FirstFrameTimeStageRecorder {
    public static final FirstFrameTimeStageRecorder LIZIZ = new FirstFrameTimeStageRecorder();
    public final Map<String, Map<String, Long>> LIZ = new LinkedHashMap<String, Map<String, Long>>() { // from class: com.ss.android.ugc.aweme.player.sdk.util.FirstFrameTimeStageRecorder.1
        @Override // java.util.LinkedHashMap
        public boolean removeEldestEntry(Map.Entry<String, Map<String, Long>> entry) {
            if (size() > 3) {
                return true;
            }
            return false;
        }
    };

    public static FirstFrameTimeStageRecorder LIZ() {
        return LIZIZ;
    }

    public final void LIZIZ(String str, String str2) {
        Map linkedHashMap;
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (this) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            if ("player_try_play".equals(str2)) {
                ((HashMap) this.LIZ).remove(str);
                linkedHashMap = new LinkedHashMap();
                ((HashMap) this.LIZ).put(str, linkedHashMap);
            } else {
                linkedHashMap = (Map) ((LinkedHashMap) this.LIZ).get(str);
                if (linkedHashMap != null) {
                    if (linkedHashMap.containsKey(str2)) {
                    }
                }
                return;
            }
            linkedHashMap.put(str2, Long.valueOf(jCurrentTimeMillis));
        }
    }
}
