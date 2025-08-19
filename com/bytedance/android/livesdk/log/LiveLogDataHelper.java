package com.bytedance.android.livesdk.log;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes52.dex */
public class LiveLogDataHelper {
    public static LiveLogDataHelper LIZIZ;
    public final Map<String, String> LIZ = new HashMap();

    public static synchronized LiveLogDataHelper inst() {
        if (LIZIZ == null) {
            LIZIZ = new LiveLogDataHelper();
        }
        return LIZIZ;
    }

    public boolean containsKey(long j, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(j);
        sb.append(str);
        return ((HashMap) this.LIZ).containsKey(StringBuilderCache.release(sb));
    }

    public String getValueForRoom(long j, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(j);
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        if (((HashMap) this.LIZ).containsKey(strRelease)) {
            return (String) ((HashMap) this.LIZ).get(strRelease);
        }
        return "";
    }

    public void setKeyValueForRoom(long j, String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(j);
        sb.append(str);
        ((HashMap) this.LIZ).put(StringBuilderCache.release(sb), str2);
    }
}
