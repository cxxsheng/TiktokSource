package com.loc;

import com.loc.bu;
import java.util.Map;

/* loaded from: classes41.dex */
public final class bo extends bu {
    public byte[] a;
    public Map<String, String> b;

    public bo(byte[] bArr, Map<String, String> map) {
        this.a = bArr;
        this.b = map;
        a(bu.a.SINGLE);
        a(bu.c.HTTPS);
    }

    @Override // com.loc.bu
    public final Map<String, String> a() {
        return null;
    }

    @Override // com.loc.bu
    public final String b() {
        return "https://adiu.amap.com/ws/device/adius";
    }

    @Override // com.loc.bu
    public final byte[] d() {
        return this.a;
    }

    @Override // com.loc.bu
    public final Map<String, String> e() {
        return this.b;
    }
}
