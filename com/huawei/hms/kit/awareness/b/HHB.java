package com.huawei.hms.kit.awareness.b;

import android.app.Activity;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.huawei.hms.kit.awareness.b.HHB;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.Map;

/* loaded from: classes3.dex */
public class HHB {
    public static Activity a() {
        Map map;
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.ActivityThread");
            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("currentActivityThread", new Class[0]), null, new Object[0]);
            final Field declaredField = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredField("mActivities");
            AccessController.doPrivileged(new PrivilegedAction() { // from class: X.0Hm1
                @Override // java.security.PrivilegedAction
                public final Object run() {
                    return HHB.c(declaredField);
                }
            });
            map = (Map) declaredField.get(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke);
        } catch (ClassNotFoundException | IllegalAccessException | IllegalArgumentException | NoSuchFieldException | NoSuchMethodException | SecurityException | InvocationTargetException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AwarenessKit service upgrade failed. ");
            sb.append(e.getMessage());
            com.huawei.hms.kit.awareness.b.a.c.d("getTopActivity", StringBuilderCache.release(sb), new Object[0]);
        }
        if (map == null) {
            return null;
        }
        for (Object obj : map.values()) {
            Class<?> cls = obj.getClass();
            final Field declaredField2 = cls.getDeclaredField("paused");
            AccessController.doPrivileged(new PrivilegedAction() { // from class: X.0Hm2
                @Override // java.security.PrivilegedAction
                public final Object run() {
                    return HHB.b(declaredField2);
                }
            });
            if (!declaredField2.getBoolean(obj)) {
                final Field declaredField3 = cls.getDeclaredField("activity");
                AccessController.doPrivileged(new PrivilegedAction() { // from class: X.0Hm3
                    @Override // java.security.PrivilegedAction
                    public final Object run() {
                        return HHB.a(declaredField3);
                    }
                });
                Object obj2 = declaredField3.get(obj);
                if (obj2 instanceof Activity) {
                    return (Activity) obj2;
                }
                return null;
            }
        }
        return null;
    }

    public static /* synthetic */ Object a(Field field) throws SecurityException {
        field.setAccessible(true);
        return null;
    }

    public static /* synthetic */ Object b(Field field) throws SecurityException {
        field.setAccessible(true);
        return null;
    }

    public static /* synthetic */ Object c(Field field) throws SecurityException {
        field.setAccessible(true);
        return null;
    }
}
