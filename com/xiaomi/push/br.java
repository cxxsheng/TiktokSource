package com.xiaomi.push;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.push.bv;

/* loaded from: classes3.dex */
public class br extends bv.d {
    public CallbackRunnable _d_p;
    public String a;

    public static br a(String str) {
        return new br(str, "status = ?", new String[]{String.valueOf(2)}, "a job build to delete uploaded job");
    }

    public br(String str, String str2, String[] strArr, String str3) {
        super(str, str2, strArr);
        this.a = str3;
    }
}
