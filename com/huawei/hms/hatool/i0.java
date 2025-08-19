package com.huawei.hms.hatool;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
public class i0 implements n0 {
    public CallbackRunnable _d_p;
    public byte[] a;
    public String b;
    public String c;
    public String d;
    public String e;
    public List<q> f;

    public i0(byte[] bArr, String str, String str2, String str3, String str4, List<q> list) {
        this.a = (byte[]) bArr.clone();
        this.b = str;
        this.c = str2;
        this.e = str3;
        this.d = str4;
        this.f = list;
    }

    public final b0 a(Map<String, String> map) {
        return a0.a(this.b, this.a, map);
    }

    public final Map<String, String> a() {
        return d1.b(this.c, this.e, this.d);
    }

    public final void b() {
        o0.c().a(new l0(this.f, this.c, this.d, this.e));
    }

    @Override // java.lang.Runnable
    public void run() {
        y.c("hmsSdk", "send data running");
        int iB = a(a()).b();
        if (iB != 200) {
            b();
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("events PostRequest sendevent TYPE : %s, TAG : %s, resultCode: %d ,reqID:");
        sb.append(this.d);
        y.b("hmsSdk", StringBuilderCache.release(sb), this.e, this.c, Integer.valueOf(iB));
    }
}
