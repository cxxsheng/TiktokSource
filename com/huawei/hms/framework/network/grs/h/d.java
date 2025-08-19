package com.huawei.hms.framework.network.grs.h;

import android.os.SystemClock;
import com.bytedance.memoryx.StringBuilderCache;
import com.huawei.hms.framework.common.Logger;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes3.dex */
public class d {
    public static final Map<String, a> a = new ConcurrentHashMap(16);

    public static class a {
        public final long a;
        public final long b;

        public a(long j, long j2) {
            this.a = j;
            this.b = j2;
        }

        public boolean a() {
            return SystemClock.elapsedRealtime() - this.b <= this.a;
        }
    }

    public static a a(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("map size of get is before:");
        Map<String, a> map = a;
        sb.append(map.size());
        Logger.v("RequestUtil", StringBuilderCache.release(sb));
        a aVar = map.get(str);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("map size of get is after:");
        sb2.append(map.size());
        Logger.v("RequestUtil", StringBuilderCache.release(sb2));
        return aVar;
    }

    public static void a(String str, a aVar) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("map size of put is before:");
        Map<String, a> map = a;
        sb.append(map.size());
        Logger.v("RequestUtil", StringBuilderCache.release(sb));
        map.put(str, aVar);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("map size of put is after:");
        sb2.append(map.size());
        Logger.v("RequestUtil", StringBuilderCache.release(sb2));
    }
}
