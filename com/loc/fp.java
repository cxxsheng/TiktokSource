package com.loc;

import android.text.TextUtils;
import java.util.Map;

/* loaded from: classes41.dex */
public final class fp extends s {
    public Map<String, String> a;
    public Map<String, String> b;
    public String c = "";
    public byte[] d;
    public String e;

    @Override // com.loc.bu
    public final Map<String, String> a() {
        return this.a;
    }

    public final void a(Map<String, String> map) {
        this.a = map;
    }

    public final void a(byte[] bArr) {
        this.d = bArr;
    }

    @Override // com.loc.bu
    public final String b() {
        return this.c;
    }

    public final void b(String str) {
        this.c = str;
    }

    public final void b(Map<String, String> map) {
        this.b = map;
    }

    @Override // com.loc.s, com.loc.bu
    public final String c() {
        return !TextUtils.isEmpty(this.e) ? this.e : super.c();
    }

    public final void c(String str) {
        this.e = str;
    }

    @Override // com.loc.bu
    public final byte[] d() {
        return this.d;
    }

    @Override // com.loc.bu
    public final Map<String, String> e() {
        return this.b;
    }
}
