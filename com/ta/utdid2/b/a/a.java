package com.ta.utdid2.b.a;

import android.content.Context;
import android.content.SharedPreferences;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ta.utdid2.a.a.d;

/* loaded from: classes3.dex */
public class a {
    public SharedPreferences.Editor a;

    /* renamed from: a, reason: collision with other field name */
    public SharedPreferences f89a;

    private void f() {
        SharedPreferences sharedPreferences;
        if (this.a == null && (sharedPreferences = this.f89a) != null) {
            this.a = sharedPreferences.edit();
        }
    }

    public boolean commit() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        SharedPreferences.Editor editor = this.a;
        if (editor != null) {
            if (this.f89a != null) {
                editor.putLong("t", jCurrentTimeMillis);
            }
            if (!this.a.commit()) {
                return false;
            }
            return true;
        }
        return true;
    }

    public String getString(String str) {
        SharedPreferences sharedPreferences = this.f89a;
        if (sharedPreferences != null) {
            String string = sharedPreferences.getString(str, "");
            if (!d.b(string)) {
                return string;
            }
        }
        return "";
    }

    public a(Context context, String str) {
        if (context != null) {
            this.f89a = KevaSpAopHook.getSharedPreferences(context, str, 0);
        }
    }

    public void putString(String str, String str2) {
        if (!d.b(str) && !str.equals("t")) {
            f();
            SharedPreferences.Editor editor = this.a;
            if (editor != null) {
                editor.putString(str, str2);
            }
        }
    }
}
