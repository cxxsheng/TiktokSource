package com.lynx.tasm.behavior.utils;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.react.bridge.Dynamic;
import com.lynx.react.bridge.ReadableArray;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.LynxPropGroup;
import com.lynx.tasm.behavior.StylesDiffMap;
import com.lynx.tasm.behavior.shadow.ShadowNode;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes46.dex */
public class PropsSetterCache {
    public static final Map<Class, Map<String, PropSetter>> CLASS_PROPS_CACHE = new ConcurrentHashMap();
    public static final Map<String, PropSetter> EMPTY_PROPS_MAP = new HashMap();

    public static abstract class PropSetter {
        public final Integer mIndex;
        public final String mPropName;
        public final String mPropType;
        public final Method mSetter;

        public abstract Object extractProperty(StylesDiffMap stylesDiffMap);

        public String getPropName() {
            return this.mPropName;
        }

        public String getPropType() {
            return this.mPropType;
        }

        public void updateLynxUIProp(LynxBaseUI lynxBaseUI, StylesDiffMap stylesDiffMap) {
            try {
                Integer num = this.mIndex;
                if (num == null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(this.mSetter, lynxBaseUI, new Object[]{extractProperty(stylesDiffMap)});
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(this.mSetter, lynxBaseUI, new Object[]{num, extractProperty(stylesDiffMap)});
                }
            } catch (Throwable th) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Fallback setter, error while updating property '");
                sb.append(this.mPropName);
                sb.append("' in Lynx UI of type: ");
                sb.append(lynxBaseUI.getClass());
                sb.append(Constants.COLON_SEPARATOR);
                sb.append(th);
                RuntimeException runtimeException = new RuntimeException(StringBuilderCache.release(sb), th);
                runtimeException.setStackTrace(th.getStackTrace());
                throw runtimeException;
            }
        }

