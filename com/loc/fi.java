package com.loc;

import android.net.wifi.WifiInfo;
import android.text.TextUtils;

/* loaded from: classes41.dex */
public final class fi {
    public WifiInfo a;
    public String b;
    public String c;
    public int d = -1;

    public fi(WifiInfo wifiInfo) {
        this.a = wifiInfo;
    }

    public final String a() {
        if (this.c == null) {
            this.c = fg.a(this.a);
        }
        return this.c;
    }

    public final String b() {
        if (this.b == null) {
            this.b = fg.b(this.a);
        }
        return this.b;
    }

    public final int c() {
        if (this.d == -1) {
            this.d = fg.c(this.a);
        }
        return this.d;
    }

    public final boolean d() {
        return (this.a == null || TextUtils.isEmpty(b()) || !gd.a(a())) ? false : true;
    }
}
