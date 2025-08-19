package com.vivo.push.model;

import android.text.TextUtils;

/* loaded from: classes43.dex */
public final class a {
    public String a;
    public long b = -1;
    public int c = -1;
    public String d;
    public boolean e;
    public boolean f;

    public final String a() {
        return this.a;
    }

    public final long b() {
        return this.b;
    }

    public final boolean c() {
        return this.e;
    }

    public final boolean d() {
        return this.f;
    }

    public final String toString() {
        return "PushPackageInfo{mPackageName=" + this.a + ", mPushVersion=" + this.b + ", mPackageVersion=" + this.c + ", mInBlackList=" + this.e + ", mPushEnable=" + this.f + "}";
    }

    public final void a(int i) {
        this.c = i;
    }

    public final void a(String str) {
        this.d = str;
    }

    public a(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.a = str;
            return;
        }
        throw new IllegalAccessError("PushPackageInfo need a non-null pkgName.");
    }

    public final void a(long j) {
        this.b = j;
    }

    public final void a(boolean z) {
        this.f = z;
    }
}
