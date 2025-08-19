package com.umeng.mc;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.umeng.message.common.UPLog;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public class j {
    public static volatile j c;
    public i a = new i();
    public String b;
    public List<a> d;

    public interface a {
        void a(String str, long j, long j2);

        void a(String str, String str2, long j, long j2);
    }

    private long c() {
        return a("a_end_time");
    }

    private long d() {
        return a("session_start_time");
    }

    public static j a() {
        if (c == null) {
            synchronized (j.class) {
                if (c == null) {
                    c = new j();
                }
            }
        }
        return c;
    }

    private boolean e() {
        try {
            SharedPreferences sharedPreferencesC = Util.c();
            return this.a.a(sharedPreferencesC.getLong("a_start_time", 0L), sharedPreferencesC.getLong("a_end_time", 0L));
        } catch (Exception unused) {
            return false;
        }
    }

    public String b() {
        String string = "";
        try {
            synchronized (j.class) {
                string = Util.c().getString("pre_session_id", "");
            }
            return string;
        } catch (Exception unused) {
            return string;
        }
    }

    private boolean e(Context context) {
        if (TextUtils.isEmpty(this.b) || o.a().a(this.b) <= 0) {
            return false;
        }
        return true;
    }

    public void a(a aVar) {
        if (aVar == null) {
            return;
        }
        if (this.d == null) {
            this.d = new ArrayList();
        }
        if (!this.d.contains(aVar)) {
            this.d.add(aVar);
        }
    }

    public String b(Context context) {
        if (TextUtils.isEmpty(this.b)) {
            try {
                this.b = Util.c().getString("session_id", null);
            } catch (Exception unused) {
            }
        }
        return this.b;
    }

    private String d(Context context) {
        try {
            SharedPreferences.Editor editorEdit = Util.c().edit();
            editorEdit.putString("pre_session_id", b(context));
            editorEdit.commit();
        } catch (Exception unused) {
        }
        long jC = c();
        long jD = d();
        String str = this.b;
        a(jD, jC, str, false);
        this.b = this.a.a(context);
        a(jD, jC, str, true);
        this.a.a(context, this.b);
        return this.b;
    }

    public boolean c(Context context) {
        if (TextUtils.isEmpty(this.b)) {
            if (g.a()) {
                UPLog.f("MC", "[SessionIdManager] isNeedGenerateNewSession: mSessionId is empty.");
            }
            this.b = b(context);
        }
        if (!TextUtils.isEmpty(this.b) && !e() && !e(context)) {
            return false;
        }
        return true;
    }

    public synchronized String a(Context context) {
        this.b = b(context);
        if (c(context)) {
            try {
                this.b = d(context);
            } catch (Exception unused) {
            }
        }
        return this.b;
    }

    private long a(String str) {
        try {
            long j = Util.c().getLong(str, 0L);
            if (j > 0) {
                return j;
            }
        } catch (Exception unused) {
        }
        return System.currentTimeMillis();
    }

    private void a(long j, long j2, String str, boolean z) {
        List<a> list = this.d;
        if (list != null) {
            for (a aVar : list) {
                if (z) {
                    try {
                        aVar.a(str, this.b, j, j2);
                    } catch (Exception unused) {
                    }
                } else {
                    aVar.a(this.b, j, j2);
                }
            }
        }
    }
}