        public void updateShadowNodeProp(ShadowNode shadowNode, StylesDiffMap stylesDiffMap) {
            try {
                Integer num = this.mIndex;
                if (num == null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(this.mSetter, shadowNode, new Object[]{extractProperty(stylesDiffMap)});
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(this.mSetter, shadowNode, new Object[]{num, extractProperty(stylesDiffMap)});
                }
            } catch (Throwable th) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Fallback setter, error while updating property '");
                sb.append(this.mPropName);
                sb.append("' in shadow node of type: ");
                sb.append(shadowNode.getTagName());
                sb.append(Constants.COLON_SEPARATOR);
                sb.append(th);
                RuntimeException runtimeException = new RuntimeException(StringBuilderCache.release(sb), th);
                runtimeException.setStackTrace(th.getStackTrace());
                throw runtimeException;
            }
        }

        public PropSetter(LynxProp lynxProp, String str, Method method) {
            this.mPropName = lynxProp.name();
            this.mPropType = "__default_type__".equals(lynxProp.customType()) ? str : lynxProp.customType();
            this.mSetter = method;
            this.mIndex = null;
        }

        public PropSetter(LynxPropGroup lynxPropGroup, String str, Method method, int i) {
            this.mPropName = lynxPropGroup.names()[i];
            this.mPropType = "__default_type__".equals(lynxPropGroup.customType()) ? str : lynxPropGroup.customType();
            this.mSetter = method;
            this.mIndex = Integer.valueOf(i);
        }
    }

    public static void clear() {
        CLASS_PROPS_CACHE.clear();
        EMPTY_PROPS_MAP.clear();
    }

    public static class ArrayPropSetter extends PropSetter {
        @Override // com.lynx.tasm.behavior.utils.PropsSetterCache.PropSetter
        public Object extractProperty(StylesDiffMap stylesDiffMap) {
            return stylesDiffMap.getArray(this.mPropName);
        }

        public ArrayPropSetter(LynxProp lynxProp, Method method) {
            super(lynxProp, "Array", method);
        }

        public ArrayPropSetter(LynxPropGroup lynxPropGroup, Method method, int i) {
            super(lynxPropGroup, "Array", method, i);
        }
    }

    public static class DynamicPropSetter extends PropSetter {
        @Override // com.lynx.tasm.behavior.utils.PropsSetterCache.PropSetter
        public Object extractProperty(StylesDiffMap stylesDiffMap) {
            return stylesDiffMap.getDynamic(this.mPropName);
        }

        public DynamicPropSetter(LynxProp lynxProp, Method method) {
            super(lynxProp, "mixed", method);
        }

        public DynamicPropSetter(LynxPropGroup lynxPropGroup, Method method, int i) {
            super(lynxPropGroup, "mixed", method, i);
        }
    }

    public static class MapPropSetter extends PropSetter {
        @Override // com.lynx.tasm.behavior.utils.PropsSetterCache.PropSetter
        public Object extractProperty(StylesDiffMap stylesDiffMap) {
            return stylesDiffMap.getMap(this.mPropName);
        }

        public MapPropSetter(LynxProp lynxProp, Method method) {
            super(lynxProp, "Map", method);
        }
    }

    public static class StringPropSetter extends PropSetter {
        @Override // com.lynx.tasm.behavior.utils.PropsSetterCache.PropSetter
        public Object extractProperty(StylesDiffMap stylesDiffMap) {
            return stylesDiffMap.getString(this.mPropName);
        }

        public StringPropSetter(LynxProp lynxProp, Method method) {
            super(lynxProp, "String", method);
        }

        public StringPropSetter(LynxPropGroup lynxPropGroup, Method method, int i) {
            super(lynxPropGroup, "String", method, i);
        }
    }

    public static class BooleanPropSetter extends PropSetter {
        public final boolean mDefaultValue;

        @Override // com.lynx.tasm.behavior.utils.PropsSetterCache.PropSetter
        public Object extractProperty(StylesDiffMap stylesDiffMap) {
            if (stylesDiffMap.getBoolean(this.mPropName, this.mDefaultValue)) {
                return Boolean.TRUE;
            }
            return Boolean.FALSE;
        }

        public BooleanPropSetter(LynxProp lynxProp, Method method, boolean z) {
            super(lynxProp, "boolean", method);
            this.mDefaultValue = z;
        }
    }

    public static class DoublePropSetter extends PropSetter {
        public final double mDefaultValue;

        @Override // com.lynx.tasm.behavior.utils.PropsSetterCache.PropSetter
        public Object extractProperty(StylesDiffMap stylesDiffMap) {
            return Double.valueOf(stylesDiffMap.getDouble(this.mPropName, this.mDefaultValue));
        }

        public DoublePropSetter(LynxProp lynxProp, Method method, double d) {
            super(lynxProp, "number", method);
            this.mDefaultValue = d;
        }

        public DoublePropSetter(LynxPropGroup lynxPropGroup, Method method, int i, double d) {
            super(lynxPropGroup, "number", method, i);
            this.mDefaultValue = d;
        }
    }

    public static class FloatPropSetter extends PropSetter {
        public final float mDefaultValue;

        @Override // com.lynx.tasm.behavior.utils.PropsSetterCache.PropSetter
        public Object extractProperty(StylesDiffMap stylesDiffMap) {
            return Float.valueOf(stylesDiffMap.getFloat(this.mPropName, this.mDefaultValue));
        }

        public FloatPropSetter(LynxProp lynxProp, Method method, float f) {
            super(lynxProp, "number", method);
            this.mDefaultValue = f;
        }

        public FloatPropSetter(LynxPropGroup lynxPropGroup, Method method, int i, float f) {
            super(lynxPropGroup, "number", method, i);
            this.mDefaultValue = f;
        }
    }

    public static class IntPropSetter extends PropSetter {
        public final int mDefaultValue;

        @Override // com.lynx.tasm.behavior.utils.PropsSetterCache.PropSetter
        public Object extractProperty(StylesDiffMap stylesDiffMap) {
            return Integer.valueOf(stylesDiffMap.getInt(this.mPropName, this.mDefaultValue));
        }

        public IntPropSetter(LynxProp lynxProp, Method method, int i) {
            super(lynxProp, "number", method);
            this.mDefaultValue = i;
        }

        public IntPropSetter(LynxPropGroup lynxPropGroup, Method method, int i, int i2) {
            super(lynxPropGroup, "number", method, i);
            this.mDefaultValue = i2;
        }
    }

    public static class BoxedBooleanPropSetter extends PropSetter {
        @Override // com.lynx.tasm.behavior.utils.PropsSetterCache.PropSetter
        public Object extractProperty(StylesDiffMap stylesDiffMap) {
            if (!stylesDiffMap.isNull(this.mPropName)) {
                if (stylesDiffMap.getBoolean(this.mPropName, false)) {
                    return Boolean.TRUE;
                }
                return Boolean.FALSE;
            }
            return null;
        }

        public BoxedBooleanPropSetter(LynxProp lynxProp, Method method) {
            super(lynxProp, "boolean", method);
        }
    }

    public static class BoxedIntPropSetter extends PropSetter {
        @Override // com.lynx.tasm.behavior.utils.PropsSetterCache.PropSetter
        public Object extractProperty(StylesDiffMap stylesDiffMap) {
            if (!stylesDiffMap.isNull(this.mPropName)) {
                return Integer.valueOf(stylesDiffMap.getInt(this.mPropName, 0));
            }
            return null;
        }

        public BoxedIntPropSetter(LynxProp lynxProp, Method method) {
            super(lynxProp, "number", method);
        }

        public BoxedIntPropSetter(LynxPropGroup lynxPropGroup, Method method, int i) {
            super(lynxPropGroup, "number", method, i);
        }
    }

    public static Map<String, PropSetter> getNativePropSettersForLynxUIClass(Class<? extends LynxBaseUI> cls) throws SecurityException {
        Class<? super Object> superclass;
        if (cls == null) {
            return EMPTY_PROPS_MAP;
        }
        Map<Class, Map<String, PropSetter>> map = CLASS_PROPS_CACHE;
        Map<String, PropSetter> map2 = map.get(cls);
        if (map2 != null) {
            return map2;
        }
        HashMap map3 = new HashMap();
        if (cls == LynxBaseUI.class) {
            superclass = null;
        } else {
            superclass = cls.getSuperclass();
        }
        map3.putAll(getNativePropSettersForLynxUIClass(superclass));
        extractPropSettersFromLynxUIClassDefinition(cls, map3);
        map.put(cls, map3);
        return map3;
    }

    public static Map<String, PropSetter> getNativePropSettersForShadowNodeClass(Class<? extends ShadowNode> cls) throws SecurityException {
        Class<? super Object> superclass;
        if (cls == null) {
            return EMPTY_PROPS_MAP;
        }
        Map<Class, Map<String, PropSetter>> map = CLASS_PROPS_CACHE;
        Map<String, PropSetter> map2 = map.get(cls);
        if (map2 != null) {
            return map2;
        }
        HashMap map3 = new HashMap();
        if (cls == ShadowNode.class) {
            superclass = null;
        } else {
            superclass = cls.getSuperclass();
        }
        map3.putAll(getNativePropSettersForShadowNodeClass(superclass));
        extractPropSettersFromShadowNodeClassDefinition(cls, map3);
        map.put(cls, map3);
        return map3;
    }

    public static void extractPropSettersFromLynxUIClassDefinition(Class<? extends LynxBaseUI> cls, Map<String, PropSetter> map) throws SecurityException {
        for (Method method : cls.getDeclaredMethods()) {
            LynxProp lynxProp = (LynxProp) method.getAnnotation(LynxProp.class);
            if (lynxProp != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length == 1) {
                    map.put(lynxProp.name(), createPropSetter(lynxProp, method, parameterTypes[0]));
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Wrong number of args for prop setter: ");
                    sb.append(cls.getName());
                    sb.append("#");
                    sb.append(method.getName());
                    throw new RuntimeException(StringBuilderCache.release(sb));
                }
            }
            LynxPropGroup lynxPropGroup = (LynxPropGroup) method.getAnnotation(LynxPropGroup.class);
            if (lynxPropGroup != null) {
                Class<?>[] parameterTypes2 = method.getParameterTypes();
                if (parameterTypes2.length == 2) {
                    if (parameterTypes2[0] == Integer.TYPE) {
                        createPropSetters(lynxPropGroup, method, parameterTypes2[1], map);
                    } else {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("Second argument should be property index: ");
                        sb2.append(cls.getName());
                        sb2.append("#");
                        sb2.append(method.getName());
                        throw new RuntimeException(StringBuilderCache.release(sb2));
                    }
                } else {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("Wrong number of args for group prop setter: ");
                    sb3.append(cls.getName());
                    sb3.append("#");
                    sb3.append(method.getName());
                    throw new RuntimeException(StringBuilderCache.release(sb3));
                }
            }
        }
    }

    public static void extractPropSettersFromShadowNodeClassDefinition(Class<? extends ShadowNode> cls, Map<String, PropSetter> map) throws SecurityException {
        for (Method method : cls.getDeclaredMethods()) {
            LynxProp lynxProp = (LynxProp) method.getAnnotation(LynxProp.class);
            if (lynxProp != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length == 1) {
                    map.put(lynxProp.name(), createPropSetter(lynxProp, method, parameterTypes[0]));
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Wrong number of args for prop setter: ");
                    sb.append(cls.getName());
                    sb.append("#");
                    sb.append(method.getName());
                    throw new RuntimeException(StringBuilderCache.release(sb));
                }
            }
            LynxPropGroup lynxPropGroup = (LynxPropGroup) method.getAnnotation(LynxPropGroup.class);
            if (lynxPropGroup != null) {
                Class<?>[] parameterTypes2 = method.getParameterTypes();
                if (parameterTypes2.length == 2) {
                    if (parameterTypes2[0] == Integer.TYPE) {
                        createPropSetters(lynxPropGroup, method, parameterTypes2[1], map);
                    } else {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("Second argument should be property index: ");
                        sb2.append(cls.getName());
                        sb2.append("#");
                        sb2.append(method.getName());
                        throw new RuntimeException(StringBuilderCache.release(sb2));
                    }
                } else {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("Wrong number of args for group prop setter: ");
                    sb3.append(cls.getName());
                    sb3.append("#");
                    sb3.append(method.getName());
                    throw new RuntimeException(StringBuilderCache.release(sb3));
                }
            }
        }
    }

    public static PropSetter createPropSetter(LynxProp lynxProp, Method method, Class<?> cls) {
        if (cls == Dynamic.class) {
            return new DynamicPropSetter(lynxProp, method);
        }
        if (cls == Boolean.TYPE) {
            return new BooleanPropSetter(lynxProp, method, lynxProp.defaultBoolean());
        }
        if (cls == Integer.TYPE) {
            return new IntPropSetter(lynxProp, method, lynxProp.defaultInt());
        }
        if (cls == Float.TYPE) {
            return new FloatPropSetter(lynxProp, method, lynxProp.defaultFloat());
        }
        if (cls == Double.TYPE) {
            return new DoublePropSetter(lynxProp, method, lynxProp.defaultDouble());
        }
        if (cls == String.class) {
            return new StringPropSetter(lynxProp, method);
        }
        if (cls == Boolean.class) {
            return new BoxedBooleanPropSetter(lynxProp, method);
        }
        if (cls == Integer.class) {
            return new BoxedIntPropSetter(lynxProp, method);
        }
        if (cls == ReadableArray.class) {
            return new ArrayPropSetter(lynxProp, method);
        }
        if (cls == ReadableMap.class) {
            return new MapPropSetter(lynxProp, method);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Unrecognized type: ");
        sb.append(cls);
        sb.append(" for method: ");
        sb.append(method.getDeclaringClass().getName());
        sb.append("#");
        sb.append(method.getName());
        throw new RuntimeException(StringBuilderCache.release(sb));
    }

    public static void createPropSetters(LynxPropGroup lynxPropGroup, Method method, Class<?> cls, Map<String, PropSetter> map) {
        String[] strArrNames = lynxPropGroup.names();
        int i = 0;
        if (cls != Dynamic.class) {
            if (cls != Integer.TYPE) {
                if (cls != Float.TYPE) {
                    if (cls != Double.TYPE) {
                        if (cls != Integer.class) {
                            if (cls != String.class) {
                                if (cls != ReadableArray.class) {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("Unrecognized type: ");
                                    sb.append(cls);
                                    sb.append(" for method: ");
                                    sb.append(method.getDeclaringClass().getName());
                                    sb.append("#");
                                    sb.append(method.getName());
                                    throw new RuntimeException(StringBuilderCache.release(sb));
                                }
                                while (i < strArrNames.length) {
                                    map.put(strArrNames[i], new ArrayPropSetter(lynxPropGroup, method, i));
                                    i++;
                                }
                                return;
                            }
                            while (i < strArrNames.length) {
                                map.put(strArrNames[i], new StringPropSetter(lynxPropGroup, method, i));
                                i++;
                            }
                            return;
                        }
                        while (i < strArrNames.length) {
                            map.put(strArrNames[i], new BoxedIntPropSetter(lynxPropGroup, method, i));
                            i++;
                        }
                        return;
                    }
                    while (i < strArrNames.length) {
                        map.put(strArrNames[i], new DoublePropSetter(lynxPropGroup, method, i, lynxPropGroup.defaultDouble()));
                        i++;
                    }
                    return;
                }
                while (i < strArrNames.length) {
                    map.put(strArrNames[i], new FloatPropSetter(lynxPropGroup, method, i, lynxPropGroup.defaultFloat()));
                    i++;
                }
                return;
            }
            while (i < strArrNames.length) {
                map.put(strArrNames[i], new IntPropSetter(lynxPropGroup, method, i, lynxPropGroup.defaultInt()));
                i++;
            }
            return;
        }
        while (i < strArrNames.length) {
            map.put(strArrNames[i], new DynamicPropSetter(lynxPropGroup, method, i));
            i++;
        }
    }
}
