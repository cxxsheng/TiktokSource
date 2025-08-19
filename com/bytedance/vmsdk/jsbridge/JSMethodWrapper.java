package com.bytedance.vmsdk.jsbridge;

import androidx.collection.RenamedArrayMap;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.vmsdk.jsbridge.utils.Assertions;
import com.bytedance.vmsdk.jsbridge.utils.Callback;
import com.bytedance.vmsdk.jsbridge.utils.Dynamic;
import com.bytedance.vmsdk.jsbridge.utils.ReadableArray;
import com.bytedance.vmsdk.jsbridge.utils.ReadableMap;
import com.bytedance.vmsdk.jsbridge.utils.WritableArray;
import com.bytedance.vmsdk.jsbridge.utils.WritableMap;
import java.lang.reflect.Method;

/* loaded from: classes39.dex */
public class JSMethodWrapper {
    public static RenamedArrayMap<Class, Character> class2Type;
    public boolean mArgumentsProcessed;
    public final Method mMethod;
    public final Class[] mParameterTypes;
    public String mSignature;

    public Method getMethod() {
        return this.mMethod;
    }

    public String getSignature() {
        if (!this.mArgumentsProcessed) {
            processArguments();
        }
        String str = this.mSignature;
        Assertions.assertNotNull(str);
        return str;
    }

    private void processArguments() {
        if (this.mArgumentsProcessed) {
            return;
        }
        this.mArgumentsProcessed = true;
        this.mSignature = buildSignature(this.mMethod, this.mParameterTypes);
    }

    public JSMethodWrapper(Method method) throws SecurityException {
        this.mMethod = method;
        method.setAccessible(true);
        this.mParameterTypes = method.getParameterTypes();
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
        if (cls == byte[].class) {
            return 'a';
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Got unknown return class: ");
        sb.append(cls.getSimpleName());
        throw new RuntimeException(StringBuilderCache.release(sb));
    }

    public static char paramTypeToChar(Class cls) {
        char cCommonTypeToChar = commonTypeToChar(cls);
        if (cCommonTypeToChar != 0) {
            return cCommonTypeToChar;
        }
        if (cls == Callback.class) {
            return 'X';
        }
        if (cls == Promise.class) {
            return 'P';
        }
        if (cls == ReadableMap.class) {
            return 'M';
        }
        if (cls == ReadableArray.class) {
            return 'A';
        }
        if (cls == Dynamic.class) {
            return 'Y';
        }
        if (cls == byte[].class) {
            return 'a';
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Got unknown param class: ");
        sb.append(cls.getSimpleName());
        throw new RuntimeException(StringBuilderCache.release(sb));
    }

    public static char commonTypeToChar(Class cls) {
        if (class2Type == null) {
            RenamedArrayMap<Class, Character> renamedArrayMap = new RenamedArrayMap<>();
            class2Type = renamedArrayMap;
            renamedArrayMap.put(Byte.TYPE, 'b');
            class2Type.put(Byte.class, 'B');
            class2Type.put(Short.TYPE, 's');
            class2Type.put(Short.class, 'S');
            class2Type.put(Long.TYPE, 'l');
            class2Type.put(Long.class, 'L');
            class2Type.put(Character.TYPE, 'c');
            class2Type.put(Character.class, 'C');
            class2Type.put(Boolean.TYPE, 'z');
            class2Type.put(Boolean.class, 'Z');
            class2Type.put(Integer.TYPE, 'i');
            class2Type.put(Integer.class, 'I');
            class2Type.put(Double.TYPE, 'd');
            class2Type.put(Double.class, 'D');
            class2Type.put(Float.TYPE, 'f');
            class2Type.put(Float.class, 'F');
            class2Type.put(String.class, 'T');
        }
        if (class2Type.containsKey(cls)) {
            return class2Type.get(cls).charValue();
        }
        return (char) 0;
    }

    private String buildSignature(Method method, Class[] clsArr) {
        StringBuilder sb = new StringBuilder(clsArr.length + 2);
        sb.append(returnTypeToChar(method.getReturnType()));
        sb.append('.');
        for (int i = 0; i < clsArr.length; i++) {
            Class cls = clsArr[i];
            if (cls == Promise.class) {
                boolean z = true;
                if (i != clsArr.length - 1) {
                    z = false;
                }
                Assertions.assertCondition(z, "Promise must be used as last parameter only");
            }
            sb.append(paramTypeToChar(cls));
        }
        return sb.toString();
    }
}
