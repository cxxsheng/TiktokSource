package com.xiaomi.push.service;

import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
public class k {
    public static final Map<String, Long> a = new HashMap();

    public static void a() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Map<String, Long> map = a;
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry<String, Long> entry : map.entrySet()) {
            if (jElapsedRealtime - entry.getValue().longValue() > 60000) {
                arrayList.add(entry.getKey());
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            a.remove(it.next());
        }
    }

    public static boolean a(byte[] bArr, String str) throws NoSuchAlgorithmException {
        boolean z = false;
        if (bArr != null && bArr.length > 0 && !TextUtils.isEmpty(str)) {
            String strA = com.xiaomi.push.ba.a(bArr);
            if (!TextUtils.isEmpty(strA)) {
                Map<String, Long> map = a;
                synchronized (map) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(strA);
                    sb.append(str);
                    if (map.get(StringBuilderCache.release(sb)) != null) {
                        z = true;
                    } else {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(strA);
                        sb2.append(str);
                        map.put(StringBuilderCache.release(sb2), Long.valueOf(SystemClock.elapsedRealtime()));
                    }
                    a();
                }
                return z;
            }
        }
        return false;
    }
}
