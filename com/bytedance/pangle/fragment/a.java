package com.bytedance.pangle.fragment;

import androidx.collection.RenamedSimpleArrayMap;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import java.lang.reflect.Field;

/* loaded from: classes3.dex */
public final class a {
    public static Class a(String str) {
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str);
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    public static void a(Class cls) {
        try {
            if (Fragment.class.getName().contains("support")) {
                ((RenamedSimpleArrayMap) a(Fragment.class, "sClassMap").get(null)).put(cls.getName(), cls);
                return;
            }
            Field fieldA = a(Fragment.class, "sClassMap");
            if (fieldA != null) {
                ((RenamedSimpleArrayMap) fieldA.get(null)).put(cls.getName(), cls);
                return;
            }
            Class clsA = a("androidx.fragment.app.FragmentFactory");
            if (clsA == null) {
                return;
            }
            Field fieldA2 = a(clsA, "sClassMap");
            if (fieldA2 != null) {
                ((RenamedSimpleArrayMap) fieldA2.get(null)).put(cls.getName(), cls);
                return;
            }
            Field fieldA3 = a(clsA, "sClassCacheMap");
            if (fieldA3 != null) {
                RenamedSimpleArrayMap renamedSimpleArrayMap = (RenamedSimpleArrayMap) fieldA3.get(null);
                RenamedSimpleArrayMap renamedSimpleArrayMap2 = new RenamedSimpleArrayMap();
                renamedSimpleArrayMap2.put(cls.getName(), cls);
                renamedSimpleArrayMap.put(cls.getClassLoader(), renamedSimpleArrayMap2);
            }
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static Field a(Class cls, String str) throws NoSuchFieldException, SecurityException {
        try {
            Field declaredField = cls.getDeclaredField(str);
            if (declaredField != null) {
                declaredField.setAccessible(true);
            }
            return declaredField;
        } catch (NoSuchFieldException unused) {
            return null;
        }
    }
}
