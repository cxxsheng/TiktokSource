package com.xiaomi.push;

import java.util.Map;

/* loaded from: classes3.dex */
public class eg implements ee {
    public ee a;

    public static class a {
        public static eg a = new eg();
    }

    public eg() {
    }

    public static eg a() {
        return a.a;
    }

    @Override // com.xiaomi.push.ee
    public void a(ed edVar) {
        ee eeVar = this.a;
        if (eeVar != null) {
            eeVar.a(edVar);
        }
    }

    @Override // com.xiaomi.push.ee
    public void a(String str, Map<String, Object> map) {
        ee eeVar = this.a;
        if (eeVar != null) {
            eeVar.a(str, map);
        }
    }
}
