package com.loc;

import com.bytedance.common.profilesdk.ProfileManager;
import com.loc.bu;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes41.dex */
public final class av extends s {
    public byte[] a;
    public String b;

    public av(byte[] bArr, String str) {
        this.b = ProfileManager.VERSION;
        this.a = (byte[]) bArr.clone();
        this.b = str;
        a(bu.a.SINGLE);
        a(bu.c.HTTP);
    }

    @Override // com.loc.bu
    public final Map<String, String> a() {
        HashMap map = new HashMap();
        map.put("Content-Type", "application/zip");
        map.put("Content-Length", String.valueOf(this.a.length));
        return map;
    }

    @Override // com.loc.bu
    public final String b() {
        String strC = y.c(ah.b);
        byte[] bArrA = y.a(ah.a);
        byte[] bArr = new byte[bArrA.length + 50];
        System.arraycopy(this.a, 0, bArr, 0, 50);
        System.arraycopy(bArrA, 0, bArr, 50, bArrA.length);
        return String.format(strC, ProfileManager.VERSION, this.b, ProfileManager.VERSION, "open", t.a(bArr));
    }

    @Override // com.loc.bu
    public final byte[] d() {
        return this.a;
    }

    @Override // com.loc.bu
    public final Map<String, String> e() {
        return null;
    }

    @Override // com.loc.bu
    public final boolean h() {
        return false;
    }
}
