package com.google.gson.internal;

import X.C1258570ikO;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lancet.GsonOptLancet;
import java.io.ObjectInputStream;
import java.io.ObjectStreamClass;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

/* loaded from: classes21.dex */
public abstract class UnsafeAllocator {
    public static UnsafeAllocator create() {
        return com_google_gson_internal_UnsafeAllocator_com_ss_android_ugc_aweme_lancet_GsonOptLancet_create();
    }

    public abstract <T> T newInstance(Class<T> cls);

    public static UnsafeAllocator com_google_gson_internal_UnsafeAllocator_com_ss_android_ugc_aweme_lancet_GsonOptLancet_create() {
        if (C1258570ikO.LIZ == 1) {
            return GsonOptLancet.createOpt();
        }
        return com_google_gson_internal_UnsafeAllocator__create$___twin___();
    }

    public static UnsafeAllocator com_google_gson_internal_UnsafeAllocator__create$___twin___() throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, IllegalArgumentException {
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("sun.misc.Unsafe");
            Field declaredField = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredField("theUnsafe");
            declaredField.setAccessible(true);
            final Object obj = declaredField.get(null);
            final Method method = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("allocateInstance", Class.class);
            return new UnsafeAllocator() { // from class: com.google.gson.internal.UnsafeAllocator.1
                @Override // com.google.gson.internal.UnsafeAllocator
                public <T> T newInstance(Class<T> cls) {
                    UnsafeAllocator.assertInstantiable(cls);
                    return (T) method.invoke(obj, cls);
                }
            };
        } catch (Exception unused) {
            try {
                try {
                    Method declaredMethod = ObjectStreamClass.class.getDeclaredMethod("getConstructorId", Class.class);
                    declaredMethod.setAccessible(true);
                    final int iIntValue = ((Integer) declaredMethod.invoke(null, Object.class)).intValue();
                    final Method declaredMethod2 = ObjectStreamClass.class.getDeclaredMethod("newInstance", Class.class, Integer.TYPE);
                    declaredMethod2.setAccessible(true);
                    return new UnsafeAllocator() { // from class: com.google.gson.internal.UnsafeAllocator.2
                        @Override // com.google.gson.internal.UnsafeAllocator
                        public <T> T newInstance(Class<T> cls) {
                            UnsafeAllocator.assertInstantiable(cls);
                            return (T) declaredMethod2.invoke(null, cls, Integer.valueOf(iIntValue));
                        }
                    };
                } catch (Exception unused2) {
                    return new UnsafeAllocator() { // from class: com.google.gson.internal.UnsafeAllocator.4
                        @Override // com.google.gson.internal.UnsafeAllocator
                        public <T> T newInstance(Class<T> cls) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("Cannot allocate ");
                            sb.append(cls);
                            throw new UnsupportedOperationException(StringBuilderCache.release(sb));
                        }
                    };
                }
            } catch (Exception unused3) {
                final Method declaredMethod3 = ObjectInputStream.class.getDeclaredMethod("newInstance", Class.class, Class.class);
                declaredMethod3.setAccessible(true);
                return new UnsafeAllocator() { // from class: com.google.gson.internal.UnsafeAllocator.3
                    @Override // com.google.gson.internal.UnsafeAllocator
                    public <T> T newInstance(Class<T> cls) {
                        UnsafeAllocator.assertInstantiable(cls);
                        return (T) declaredMethod3.invoke(null, cls, Object.class);
                    }
                };
            }
        }
    }

    public static void assertInstantiable(Class<?> cls) {
        int modifiers = cls.getModifiers();
        if (!Modifier.isInterface(modifiers)) {
            if (!Modifier.isAbstract(modifiers)) {
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Abstract class can't be instantiated! Class name: ");
            sb.append(cls.getName());
            throw new UnsupportedOperationException(StringBuilderCache.release(sb));
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Interface can't be instantiated! Interface name: ");
        sb2.append(cls.getName());
        throw new UnsupportedOperationException(StringBuilderCache.release(sb2));
    }
}
