package com.xiaomi.exif.identifier;

import com.xiaomi.exif.i;

/* loaded from: classes41.dex */
public final class e extends b {
    public static final byte[] b = "http://ns.adobe.com/xap/1.0/\u0000".getBytes(i.a0);
    public byte[] a = null;

    @Override // com.xiaomi.exif.identifier.b
    public final byte[] b() {
        return b;
    }

    @Override // com.xiaomi.exif.identifier.b
    public final byte c() {
        return (byte) -31;
    }

    @Override // com.xiaomi.exif.identifier.b
    public final String d() {
        return "XmpIdentifier";
    }

    @Override // com.xiaomi.exif.identifier.b
    public final byte[] a() {
        return this.a;
    }

    @Override // com.xiaomi.exif.identifier.b
    public final void a(byte[] bArr) {
        this.a = bArr;
    }
}
