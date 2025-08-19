package com.loc;

import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;

/* loaded from: classes41.dex */
public final class ei {
    public long a;
    public String b;
    public int c = -113;
    public int d;
    public long e;
    public long f;
    public short g;
    public boolean h;

    public ei(boolean z) {
        this.h = z;
    }

    public static long a(String str) {
        long j;
        if (str == null || str.length() == 0) {
            return 0L;
        }
        int i = 0;
        long j2 = 0;
        for (int length = str.length() - 1; length >= 0; length--) {
            long jCharAt = str.charAt(length);
            if (jCharAt < 48 || jCharAt > 57) {
                long j3 = 97;
                if (jCharAt < 97 || jCharAt > 102) {
                    j3 = 65;
                    if (jCharAt < 65 || jCharAt > 70) {
                        if (jCharAt != 58 && jCharAt != 124) {
                            return 0L;
                        }
                    }
                }
                j = (jCharAt - j3) + 10;
            } else {
                j = jCharAt - 48;
            }
            j2 += j << i;
            i += 4;
        }
        if (i != 48) {
            return 0L;
        }
        return j2;
    }

    public static String a(long j) {
        if (j < 0 || j > 281474976710655L) {
            return null;
        }
        return eq.a(eq.a(j), Constants.COLON_SEPARATOR);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ei clone() {
        ei eiVar = new ei(this.h);
        eiVar.a = this.a;
        eiVar.b = this.b;
        eiVar.c = this.c;
        eiVar.d = this.d;
        eiVar.e = this.e;
        eiVar.f = this.f;
        eiVar.g = this.g;
        eiVar.h = this.h;
        return eiVar;
    }

    public final String a() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.h);
        sb.append("#");
        sb.append(this.a);
        return StringBuilderCache.release(sb);
    }

    public final String toString() {
        return "AmapWifi{mac=" + this.a + ", ssid='" + this.b + "', rssi=" + this.c + ", frequency=" + this.d + ", timestamp=" + this.e + ", lastUpdateUtcMills=" + this.f + ", freshness=" + ((int) this.g) + ", connected=" + this.h + '}';
    }
}
