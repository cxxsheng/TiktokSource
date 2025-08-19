package com.bytedance.ies.bullet.prefetchv2;

import java.io.ByteArrayOutputStream;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class PrefetchResult {
    public Integer LIZ;
    public Map<String, String> LIZIZ;
    public JSONObject LIZJ;
    public Long LIZLLL;
    public Long LJ;
    public Long LJFF;
    public String LJI;
    public String LJII = "unknown";
    public ByteArrayOutputStream LJIIIIZZ;
    public boolean LJIIIZ;

    public final JSONObject getBody() {
        return this.LIZJ;
    }

    public final boolean LIZ() {
        long jLongValue;
        boolean z;
        boolean z2;
        Long l = this.LJ;
        Long l2 = this.LJFF;
        Long l3 = this.LIZLLL;
        if (l3 == null) {
            return true;
        }
        long jLongValue2 = l3.longValue();
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 30000;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if ((jCurrentTimeMillis - jLongValue) - jLongValue2 > 0) {
            z = true;
        } else {
            z = false;
        }
        if (l2 != null && jCurrentTimeMillis > l2.longValue()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z || z2) {
            return true;
        }
        return false;
    }
}
