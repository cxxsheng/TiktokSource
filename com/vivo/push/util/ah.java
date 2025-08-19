package com.vivo.push.util;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes37.dex */
public final class ah {
    public static final SimpleDateFormat a = new SimpleDateFormat("yyyy-MM-dd");
    public static final SimpleDateFormat b = new SimpleDateFormat("yyyy-MM-dd HH:mm");
    public static volatile ah c;
    public CopyOnWriteArrayList<a> d = new CopyOnWriteArrayList<>();
    public String e;

    public static class a {
        public long a;
        public long b;

        public final long a() {
            return this.a;
        }

        public final long b() {
            return this.b;
        }

        public a(long j, long j2) {
            this.a = j;
            this.b = j2;
        }
    }

    public static synchronized ah a() {
        if (c == null) {
            c = new ah();
        }
        return c;
    }

    public final boolean a(String str) {
        long time;
        long time2;
        SimpleDateFormat simpleDateFormat;
        SimpleDateFormat simpleDateFormat2;
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        char c2 = 0;
        if (TextUtils.isEmpty(str)) {
            t.c("WindowPeriodManager", "invalid period");
        } else if (TextUtils.equals(str, this.e)) {
            t.c("WindowPeriodManager", "has already updated");
        } else {
            this.e = str;
            this.d.clear();
            Date date = new Date();
            long jA = af.a();
            String[] strArrSplit = str.split(";");
            int length = strArrSplit.length;
            int i = 0;
            while (i < length) {
                String[] strArrSplit2 = strArrSplit[i].split(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                if (strArrSplit2.length == 2) {
                    try {
                        simpleDateFormat = b;
                        StringBuilder sb = StringBuilderCache.get();
                        simpleDateFormat2 = a;
                        sb.append(simpleDateFormat2.format(date));
                        sb.append(" ");
                        sb.append(strArrSplit2[c2]);
                        time = simpleDateFormat.parse(StringBuilderCache.release(sb)).getTime();
                    } catch (Exception e) {
                        e = e;
                        time = -1;
                    }
                    try {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(simpleDateFormat2.format(date));
                        sb2.append(" ");
                        sb2.append(strArrSplit2[1]);
                        time2 = simpleDateFormat.parse(StringBuilderCache.release(sb2)).getTime();
                    } catch (Exception e2) {
                        e = e2;
                        t.a("WindowPeriodManager", "parse window period failed." + e.getMessage());
                        time2 = -1;
                        if (jA <= 0) {
                        }
                        i++;
                        c2 = 0;
                    }
                    if (jA <= 0 && time > 0 && time2 > 0 && time < time2) {
                        this.d.add(new a(time - jA, time2 - jA));
                        t.c("WindowPeriodManager", "set window period to [" + strArrSplit2[0] + ", " + strArrSplit2[1] + "]");
                    }
                }
                i++;
                c2 = 0;
            }
        }
        if (ag.a(this.d)) {
            return true;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - af.a();
        Iterator<a> it = this.d.iterator();
        while (it.hasNext()) {
            a next = it.next();
            if (jCurrentTimeMillis >= next.a() && jCurrentTimeMillis <= next.b()) {
                return true;
            }
        }
        return false;
    }
}
