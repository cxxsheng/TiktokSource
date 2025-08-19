package com.ss.android.ugc.aweme.lancet;

import X.C610902Js;
import X.C611602Jz;
import com.bytedance.ies.abmock.ABManager;
import java.util.HashMap;
import java.util.List;
import me.ele.lancet.base.Origin;

/* loaded from: classes.dex */
public class ABReverseLancet {
    public <T> T getValue(boolean z, String str, int i) {
        List<String> listLIZ;
        HashMap<String, Object> mapLIZIZ;
        if (C611602Jz.LIZ && !C610902Js.LIZJ(str) && (listLIZ = C610902Js.LIZ(str)) != null && !listLIZ.isEmpty()) {
            for (String str2 : listLIZ) {
                if (ABManager.getInstance().getBooleanValue(true, str2, 0, false) && (mapLIZIZ = C610902Js.LIZIZ(str2)) != null && mapLIZIZ.containsKey(str)) {
                    return (T) mapLIZIZ.get(str);
                }
            }
        }
        return (T) Origin.call();
    }

    public boolean getBooleanValue(boolean z, String str, int i, boolean z2) {
        List<String> listLIZ;
        HashMap<String, Object> mapLIZIZ;
        if (C611602Jz.LIZ && !C610902Js.LIZJ(str) && (listLIZ = C610902Js.LIZ(str)) != null && !listLIZ.isEmpty()) {
            for (String str2 : listLIZ) {
                if (ABManager.getInstance().getBooleanValue(true, str2, 0, false) && (mapLIZIZ = C610902Js.LIZIZ(str2)) != null && mapLIZIZ.containsKey(str)) {
                    Object obj = mapLIZIZ.get(str);
                    if (obj instanceof Boolean) {
                        return ((Boolean) obj).booleanValue();
                    }
                }
            }
        }
        return ((Boolean) Origin.call()).booleanValue();
    }

    public double getDoubleValue(boolean z, String str, int i, double d) {
        List<String> listLIZ;
        HashMap<String, Object> mapLIZIZ;
        if (C611602Jz.LIZ && !C610902Js.LIZJ(str) && (listLIZ = C610902Js.LIZ(str)) != null && !listLIZ.isEmpty()) {
            for (String str2 : listLIZ) {
                if (ABManager.getInstance().getBooleanValue(true, str2, 0, false) && (mapLIZIZ = C610902Js.LIZIZ(str2)) != null && mapLIZIZ.containsKey(str)) {
                    Object obj = mapLIZIZ.get(str);
                    if (obj instanceof Double) {
                        return ((Double) obj).doubleValue();
                    }
                }
            }
        }
        return ((Double) Origin.call()).doubleValue();
    }

    public float getFloatValue(boolean z, String str, int i, float f) {
        List<String> listLIZ;
        HashMap<String, Object> mapLIZIZ;
        if (C611602Jz.LIZ && !C610902Js.LIZJ(str) && (listLIZ = C610902Js.LIZ(str)) != null && !listLIZ.isEmpty()) {
            for (String str2 : listLIZ) {
                if (ABManager.getInstance().getBooleanValue(true, str2, 0, false) && (mapLIZIZ = C610902Js.LIZIZ(str2)) != null && mapLIZIZ.containsKey(str)) {
                    Object obj = mapLIZIZ.get(str);
                    if (obj instanceof Float) {
                        return ((Float) obj).floatValue();
                    }
                }
            }
        }
        return ((Float) Origin.call()).floatValue();
    }

    public int getIntValue(boolean z, String str, int i, int i2) {
        List<String> listLIZ;
        HashMap<String, Object> mapLIZIZ;
        if (C611602Jz.LIZ && !C610902Js.LIZJ(str) && (listLIZ = C610902Js.LIZ(str)) != null && !listLIZ.isEmpty()) {
            for (String str2 : listLIZ) {
                if (ABManager.getInstance().getBooleanValue(true, str2, 0, false) && (mapLIZIZ = C610902Js.LIZIZ(str2)) != null && mapLIZIZ.containsKey(str)) {
                    Object obj = mapLIZIZ.get(str);
                    if (obj instanceof Integer) {
                        return ((Integer) obj).intValue();
                    }
                }
            }
        }
        return ((Integer) Origin.call()).intValue();
    }

    public long getLongValue(boolean z, String str, int i, long j) {
        List<String> listLIZ;
        HashMap<String, Object> mapLIZIZ;
        if (C611602Jz.LIZ && !C610902Js.LIZJ(str) && (listLIZ = C610902Js.LIZ(str)) != null && !listLIZ.isEmpty()) {
            for (String str2 : listLIZ) {
                if (ABManager.getInstance().getBooleanValue(true, str2, 0, false) && (mapLIZIZ = C610902Js.LIZIZ(str2)) != null && mapLIZIZ.containsKey(str)) {
                    Object obj = mapLIZIZ.get(str);
                    if (obj instanceof Long) {
                        return ((Long) obj).longValue();
                    }
                }
            }
        }
        return ((Long) Origin.call()).longValue();
    }

    public String getStringValue(boolean z, String str, int i, String str2) {
        List<String> listLIZ;
        HashMap<String, Object> mapLIZIZ;
        Object obj;
        if (C611602Jz.LIZ && !C610902Js.LIZJ(str) && (listLIZ = C610902Js.LIZ(str)) != null && !listLIZ.isEmpty()) {
            for (String str3 : listLIZ) {
                if (ABManager.getInstance().getBooleanValue(true, str3, 0, false) && (mapLIZIZ = C610902Js.LIZIZ(str3)) != null && mapLIZIZ.containsKey(str) && ((obj = mapLIZIZ.get(str)) == null || (obj instanceof String))) {
                    return (String) obj;
                }
            }
        }
        return (String) Origin.call();
    }

    public <T> T getValue(boolean z, String str, int i, Class cls) {
        List<String> listLIZ;
        HashMap<String, Object> mapLIZIZ;
        T t2;
        if (C611602Jz.LIZ && !C610902Js.LIZJ(str) && (listLIZ = C610902Js.LIZ(str)) != null && !listLIZ.isEmpty()) {
            for (String str2 : listLIZ) {
                if (ABManager.getInstance().getBooleanValue(true, str2, 0, false) && (mapLIZIZ = C610902Js.LIZIZ(str2)) != null && mapLIZIZ.containsKey(str) && ((t2 = (T) mapLIZIZ.get(str)) == null || t2.getClass() == cls)) {
                    return t2;
                }
            }
        }
        return (T) Origin.call();
    }

    public <T> T getValueSafely(boolean z, String str, int i, Class cls, Object obj) {
        List<String> listLIZ;
        HashMap<String, Object> mapLIZIZ;
        T t2;
        if (C611602Jz.LIZ && !C610902Js.LIZJ(str) && (listLIZ = C610902Js.LIZ(str)) != null && !listLIZ.isEmpty()) {
            for (String str2 : listLIZ) {
                if (ABManager.getInstance().getBooleanValue(true, str2, 0, false) && (mapLIZIZ = C610902Js.LIZIZ(str2)) != null && mapLIZIZ.containsKey(str) && ((t2 = (T) mapLIZIZ.get(str)) == null || t2.getClass() == cls)) {
                    return t2;
                }
            }
        }
        return (T) Origin.call();
    }
}
