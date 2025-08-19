package com.xiaomi.push;

import android.util.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.push.eu;

/* loaded from: classes3.dex */
public class er {
    public static final boolean a = Log.isLoggable("BCompressed", 3);

    public static byte[] a(eq eqVar, byte[] bArr) {
        try {
            byte[] bArrA = eu.a.a(bArr);
            if (a) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("decompress ");
                sb.append(bArr.length);
                sb.append(" to ");
                sb.append(bArrA.length);
                sb.append(" for ");
                sb.append(eqVar);
                com.xiaomi.channel.commonutils.logger.b.m1120a("BCompressed", StringBuilderCache.release(sb));
                if (eqVar.f495a == 1) {
                    com.xiaomi.channel.commonutils.logger.b.m1120a("BCompressed", "decompress not support upStream");
                }
            }
            return bArrA;
        } catch (Exception e) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("decompress error ");
            sb2.append(e);
            com.xiaomi.channel.commonutils.logger.b.m1120a("BCompressed", StringBuilderCache.release(sb2));
            return bArr;
        }
    }
}
