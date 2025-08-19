package com.loc;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.amap.api.location.AMapLocation;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public final class ga {
    public static ga f;
    public static long i;
    public File d;
    public String e;
    public Context g;
    public boolean h;
    public LinkedHashMap<String, Long> c = new LinkedHashMap<>();
    public String a = "";
    public String b = null;

    public ga(Context context) {
        this.e = null;
        Context applicationContext = context.getApplicationContext();
        this.g = applicationContext;
        String path = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(applicationContext).getPath();
        if (this.e == null) {
            this.e = gd.l(this.g);
        }
        try {
            this.d = new File(path, "reportRecorder");
        } catch (Throwable th) {
            el.a(th);
        }
        c();
    }

    public static synchronized ga a(Context context) {
        if (f == null) {
            f = new ga(context);
        }
        return f;
    }

    private boolean b(Context context) {
        if (this.b == null) {
            this.b = gc.a(context, "pref", "lastavedate", "0");
        }
        if (this.b.equals(this.a)) {
            return false;
        }
        SharedPreferences.Editor editorA = gc.a(context, "pref");
        gc.a(editorA, "lastavedate", this.a);
        gc.a(editorA);
        this.b = this.a;
        return true;
    }

    private synchronized void c() {
        LinkedHashMap<String, Long> linkedHashMap = this.c;
        if (linkedHashMap == null || linkedHashMap.size() <= 0) {
            try {
                this.a = new SimpleDateFormat("yyyyMMdd").format(new Date(System.currentTimeMillis()));
                Iterator<String> it = gd.a(this.d).iterator();
                while (it.hasNext()) {
                    try {
                        String[] strArrSplit = new String(fk.b(q.b(it.next()), this.e), "UTF-8").split(Constants.ACCEPT_TIME_SEPARATOR_SP);
                        if (strArrSplit != null && strArrSplit.length > 1) {
                            this.c.put(strArrSplit[0], Long.valueOf(Long.parseLong(strArrSplit[1])));
                        }
                    } catch (UnsupportedEncodingException e) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            } catch (Throwable th) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
    }

    private void d() {
        try {
            StringBuilder sb = new StringBuilder();
            for (Map.Entry<String, Long> entry : this.c.entrySet()) {
                try {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(entry.getKey());
                    sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    sb2.append(entry.getValue());
                    String strRelease = StringBuilderCache.release(sb2);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(q.b(fk.a(strRelease.getBytes("UTF-8"), this.e)));
                    sb3.append("\n");
                    sb.append(StringBuilderCache.release(sb3));
                } catch (UnsupportedEncodingException e) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
            String string = sb.toString();
            if (TextUtils.isEmpty(string)) {
                return;
            }
            gd.a(this.d, string);
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public final synchronized void a() {
        if (this.h) {
            d();
            this.h = false;
        }
    }

    public final synchronized void a(AMapLocation aMapLocation) {
        try {
            if ((!this.c.containsKey(this.a) && this.c.size() >= 8) || (this.c.containsKey(this.a) && this.c.size() >= 9)) {
                ArrayList arrayList = new ArrayList();
                Iterator<Map.Entry<String, Long>> it = this.c.entrySet().iterator();
                while (it.hasNext()) {
                    try {
                        arrayList.add(it.next().getKey());
                    } catch (Throwable th) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    }
                    if (arrayList.size() == this.c.size() - 7) {
                        break;
                    }
                }
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    this.c.remove((String) it2.next());
                }
            }
            if (aMapLocation.getErrorCode() != 0) {
                return;
            }
            if (aMapLocation.getLocationType() == 6 || aMapLocation.getLocationType() == 5) {
                return;
            }
            if (this.c.containsKey(this.a)) {
                long jLongValue = this.c.get(this.a).longValue() + 1;
                i = jLongValue;
                this.c.put(this.a, Long.valueOf(jLongValue));
            } else {
                this.c.put(this.a, 1L);
                i = 1L;
            }
            long j = i;
            if (j != 0 && j % 100 == 0) {
                a();
            }
            this.h = true;
        } catch (Throwable th2) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
        }
    }

    public final synchronized void b() {
        try {
            if (b(this.g)) {
                for (Map.Entry<String, Long> entry : this.c.entrySet()) {
                    try {
                        if (!this.a.equals(entry.getKey())) {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("param_long_first", entry.getKey());
                            jSONObject.put("param_long_second", entry.getValue());
                            gb.a(this.g, "O023", jSONObject);
                        }
                    } catch (Throwable th) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    }
                }
            }
        } catch (Throwable th2) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
        }
    }
}
