package com.bytedance.vmsdk.registry;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.vmsdk.jsbridge.utils.JavaOnlyArray;
import com.bytedance.vmsdk.jsbridge.utils.JavaScriptObject;
import com.bytedance.vmsdk.jsbridge.utils.WritableArray;
import com.bytedance.vmsdk.jsbridge.utils.WritableMap;
import com.bytedance.vmsdk.worker.JsWorker;
import com.bytedance.vmsdk.worker.VmSdkException;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.HashMap;

/* loaded from: classes39.dex */
public class JavaScriptRegistry {
    public HashMap<Class<? extends JavaScriptModule>, JavaScriptModule> mModuleMap = new HashMap<>();
    public HashMap<Class<? extends JavaScriptFunction>, JavaScriptFunction> mFunctionMap = new HashMap<>();

    public static class JavaScriptModuleProxy implements InvocationHandler {
        public Class<? extends JavaScriptModule> mInterfaceCls;
        public JsWorker mJsWorker;
        public String mModuleName;

        private String getName() {
            if (TextUtils.isEmpty(this.mModuleName)) {
                String strName = ((JavaScriptObject) this.mInterfaceCls.getAnnotation(JavaScriptObject.class)).name();
                if ("".equals(strName)) {
                    strName = this.mInterfaceCls.getSimpleName();
                }
                this.mModuleName = strName;
            }
            return this.mModuleName;
        }

        public JavaScriptModuleProxy(JsWorker jsWorker, Class<? extends JavaScriptModule> cls) {
            this.mJsWorker = jsWorker;
            this.mInterfaceCls = cls;
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) {
            JavaOnlyArray javaOnlyArrayOf = JavaOnlyArray.of(objArr);
            Class<?>[] exceptionTypes = method.getExceptionTypes();
            int length = exceptionTypes.length;
            for (int i = 0; i < length && VmSdkException.class != exceptionTypes[i]; i++) {
            }
            return this.mJsWorker.invokeJavaScriptModule(getName(), method.getName(), javaOnlyArrayOf, JavaScriptRegistry.returnTypeToChar(method.getReturnType()));
        }
    }

    public static char returnTypeToChar(Class cls) {
        char cCommonTypeToChar = commonTypeToChar(cls);
        if (cCommonTypeToChar != 0) {
            return cCommonTypeToChar;
        }
        if (cls == Void.TYPE) {
            return 'v';
        }
        if (cls == WritableMap.class) {
            return 'M';
        }
        if (cls == WritableArray.class) {
            return 'A';
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Got unknown return class: ");
        sb.append(cls.getSimpleName());
        throw new RuntimeException(StringBuilderCache.release(sb));
    }

    public static char commonTypeToChar(Class cls) {
        if (cls == Boolean.TYPE) {
            return 'z';
        }
        if (cls == Boolean.class) {
            return 'Z';
        }
        if (cls == Integer.TYPE) {
            return 'i';
        }
        if (cls == Integer.class) {
            return 'I';
        }
        if (cls == Short.TYPE) {
            return 's';
        }
        if (cls == Short.class) {
            return 'S';
        }
        if (cls == Double.TYPE) {
            return 'd';
        }
        if (cls == Double.class) {
            return 'D';
        }
        if (cls == Float.TYPE) {
            return 'f';
        }
        if (cls == Float.class) {
            return 'F';
        }
        if (cls == String.class) {
            return 'T';
        }
        if (cls == Byte.TYPE) {
            return 'b';
        }
        if (cls == Byte.class) {
            return 'B';
        }
        if (cls == Long.TYPE) {
            return 'l';
        }
        if (cls == Long.class) {
            return 'L';
        }
        if (cls == byte[].class) {
            return 'a';
        }
        return (char) 0;
    }

    public static class JavaScriptFunctionProxy implements InvocationHandler {
        public Class<? extends JavaScriptFunction> mInterfaceCls;
        public JsWorker mJsWorker;

        public JavaScriptFunctionProxy(JsWorker jsWorker, Class<? extends JavaScriptFunction> cls) {
            this.mJsWorker = jsWorker;
            this.mInterfaceCls = cls;
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) {
            JavaOnlyArray javaOnlyArrayOf = JavaOnlyArray.of(objArr);
            Class<?>[] exceptionTypes = method.getExceptionTypes();
            int length = exceptionTypes.length;
            boolean z = false;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                if (VmSdkException.class == exceptionTypes[i]) {
                    z = true;
                    break;
                }
                i++;
            }
            return this.mJsWorker.invokeJavaScriptFunction(method.getName(), javaOnlyArrayOf, JavaScriptRegistry.returnTypeToChar(method.getReturnType()), z);
        }
    }

    public <T extends JavaScriptFunction> T getJavaScriptFunction(JsWorker jsWorker, Class<? extends JavaScriptFunction> cls) {
        T t2 = (T) this.mFunctionMap.get(cls);
        if (t2 != null) {
            return t2;
        }
        T t3 = (T) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new JavaScriptFunctionProxy(jsWorker, cls));
        this.mFunctionMap.put(cls, t3);
        return t3;
    }

    public <T extends JavaScriptModule> T getJavaScriptModule(JsWorker jsWorker, Class<? extends JavaScriptModule> cls) {
        T t2 = (T) this.mModuleMap.get(cls);
        if (t2 != null) {
            return t2;
        }
        T t3 = (T) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new JavaScriptModuleProxy(jsWorker, cls));
        this.mModuleMap.put(cls, t3);
        return t3;
    }
}
