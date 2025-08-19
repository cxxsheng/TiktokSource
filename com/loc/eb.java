package com.loc;

import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.io.Serializable;

/* loaded from: classes41.dex */
public abstract class eb implements Serializable {
    public String a;
    public String b;
    public int c;
    public int d;
    public long e;
    public long f;
    public int g;
    public boolean h;
    public boolean i;

    public eb() {
        this.a = "";
        this.b = "";
        this.c = 99;
        this.d = UserPublishActiveness.INVALID_VALUE;
        this.i = true;
    }

    public eb(boolean z, boolean z2) {
        this.a = "";
        this.b = "";
        this.c = 99;
        this.d = UserPublishActiveness.INVALID_VALUE;
        this.h = z;
        this.i = z2;
    }

    public static int a(String str) {
        try {
            return Integer.parseInt(str);
        } catch (Exception e) {
            el.a(e);
            return 0;
        }
    }

    @Override // 
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public abstract eb clone();

    public final void a(eb ebVar) {
        this.a = ebVar.a;
        this.b = ebVar.b;
        this.c = ebVar.c;
        this.d = ebVar.d;
        this.e = ebVar.e;
        this.f = ebVar.f;
        this.g = ebVar.g;
        this.h = ebVar.h;
        this.i = ebVar.i;
    }

    public final int b() {
        return a(this.a);
    }

    public final int c() {
        return a(this.b);
    }

    public String toString() {
        return "AmapCell{mcc=" + this.a + ", mnc=" + this.b + ", signalStrength=" + this.c + ", asulevel=" + this.d + ", lastUpdateSystemMills=" + this.e + ", lastUpdateUtcMills=" + this.f + ", age=" + this.g + ", main=" + this.h + ", newapi=" + this.i + '}';
    }
}
