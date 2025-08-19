package com.bytedance.dataplatform.config;

import com.bytedance.dataplatform.ExperimentManager;
import java.lang.reflect.Type;

/* loaded from: classes35.dex */
public final class ExperimentEntityUtiilKt {
    public static boolean isCollecting = false;
    public static Object lastDefault = null;
    public static String lastKey = "";
    public static Type lastType = Object.class;
    public static final Object lockObject = new Object();

    public static final Object getLastDefault() {
        return lastDefault;
    }

    public static final String getLastKey() {
        return lastKey;
    }

    public static final Type getLastType() {
        return lastType;
    }

    public static final Object getLockObject() {
        return lockObject;
    }

    public static final boolean isCollecting() {
        return isCollecting;
    }

    public static final void setCollecting(boolean z) {
        isCollecting = z;
    }

    public static final void setLastDefault(Object obj) {
        lastDefault = obj;
    }

    public static final void setLastKey(String str) {
        lastKey = str;
    }

    public static final void setLastType(Type type) {
        lastType = type;
    }

    public static final <T> T setting(String str, Type type, T t2, boolean z) {
        Object objValueOf;
        if (isCollecting) {
            if (ExperimentManager.LJIIIIZZ) {
                objValueOf = lockObject;
            } else {
                objValueOf = Boolean.valueOf(isCollecting);
            }
            synchronized (objValueOf) {
                if (isCollecting) {
                    lastKey = str;
                    lastType = type;
                    lastDefault = t2;
                }
            }
        }
        return (T) ExperimentManager.getExperimentValue(str, type, t2, true, z, true, false, null);
    }
}
