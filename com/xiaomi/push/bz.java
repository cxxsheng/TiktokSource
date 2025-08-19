package com.xiaomi.push;

import android.system.Os;
import java.io.File;

/* loaded from: classes3.dex */
public class bz {
    public static long a(String str) {
        long j = 0;
        try {
            if (new File(str).exists()) {
                j = Os.stat(str).st_size;
                return j;
            }
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
        }
        return j;
    }
}
