package com.ss.android.ttve.editorInfo;

import X.C1763920vtT;
import com.ss.android.ttve.nativePort.TECodecNativeLibsLoader;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes30.dex */
public class TEEditorInfoInvoker {
    public static native void nativeInit();

    static {
        TECodecNativeLibsLoader.LIZJ();
    }

    public static void onNativeCallback_onEditorInfoInt(String str, long j) {
        C1763920vtT.LIZ(j, str);
    }

    public static void onNativeCallback_onEditorInfoJson(String str, String str2) {
        C1763920vtT.LIZIZ(str, str2);
    }

    public static void onNativeCallback_onEditorInfoMap(String str, HashMap map) {
        ConcurrentHashMap<String, Object> concurrentHashMap = C1763920vtT.LIZIZ;
        if (concurrentHashMap != null) {
            concurrentHashMap.put(str, map);
        }
    }

    public static void onNativeCallback_onEditorInfoFloat(String str, float f) {
        ConcurrentHashMap<String, Object> concurrentHashMap = C1763920vtT.LIZIZ;
        if (concurrentHashMap != null) {
            concurrentHashMap.put(str, Float.valueOf(f));
        }
    }
}
