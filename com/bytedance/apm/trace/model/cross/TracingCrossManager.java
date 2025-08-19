package com.bytedance.apm.trace.model.cross;

import X.C413001cL;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public class TracingCrossManager {
    public static Map<String, C413001cL> sCrossTracingContext = new ConcurrentHashMap();

    public static void unRegisterCross(String str) {
        sCrossTracingContext.remove(str);
    }

    public static void registerCross(String str, C413001cL c413001cL) {
        sCrossTracingContext.put(str, c413001cL);
    }

    public static void onPassBackAsChild(String str, String str2, ArrayList<NativeSpan> arrayList) {
        C413001cL c413001cL = sCrossTracingContext.get(str);
        if (c413001cL != null) {
            sCrossTracingContext.remove(str);
            synchronized (c413001cL) {
            }
        }
    }

    public static void onPassBackAsReference(String str, String str2, ArrayList<NativeSpan> arrayList) {
        C413001cL c413001cL = sCrossTracingContext.get(str);
        if (c413001cL != null) {
            sCrossTracingContext.remove(str);
            synchronized (c413001cL) {
            }
        }
    }
}
