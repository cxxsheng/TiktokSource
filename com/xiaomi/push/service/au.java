package com.xiaomi.push.service;

import com.xiaomi.push.gr;
import java.util.Map;

/* loaded from: classes3.dex */
public class au {
    public static gr a(gr grVar) {
        Map<String, String> map;
        if (grVar != null && (map = grVar.f669b) != null) {
            map.remove("score_info");
        }
        return grVar;
    }
}
