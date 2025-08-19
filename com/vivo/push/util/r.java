package com.vivo.push.util;

import android.content.Context;
import android.os.Process;
import android.util.Log;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes43.dex */
public final class r implements s {
    public static final String a = "(" + Process.myPid() + ")";

    public static boolean a() {
        t.a();
        if (com.vivo.push.h.a.a().b()) {
            return true;
        }
        return false;
    }

    @Override // com.vivo.push.util.s
    public final void a(Context context, String str) {
        if (a()) {
            a(context, str, 0);
        }
    }

    @Override // com.vivo.push.util.s
    public final void b(Context context, String str) {
        if (a()) {
            a(context, str, 1);
        }
    }

    @Override // com.vivo.push.util.s
    public final void c(Context context, String str) {
        if (a()) {
            a(context, str, 2);
        }
    }

    @Override // com.vivo.push.util.s
    public final int b(String str, String str2) {
        "VivoPush.Client.".concat(String.valueOf(str));
        StringBuilder sb = StringBuilderCache.get();
        sb.append(a);
        sb.append(str2);
        StringBuilderCache.release(sb);
        return 0;
    }

    @Override // com.vivo.push.util.s
    public final int c(String str, String str2) {
        "VivoPush.Client.".concat(String.valueOf(str));
        StringBuilder sb = StringBuilderCache.get();
        sb.append(a);
        sb.append(str2);
        StringBuilderCache.release(sb);
        return 0;
    }

    @Override // com.vivo.push.util.s
    public final int a(String str, Throwable th) {
        "VivoPush.Client.".concat(String.valueOf(str));
        Log.getStackTraceString(th);
        return 0;
    }

    @Override // com.vivo.push.util.s
    public final int d(String str, String str2) {
        if (t.a()) {
            "VivoPush.Client.".concat(String.valueOf(str));
            StringBuilder sb = StringBuilderCache.get();
            sb.append(a);
            sb.append(str2);
            StringBuilderCache.release(sb);
            return 0;
        }
        return -1;
    }

    @Override // com.vivo.push.util.s
    public final int e(String str, String str2) {
        if (t.a()) {
            "VivoPush.Client.".concat(String.valueOf(str));
            StringBuilder sb = StringBuilderCache.get();
            sb.append(a);
            sb.append(str2);
            StringBuilderCache.release(sb);
            return 0;
        }
        return -1;
    }

    @Override // com.vivo.push.util.s
    public final int a(String str, String str2) {
        "VivoPush.Client.".concat(String.valueOf(str));
        StringBuilder sb = StringBuilderCache.get();
        sb.append(a);
        sb.append(str2);
        StringBuilderCache.release(sb);
        return 0;
    }

    @Override // com.vivo.push.util.s
    public final int b(String str, String str2, Throwable th) {
        if (t.a()) {
            "VivoPush.Client.".concat(String.valueOf(str));
            StringBuilder sb = StringBuilderCache.get();
            sb.append(a);
            sb.append(str2);
            StringBuilderCache.release(sb);
            return 0;
        }
        return -1;
    }

    private void a(Context context, String str, int i) {
        com.vivo.push.b.n nVar = new com.vivo.push.b.n();
        nVar.b(str);
        nVar.a(i);
        if (i > 0) {
            d("LogController", str);
        }
        nVar.g();
        com.vivo.push.a.a.a(context, nVar, context.getPackageName());
    }

    @Override // com.vivo.push.util.s
    public final int a(String str, String str2, Throwable th) {
        "VivoPush.Client.".concat(String.valueOf(str));
        StringBuilder sb = StringBuilderCache.get();
        sb.append(a);
        sb.append(str2);
        StringBuilderCache.release(sb);
        return 0;
    }
}
