package com.bytedance.bdinstall.oaid;

import X.C0I9Q;
import X.C0IAZ;
import X.C0IBF;
import X.C0IBH;
import X.C0ICS;
import X.C0ICZ;
import X.C0IDN;
import X.C0IDO;
import X.C0IDQ;
import X.C442550HGw;
import X.C466050I9g;
import X.C466080I9j;
import X.C466810ICe;
import X.C467070IDe;
import Y.ACallableS397S0100000_10;
import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class Oaid {
    public static volatile Oaid LJIIJ;
    public final C0IDQ LIZ;
    public final C0IDN LIZIZ;
    public final boolean LIZJ;
    public final Context LIZLLL;
    public final AtomicBoolean LJ = new AtomicBoolean(false);
    public C0ICZ LJFF;
    public Future<C0ICS> LJI;
    public C0ICS LJII;
    public C0IBH LJIIIIZZ;
    public C466050I9g LJIIIZ;

    public final synchronized void LJFF() {
        C0ICZ c0icz = this.LJFF;
        if (c0icz != null) {
            c0icz.run();
        }
    }

    public String getOaidId() {
        String str;
        LIZJ();
        C0ICS c0ics = this.LJII;
        if (c0ics != null) {
            str = c0ics.LIZ;
        } else {
            str = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Oaid#getOaidId sOaidId=");
        sb.append(str);
        C0I9Q.LIZLLL(StringBuilderCache.release(sb));
        return str;
    }

    public final void LIZJ() {
        if (this.LJ.compareAndSet(false, true)) {
            if (C0IBF.LIZ <= 0) {
                C0IBF.LIZ = System.currentTimeMillis();
            }
            this.LJI = C442550HGw.LIZJ(C442550HGw.LIZ(C442550HGw.LIZIZ)).submit(new ACallableS397S0100000_10(this, 11));
        }
    }

    public static Oaid instance(Context context) {
        if (LJIIJ == null) {
            synchronized (Oaid.class) {
                if (LJIIJ == null) {
                    LJIIJ = new Oaid(context);
                }
            }
        }
        return LJIIJ;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0150  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public Oaid(android.content.Context r9) {
        /*
            Method dump skipped, instructions count: 420
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdinstall.oaid.Oaid.<init>(android.content.Context):void");
    }

    public final Map<String, String> LIZIZ(long j) {
        long j2;
        boolean zShouldSkip = HeliosOptimize.shouldSkip(9000002, this);
        Object[] objArr = {Long.valueOf(j)};
        if (!(HeliosOptimize.shouldSkip(9000002, this, objArr) | zShouldSkip)) {
            HeliosApiHook heliosApiHook = new HeliosApiHook();
            ExtraInfo extraInfo = new ExtraInfo(false, "(J)Ljava/util/Map;");
            extraInfo.setHashTokenValue(-289898034);
            extraInfo.psm = 0;
            Result resultPreInvoke = heliosApiHook.preInvoke(9000002, "com/bytedance/bdinstall/oaid/Oaid", "getOaid", this, objArr, "java.util.Map", extraInfo);
            if (resultPreInvoke.isIntercept()) {
                return (Map) resultPreInvoke.getReturnValue();
            }
        }
        HashMap map = null;
        if (!this.LIZJ) {
            return null;
        }
        LIZJ();
        C0ICS c0ics = this.LJII;
        if (c0ics == null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            try {
                if (this.LIZ instanceof C466810ICe) {
                    j2 = 100 + j;
                } else {
                    j2 = j;
                }
                C0I9Q.LIZLLL("Oaid#getOaid timeoutMills=" + j2);
                C0ICS c0ics2 = this.LJI.get(j2, TimeUnit.MILLISECONDS);
                C0I9Q.LIZ("Oaid#getOaid  took " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + " ms");
                c0ics = c0ics2;
            } catch (Throwable th) {
                try {
                    CatcherTrace.reportThrowable(th, "c.b.bdinstall.oaid.Oaid", "goa", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                } finally {
                    C0I9Q.LIZ("Oaid#getOaid  took " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + " ms");
                }
            }
        }
        if (c0ics == null) {
            c0ics = this.LJII;
        }
        if (c0ics != null) {
            map = new HashMap();
            LJ(map, "id", c0ics.LIZ);
            LJ(map, "req_id", c0ics.LIZIZ);
            LJ(map, "is_track_limited", String.valueOf(c0ics.LIZJ));
            LJ(map, "take_ms", String.valueOf(c0ics.LIZLLL));
            LJ(map, "time", String.valueOf(c0ics.LJ));
            LJ(map, "query_times", String.valueOf(c0ics.LJFF));
            LJ(map, "hw_id_version_code", String.valueOf(c0ics.LJI));
            if (this.LJIIIZ != null) {
                C0IAZ c0iazLIZJ = C466080I9j.LIZIZ().LIZJ(this.LJIIIZ.LIZ);
                Boolean bool = c0ics.LIZJ;
                if (bool != null && bool.booleanValue()) {
                    c0iazLIZJ.LIZJ = 1;
                } else {
                    c0iazLIZJ.LIZJ = 0;
                }
                c0iazLIZJ.LIZIZ = !TextUtils.isEmpty(c0ics.LIZ) ? 1 : 0;
                c0iazLIZJ.LIZ = 1;
                c0iazLIZJ.LIZLLL = C0IBF.LIZLLL - C0IBF.LIZJ;
            }
        }
        C466050I9g c466050I9g = this.LJIIIZ;
        if (c466050I9g != null) {
            C466080I9j.LIZIZ().LIZJ(c466050I9g.LIZ).onEvent(c466050I9g, "dr_register_param");
        }
        C0I9Q.LIZLLL("Oaid#getOaid return apiMap=" + map);
        return map;
    }

    public final C0ICS LIZ(Context context, C0ICS c0ics) {
        C467070IDe c467070IDeLIZ;
        int i;
        long j;
        int iIntValue;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        C0IDQ c0idq = this.LIZ;
        String string = null;
        if (c0idq == null || (c467070IDeLIZ = c0idq.LIZ(context)) == null) {
            return null;
        }
        int i2 = 1;
        if (c0ics != null) {
            string = c0ics.LIZIZ;
            Integer num = c0ics.LJFF;
            if (num == null) {
                iIntValue = 0;
            } else {
                iIntValue = num.intValue();
            }
            i = iIntValue + 1;
        } else {
            i = -1;
        }
        if (TextUtils.isEmpty(string)) {
            string = UUID.randomUUID().toString();
        }
        if (i > 0) {
            i2 = i;
        }
        long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
        if (c467070IDeLIZ instanceof C0IDO) {
            j = ((C0IDO) c467070IDeLIZ).LIZJ;
        } else {
            j = 0;
        }
        return new C0ICS(c467070IDeLIZ.LIZ, string, Boolean.valueOf(c467070IDeLIZ.LIZIZ), Long.valueOf(jElapsedRealtime2), Long.valueOf(System.currentTimeMillis()), Integer.valueOf(i2), Long.valueOf(j));
    }

    public static <K, V> void LJ(Map<K, V> map, K k, V v) {
        if (v != null) {
            ((HashMap) map).put(k, v);
        }
    }

    public static void LIZLLL(String str, Object obj, JSONObject jSONObject) throws JSONException {
        if (!TextUtils.isEmpty(str) && obj != null) {
            try {
                jSONObject.put(str, obj);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.bdinstall.oaid.Oaid", "safePutNonEmptyValue", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }
}
