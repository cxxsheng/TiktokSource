package com.umeng.mc;

import android.content.Context;
import android.content.SharedPreferences;
import com.bytedance.memoryx.StringBuilderCache;
import com.umeng.message.common.UPLog;

/* loaded from: classes3.dex */
public class i {
    public long a = 30000;

    public String a(Context context) {
        String str = Util.b;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (str != null) {
            return Util.a(jCurrentTimeMillis + str + "02:00:00:00:00:00");
        }
        throw new RuntimeException("Appkey is null or empty, Please check!");
    }

    public boolean a(long j, long j2) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (g.a()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[SessionIdManager]  interval of last session is: ");
            sb.append(jCurrentTimeMillis - j);
            UPLog.f("MC", StringBuilderCache.release(sb));
        }
        if ((j == 0 || jCurrentTimeMillis - j >= this.a) && j2 > 0 && jCurrentTimeMillis - j2 > this.a) {
            return true;
        }
        return false;
    }

    public void a(Context context, String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            SharedPreferences.Editor editorEdit = Util.c().edit();
            editorEdit.putString("session_id", str);
            editorEdit.putLong("session_end_time", 0L);
            editorEdit.putLong("a_start_time", jCurrentTimeMillis);
            editorEdit.putLong("a_end_time", 0L);
            editorEdit.commit();
        } catch (Exception unused) {
        }
    }
}
