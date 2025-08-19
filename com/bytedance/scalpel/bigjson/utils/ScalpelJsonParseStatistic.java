package com.bytedance.scalpel.bigjson.utils;

import X.C1275050jAy;
import X.C1275100jB3;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes21.dex */
public class ScalpelJsonParseStatistic {
    public static void enterJsonWithString(String str, String str2) {
        if (str != null && !str.isEmpty()) {
            C1275100jB3 c1275100jB3 = new C1275100jB3();
            c1275100jB3.LIZ = str;
            c1275100jB3.LIZIZ = System.identityHashCode(str);
            C1275050jAy.LIZ(c1275100jB3, str2.hashCode(), "string->JSONObject");
        }
    }

    public static void enterToStringWithObj(Object obj, Object obj2) {
        if (obj == null) {
            return;
        }
        C1275100jB3 c1275100jB3 = new C1275100jB3();
        c1275100jB3.LIZIZ = System.identityHashCode(obj);
        C1275050jAy.LIZ(c1275100jB3, obj2.hashCode(), "JSONObject->string");
    }

    public static void exitJsonWithString(Object obj, String str) {
        C1275100jB3 c1275100jB3;
        int iHashCode = str.hashCode();
        if (C1275050jAy.LJI.get() > 0) {
            ConcurrentHashMap<Integer, C1275100jB3> concurrentHashMap = C1275050jAy.LIZLLL;
            if (concurrentHashMap.containsKey(Integer.valueOf(iHashCode)) && obj != null && (c1275100jB3 = concurrentHashMap.get(Integer.valueOf(iHashCode))) != null) {
                c1275100jB3.LIZJ = System.identityHashCode(obj);
                C1275050jAy.LIZJ(iHashCode);
            }
        }
    }

    public static void exitToStringWithObj(String str, Object obj) {
        C1275100jB3 c1275100jB3;
        int iHashCode = obj.hashCode();
        if (C1275050jAy.LJI.get() > 0) {
            ConcurrentHashMap<Integer, C1275100jB3> concurrentHashMap = C1275050jAy.LIZLLL;
            if (concurrentHashMap.containsKey(Integer.valueOf(iHashCode)) && str != null && str.length() != 0 && (c1275100jB3 = concurrentHashMap.get(Integer.valueOf(iHashCode))) != null) {
                c1275100jB3.LIZ = str;
                c1275100jB3.LIZJ = System.identityHashCode(str);
                C1275050jAy.LIZJ(iHashCode);
            }
        }
    }
}
