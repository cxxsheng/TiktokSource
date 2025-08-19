package com.xiaomi.push.service;

import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.push.ef;
import com.xiaomi.push.eg;
import com.xiaomi.push.service.XMPushService;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes3.dex */
public class at {
    public final ConcurrentHashMap<String, c> a = new ConcurrentHashMap<>();

    public static class b {
        public static final at a = new at();
    }

    public static class a extends XMPushService.j {
        public CallbackRunnable _d_p;

        @Override // com.xiaomi.push.service.XMPushService.j
        public String a() {
            return "RecordTimeManager clear";
        }

        public a() {
            super(17);
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        /* renamed from: a */
        public void mo1453a() {
            at.a().m1783a();
        }
    }

    public static at a() {
        return b.a;
    }

    public static class c {
        public long a;
        public long b;
        public long c;
        public long d;

        public c() {
        }

        public long a() {
            long j = this.c;
            long j2 = this.b;
            if (j > j2) {
                return j - j2;
            }
            return 0L;
        }

        public long b() {
            long j = this.d;
            long j2 = this.c;
            if (j > j2) {
                return j - j2;
            }
            return 0L;
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    public void m1783a() {
        if (!this.a.isEmpty()) {
            Iterator<Map.Entry<String, c>> it = this.a.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry<String, c> next = it.next();
                if (next != null && next.getValue() != null) {
                    c value = next.getValue();
                    if (Math.abs(SystemClock.elapsedRealtime() - value.b) > ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
                        a(next.getKey(), value);
                        it.remove();
                    }
                } else {
                    it.remove();
                }
            }
        }
    }

    public void a(String str, long j) {
        c cVar = this.a.get(str);
        if (cVar != null) {
            cVar.c = j;
        }
    }

    public void b(String str, long j) {
        c cVarRemove = this.a.remove(str);
        if (cVarRemove != null) {
            cVarRemove.d = j;
            a(str, cVarRemove);
        }
    }

    private void a(String str, c cVar) {
        if (!TextUtils.isEmpty(str) && cVar != null) {
            HashMap map = new HashMap();
            map.put("xmsfVC", Long.valueOf(cVar.a));
            map.put("packetId", str);
            map.put("pTime", Long.valueOf(cVar.a()));
            map.put("bTime", Long.valueOf(cVar.b()));
            eg.a().a(new ef("msg_process_time", map));
        }
    }

    public void a(String str, long j, long j2) {
        c cVar = new c();
        cVar.a = j2;
        cVar.b = j;
        this.a.put(str, cVar);
    }
}
