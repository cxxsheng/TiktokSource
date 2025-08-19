package com.lynx.jsbridge.jsi;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.base.LLog;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes46.dex */
public class LynxJSIObjectHub {
    public static volatile LynxJSIObjectHub LIZIZ;
    public final ConcurrentHashMap<String, ILynxJSIObjectDescriptor> LIZ = new ConcurrentHashMap<>();

    public enum JObjectType {
        UNKNOWN_TYPE,
        LYNX_JSI_OBJECT_TYPE,
        STRING_TYPE,
        OBJECT_ARRAY_TYPE,
        BOOLEAN_ARRAY_TYPE,
        INT_ARRAY_TYPE,
        LONG_ARRAY_TYPE,
        FLOAT_ARRAY_TYPE,
        DOUBLE_ARRAY_TYPE,
        LIST_TYPE,
        BOOLEAN_WRAPPER_TYPE,
        INT_WRAPPER_TYPE,
        LONG_WRAPPER_TYPE,
        FLOAT_WRAPPER_TYPE,
        DOUBLE_WRAPPER_TYPE
    }

    public static ILynxJSIObjectDescriptor getJSIObjectDescriptor(ILynxJSIObject iLynxJSIObject) {
        if (LIZIZ == null) {
            synchronized (LynxJSIObjectHub.class) {
                if (LIZIZ == null) {
                    LIZIZ = new LynxJSIObjectHub();
                }
            }
        }
        LynxJSIObjectHub lynxJSIObjectHub = LIZIZ;
        String name = iLynxJSIObject.getClass().getName();
        ILynxJSIObjectDescriptor iLynxJSIObjectDescriptor = lynxJSIObjectHub.LIZ.get(name);
        if (iLynxJSIObjectDescriptor == null) {
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(name);
                sb.append("$$Descriptor");
                ILynxJSIObjectDescriptor iLynxJSIObjectDescriptor2 = (ILynxJSIObjectDescriptor) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(StringBuilderCache.release(sb)).newInstance();
                if (iLynxJSIObjectDescriptor2 != null) {
                    lynxJSIObjectHub.LIZ.put(name, iLynxJSIObjectDescriptor2);
                    return iLynxJSIObjectDescriptor2;
                }
                return iLynxJSIObjectDescriptor2;
            } catch (Exception e) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("getJSIObjectDescriptor failed, error: ");
                sb2.append(e);
                sb2.append(", className: ");
                sb2.append(name);
                LLog.e("LynxJSIObjectHub", StringBuilderCache.release(sb2));
                return null;
            }
        }
        return iLynxJSIObjectDescriptor;
    }

    public static int getJSIObjectFieldType(Object obj) {
        if (obj == null) {
            return JObjectType.UNKNOWN_TYPE.ordinal();
        }
        if (obj instanceof ILynxJSIObject) {
            return JObjectType.LYNX_JSI_OBJECT_TYPE.ordinal();
        }
        if (obj instanceof String) {
            return JObjectType.STRING_TYPE.ordinal();
        }
        if (obj instanceof boolean[]) {
            return JObjectType.BOOLEAN_ARRAY_TYPE.ordinal();
        }
        if (obj instanceof int[]) {
            return JObjectType.INT_ARRAY_TYPE.ordinal();
        }
        if (obj instanceof long[]) {
            return JObjectType.LONG_ARRAY_TYPE.ordinal();
        }
        if (obj instanceof float[]) {
            return JObjectType.FLOAT_ARRAY_TYPE.ordinal();
        }
        if (obj instanceof double[]) {
            return JObjectType.DOUBLE_ARRAY_TYPE.ordinal();
        }
        if (obj.getClass().isArray()) {
            return JObjectType.OBJECT_ARRAY_TYPE.ordinal();
        }
        if (obj instanceof List) {
            return JObjectType.LIST_TYPE.ordinal();
        }
        if (obj instanceof Boolean) {
            return JObjectType.BOOLEAN_WRAPPER_TYPE.ordinal();
        }
        if (obj instanceof Integer) {
            return JObjectType.INT_WRAPPER_TYPE.ordinal();
        }
        if (obj instanceof Long) {
            return JObjectType.LONG_WRAPPER_TYPE.ordinal();
        }
        if (obj instanceof Float) {
            return JObjectType.FLOAT_WRAPPER_TYPE.ordinal();
        }
        if (obj instanceof Double) {
            return JObjectType.DOUBLE_WRAPPER_TYPE.ordinal();
        }
        return JObjectType.UNKNOWN_TYPE.ordinal();
    }
}
