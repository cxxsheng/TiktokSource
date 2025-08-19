package com.bytedance.reparo.core;

import X.C2331391G7q;
import X.C638602Uj;
import android.os.Build;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class PatchInvokeSuperHelper {
    public static final Map<String, Class> LIZ = new HashMap();

    static {
        new HashMap();
    }

    public static boolean replaceSuperClassForReflectionInvoke(String str, Class cls) {
        Class cls2;
        if (!C638602Uj.LJI() || Build.VERSION.SDK_INT >= 26 || TextUtils.isEmpty(str)) {
            return false;
        }
        Map<String, Class> map = LIZ;
        if (!((HashMap) map).containsKey(str) || (cls2 = (Class) ((HashMap) map).get(str)) == null) {
            return false;
        }
        return LIZ(cls2, cls);
    }

    public static boolean LIZ(Class cls, Class cls2) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        if (cls == null) {
            return false;
        }
        try {
            Field declaredField = cls.getClass().getDeclaredField("superClass");
            if (declaredField != null) {
                declaredField.setAccessible(true);
                try {
                    declaredField.set(cls, cls2);
                    return true;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.reparo.co.PatchInvokeSuperHelper", "replaceSuperClassForReflectionInvokeNoLock", "java/lang/Exception", ProfileManager.VERSION);
                    C2331391G7q.LIZJ("replaceSuperClassForReflectionInvoke: ".concat(cls.getName()), e);
                    return false;
                }
            }
        } catch (NoSuchFieldException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.reparo.co.PatchInvokeSuperHelper", "replaceSuperClassForReflectionInvokeNoLock", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
            C2331391G7q.LIZJ("replaceSuperClassForReflectionInvoke: ".concat(cls.getName()), e2);
        }
        return false;
    }
}
