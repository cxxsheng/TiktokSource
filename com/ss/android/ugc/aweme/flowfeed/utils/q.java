package com.ss.android.ugc.aweme.flowfeed.utils;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes15.dex */
public final class q {
    public final Map<String, p> LIZ = new HashMap();

    public static class a {
        public static final q LIZ = new q();
    }

    public static q LIZIZ() {
        return a.LIZ;
    }

    public final p LIZJ(String str) {
        if (((HashMap) this.LIZ).isEmpty()) {
            return null;
        }
        return (p) ((HashMap) this.LIZ).get(str);
    }

    public final void LJ(String str) {
        if (((HashMap) this.LIZ).isEmpty()) {
            return;
        }
        ((HashMap) this.LIZ).remove(str);
    }

    public final void LIZ(String str) {
        if (TextUtils.isEmpty(str)) {
            ((HashMap) this.LIZ).clear();
        }
        Iterator it = ((HashMap) this.LIZ).keySet().iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            if (!TextUtils.isEmpty(str2) && str2.startsWith(str)) {
                it.remove();
            }
        }
    }

    public final void LIZLLL(p pVar, String str) {
        ((HashMap) this.LIZ).put(str, pVar);
    }
}
