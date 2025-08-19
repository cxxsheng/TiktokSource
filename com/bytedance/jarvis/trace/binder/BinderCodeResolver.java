package com.bytedance.jarvis.trace.binder;

import O.O;
import android.util.SparseArray;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class BinderCodeResolver {
    public static final Map<String, SparseArray<String>> cache = new HashMap();

    public static void clear() {
        cache.clear();
    }

    public static SparseArray<String> realResolve(String str) {
        SparseArray<String> sparseArray = new SparseArray<>();
        try {
            new StringBuilder();
            for (Field field : GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(O.C(str, "$Stub")).getDeclaredFields()) {
                if (Modifier.isStatic(field.getModifiers()) && field.getType().equals(Integer.TYPE)) {
                    String name = field.getName();
                    if (name.startsWith("TRANSACTION_")) {
                        field.setAccessible(true);
                        sparseArray.put(((Integer) field.get(null)).intValue(), name);
                    }
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ja.tra2.bin.BinderCodeResolver", "realResolve", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        return sparseArray;
    }

    public static String resolve(String str, int i) {
        Map<String, SparseArray<String>> map = cache;
        SparseArray<String> sparseArrayRealResolve = map.get(str);
        if (sparseArrayRealResolve == null) {
            sparseArrayRealResolve = realResolve(str);
            map.put(str, sparseArrayRealResolve);
        }
        if (i < sparseArrayRealResolve.size()) {
            return sparseArrayRealResolve.get(i);
        }
        return null;
    }
}
