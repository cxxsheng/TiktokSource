package com.vivo.push.util;

import O.O;
import android.content.Context;
import android.content.SharedPreferences;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;

/* loaded from: classes37.dex */
public final class ad implements e {
    public static String a = "SpCache";
    public static String b = "com.vivo.push.cache";
    public SharedPreferences c;

    public final void a() {
        SharedPreferences.Editor editorEdit = this.c.edit();
        if (editorEdit != null) {
            editorEdit.clear();
            c.a(editorEdit);
        }
        t.d(a, "system cache is cleared");
    }

    @Override // com.vivo.push.util.e
    public final boolean a(Context context) {
        if (this.c == null) {
            this.c = KevaSpAopHook.getSharedPreferences(context, b, 0);
            return true;
        }
        return true;
    }

    @Override // com.vivo.push.util.e
    public final String a(String str, String str2) {
        String string = this.c.getString(str, str2);
        t.d(a, O.C("getString ", str, " is ", string));
        return string;
    }
}
