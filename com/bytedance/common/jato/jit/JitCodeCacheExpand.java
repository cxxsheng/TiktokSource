package com.bytedance.common.jato.jit;

import com.bytedance.common.jato.JatoNativeLoader;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public class JitCodeCacheExpand {
    public int testField;

    public static native void enableSmallPattern();

    public static native int getCompiledMethodsCount();

    public static native void keepAlive();

    public static native void testSmallPattern();

    public void print() {
    }

    public JitCodeCacheExpand testReturnValue() {
        return this;
    }

    public float testReturnValue2() {
        return 0.0f;
    }

    public int testReturnValue3() {
        return 1;
    }

    public boolean testReturnValue4() {
        return false;
    }

    static {
        JatoNativeLoader.loadLibrary();
    }

    public JitCodeCacheExpand() {
    }

    public int testGetter() {
        return this.testField;
    }

    public void stubMethod() {
        System.err.println("stubMethod");
    }

    public void testSetter(int i) {
        this.testField = i;
    }

    public JitCodeCacheExpand(int i) {
        this.testField = i;
    }

    public static boolean checkClassIsObject(Object obj) {
        if (obj == null) {
            return false;
        }
        try {
            if (obj instanceof Method) {
                if (((Method) obj).getDeclaringClass() != Object.class) {
                    return false;
                }
                return true;
            }
            if (!(obj instanceof Constructor) || ((Constructor) obj).getDeclaringClass() != Object.class) {
                return false;
            }
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.com.jat5.jit.JitCodeCacheExpand", "checkClassIsObject", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }

    public static boolean checkReturnTypeIsFloat(Object obj) {
        if (obj == null) {
            return false;
        }
        try {
            if (!(obj instanceof Method)) {
                return false;
            }
            Class<?> returnType = ((Method) obj).getReturnType();
            if (returnType != Float.class) {
                if (returnType != Float.TYPE) {
                    return false;
                }
            }
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.com.jat5.jit.JitCodeCacheExpand", "checkReturnTypeIsFloat", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }

    public static boolean checkSuperClassIsObject(Object obj) {
        if (obj == null) {
            return false;
        }
        try {
            if (obj instanceof Method) {
                Method method = (Method) obj;
                if (method.getDeclaringClass() == null || method.getDeclaringClass().getSuperclass() != Object.class) {
                    return false;
                }
                return true;
            }
            if (!(obj instanceof Constructor)) {
                return false;
            }
            Constructor constructor = (Constructor) obj;
            if (constructor.getDeclaringClass() == null || constructor.getDeclaringClass().getSuperclass() != Object.class) {
                return false;
            }
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.com.jat5.jit.JitCodeCacheExpand", "checkSuperClassIsObject", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }

    public static long getMethodDexFile(Object obj) {
        Class<?> declaringClass;
        if (obj == null) {
            return -1L;
        }
        try {
            if (obj instanceof Method) {
                declaringClass = ((Method) obj).getDeclaringClass();
            } else {
                if (obj instanceof Constructor) {
                    declaringClass = ((Constructor) obj).getDeclaringClass();
                }
                return -1L;
            }
            if (declaringClass != null) {
                Field declaredField = Class.class.getDeclaredField("dexCache");
                declaredField.setAccessible(true);
                Object obj2 = declaredField.get(declaringClass);
                Field declaredField2 = obj2.getClass().getDeclaredField("dexFile");
                declaredField2.setAccessible(true);
                return declaredField2.getLong(obj2);
            }
            return -1L;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.com.jat5.jit.JitCodeCacheExpand", "getMethodDexFile", "java/lang/Throwable", ProfileManager.VERSION);
            return -1L;
        }
    }
}
