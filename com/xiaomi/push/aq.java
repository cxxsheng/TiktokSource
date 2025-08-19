package com.xiaomi.push;

/* loaded from: classes3.dex */
public class aq implements as {
    public final String a;
    public final String b;

    @Override // com.xiaomi.push.as
    public String a() {
        return this.a;
    }

    @Override // com.xiaomi.push.as
    public String b() {
        return this.b;
    }

    public aq(String str, String str2) {
        if (str != null) {
            this.a = str;
            this.b = str2;
            return;
        }
        throw new IllegalArgumentException("Name may not be null");
    }
}
