package com.bytedance.ies.xbridge.platform.lynx;

import X.C1228140hxJ;
import X.C1506140pBh;
import X.C1507860pET;
import X.C1507880pEV;
import X.C1507890pEW;
import X.C1508050pEm;
import X.C1516250pS0;
import X.C1516290pS4;
import X.C1516300pS5;
import X.C601002Fx;
import Y.AObjectS747S0100000_31;
import com.GlobalProxyLancet;
import com.bytedance.ies.xbridge.BridgeDataConverterHolder;
import com.bytedance.ies.xbridge.ConverterDir;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.annotation.DefaultType;
import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.api.IPlatformDataProcessor;
import com.bytedance.ies.xbridge.exception.IllegalInputParamException;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.lynx.react.bridge.ReadableArray;
import com.lynx.react.bridge.ReadableMap;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class LynxPlatformDataProcessor implements IPlatformDataProcessor {
    @Override // com.bytedance.ies.xbridge.api.IPlatformDataProcessor
    public void registerPlatformTypeConverter() {
        AObjectS747S0100000_31 aObjectS747S0100000_31 = new AObjectS747S0100000_31(this, 0);
        AObjectS747S0100000_31 aObjectS747S0100000_312 = new AObjectS747S0100000_31(this, 1);
        BridgeDataConverterHolder.LIZ("LYNX", ConverterDir.INPUT, aObjectS747S0100000_31);
        BridgeDataConverterHolder.LIZ("LYNX", ConverterDir.OUTPUT, aObjectS747S0100000_312);
        BridgeDataConverterHolder.LIZIZ(ReadableMap.class, Map.class, aObjectS747S0100000_31);
        BridgeDataConverterHolder.LIZIZ(Map.class, ReadableMap.class, aObjectS747S0100000_312);
    }

    @Override // com.bytedance.ies.xbridge.api.IPlatformDataProcessor
    public boolean matchPlatformType(XBridgePlatformType platformType) {
        Intrinsics.checkNotNullParameter(platformType, "platformType");
        if (platformType == XBridgePlatformType.LYNX) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.ies.xbridge.api.IPlatformDataProcessor
    public XReadableMap transformJSONObjectToXReadableMap(JSONObject params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return new C1516250pS0(C1516300pS5.LIZIZ(params));
    }

    private final int getInt(Object obj) throws IllegalInputParamException {
        if (obj instanceof Number) {
            return ((Number) obj).intValue();
        }
        if (obj == null) {
            throw new IllegalInputParamException("the key is null");
        }
        throw new IllegalInputParamException("the key is not a number");
    }

    @Override // com.bytedance.ies.xbridge.api.IPlatformDataProcessor
    public Object transformMapToPlatformData(Map<String, ? extends Object> params, Class<? extends IDLXBridgeMethod> clazz) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return C1516290pS4.LIZIZ(params);
    }

    private final boolean isNestClass(Object obj, XBridgeParamField xBridgeParamField) {
        KClass orCreateKotlinClass;
        if (obj instanceof Map) {
            if (xBridgeParamField != null) {
                orCreateKotlinClass = Reflection.getOrCreateKotlinClass(xBridgeParamField.nestedClassType());
            } else {
                orCreateKotlinClass = null;
            }
            if (!Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(C601002Fx.class))) {
                return true;
            }
            return false;
        }
        return false;
    }

    private final boolean isNestListClass(Object obj, XBridgeParamField xBridgeParamField) {
        KClass orCreateKotlinClass;
        if (obj instanceof List) {
            if (xBridgeParamField != null) {
                orCreateKotlinClass = Reflection.getOrCreateKotlinClass(xBridgeParamField.nestedClassType());
            } else {
                orCreateKotlinClass = null;
            }
            if (!Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(C601002Fx.class))) {
                return true;
            }
            return false;
        }
        return false;
    }

    private final Object proxyValue(final Class<? extends XBaseModel> cls, final HashMap<String, Object> map) {
        if (cls == null || preCheck(cls, map) == null) {
            return null;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new InvocationHandler() { // from class: X.0pER
            @Override // java.lang.reflect.InvocationHandler
            public final Object invoke(Object obj, Method method, Object[] objArr) {
                if (Intrinsics.areEqual(method.getName(), "toJSON")) {
                    return new JSONObject(this.a.getMapWithDefault(cls, map));
                }
                XBridgeParamField xBridgeParamField = (XBridgeParamField) method.getAnnotation(XBridgeParamField.class);
                return this.a.convertValueWithAnnotation(map.get(xBridgeParamField.keyPath()), xBridgeParamField);
            }
        });
    }

    private final Map<String, Object> getJavaOnlyMapParams(HashMap<String, Object> map, Class<? extends XBaseParamModel> cls) throws IllegalInputParamException {
        XBridgeParamField second;
        HashMap<String, Pair<Method, XBridgeParamField>> mapPreCheck = preCheck(cls, map);
        if (mapPreCheck == null) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map.size()));
        Iterator<T> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Object key = entry.getKey();
            Pair<Method, XBridgeParamField> pair = mapPreCheck.get(entry.getKey());
            if (pair != null) {
                second = pair.getSecond();
            } else {
                second = null;
            }
            linkedHashMap.put(key, convertValueWithAnnotation(entry.getValue(), second));
        }
        return linkedHashMap;
    }

    private final Object parseStringByReturnType(Method method, XBridgeParamField xBridgeParamField) {
        Class<?> returnType = method.getReturnType();
        if (Intrinsics.areEqual(returnType, Number.class)) {
            int i = C1508050pEm.LIZ[xBridgeParamField.defaultValue().type().ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        return Integer.valueOf(xBridgeParamField.defaultValue().intValue());
                    }
                    return Integer.valueOf(xBridgeParamField.defaultValue().intValue());
                }
                return Long.valueOf(xBridgeParamField.defaultValue().longValue());
            }
            return Double.valueOf(xBridgeParamField.defaultValue().doubleValue());
        }
        if (!Intrinsics.areEqual(returnType, Boolean.TYPE) && !Intrinsics.areEqual(returnType, Boolean.class)) {
            return xBridgeParamField.defaultValue().stringValue();
        }
        return Boolean.valueOf(xBridgeParamField.defaultValue().boolValue());
    }

    public final Object convertValueWithAnnotation(Object obj, XBridgeParamField xBridgeParamField) {
        Class<? extends XBaseModel> clsNestedClassType;
        Class<? extends XBaseModel> clsNestedClassType2 = null;
        if (isNestClass(obj, xBridgeParamField)) {
            if (xBridgeParamField != null) {
                clsNestedClassType2 = xBridgeParamField.nestedClassType();
            }
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.lynx.react.bridge.ReadableMap");
            HashMap<String, Object> hashMap = ((ReadableMap) obj).toHashMap();
            Intrinsics.checkNotNullExpressionValue(hashMap, "value as ReadableMap).toHashMap()");
            return proxyValue(clsNestedClassType2, hashMap);
        }
        if (isNestListClass(obj, xBridgeParamField)) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<*>");
            List list = (List) obj;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (Object obj2 : list) {
                if (xBridgeParamField != null) {
                    clsNestedClassType = xBridgeParamField.nestedClassType();
                } else {
                    clsNestedClassType = null;
                }
                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.lynx.react.bridge.ReadableMap");
                HashMap<String, Object> hashMap2 = ((ReadableMap) obj2).toHashMap();
                Intrinsics.checkNotNullExpressionValue(hashMap2, "it as ReadableMap).toHashMap()");
                arrayList.add(proxyValue(clsNestedClassType, hashMap2));
            }
            return arrayList;
        }
        return C1516290pS4.LIZLLL(obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final HashMap<String, Pair<Method, XBridgeParamField>> preCheck(Class<? extends XBaseModel> cls, HashMap<String, Object> map) throws IllegalInputParamException {
        Method[] declaredMethods;
        if (cls != null && (declaredMethods = cls.getDeclaredMethods()) != null) {
            HashMap<String, Pair<Method, XBridgeParamField>> map2 = new HashMap<>();
            for (Method method : declaredMethods) {
                XBridgeParamField xBridgeParamField = (XBridgeParamField) method.getAnnotation(XBridgeParamField.class);
                if (xBridgeParamField != null) {
                    map2.put(xBridgeParamField.keyPath(), new Pair<>(method, xBridgeParamField));
                }
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, Pair<Method, XBridgeParamField>> entry : map2.entrySet()) {
                if (map.get(entry.getKey()) == null && entry.getValue().getSecond().defaultValue().type() != DefaultType.NONE) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                map.put(entry2.getKey(), parseStringByReturnType((Method) ((Pair) entry2.getValue()).getFirst(), (XBridgeParamField) ((Pair) entry2.getValue()).getSecond()));
            }
            checkValue(map2, map);
            return map2;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.util.HashMap] */
    public final HashMap<String, Object> getMapWithDefault(Class<? extends XBaseModel> cls, HashMap<String, Object> map) {
        Method[] declaredMethods;
        ?? arrayList;
        HashMap map2 = null;
        map2 = null;
        if (cls != null && (declaredMethods = cls.getDeclaredMethods()) != null) {
            ArrayList<Method> arrayList2 = new ArrayList();
            for (Method method : declaredMethods) {
                XBridgeParamField xBridgeParamField = (XBridgeParamField) method.getAnnotation(XBridgeParamField.class);
                if (xBridgeParamField != null && xBridgeParamField.isGetter()) {
                    arrayList2.add(method);
                }
            }
            map2 = new HashMap();
            for (Method method2 : arrayList2) {
                XBridgeParamField xBridgeParamField2 = (XBridgeParamField) method2.getAnnotation(XBridgeParamField.class);
                Object obj = map.get(xBridgeParamField2.keyPath());
                if (obj == null && xBridgeParamField2.defaultValue().type() != DefaultType.NONE) {
                    map.put(xBridgeParamField2.keyPath(), parseStringByReturnType(method2, xBridgeParamField2));
                }
                String strKeyPath = xBridgeParamField2.keyPath();
                if (!Intrinsics.areEqual(Reflection.getOrCreateKotlinClass(xBridgeParamField2.nestedClassType()), Reflection.getOrCreateKotlinClass(C601002Fx.class)) && (obj instanceof ReadableMap)) {
                    Class<? extends XBaseModel> clsNestedClassType = xBridgeParamField2.nestedClassType();
                    HashMap<String, Object> hashMap = ((ReadableMap) obj).toHashMap();
                    Intrinsics.checkNotNullExpressionValue(hashMap, "value.toHashMap()");
                    arrayList = getMapWithDefault(clsNestedClassType, hashMap);
                } else if (!Intrinsics.areEqual(Reflection.getOrCreateKotlinClass(xBridgeParamField2.nestedClassType()), Reflection.getOrCreateKotlinClass(C601002Fx.class)) && (obj instanceof ReadableArray)) {
                    ArrayList<Object> arrayList3 = ((ReadableArray) obj).toArrayList();
                    Intrinsics.checkNotNullExpressionValue(arrayList3, "value.toArrayList()");
                    arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList3, 10));
                    Iterator<Object> it = arrayList3.iterator();
                    while (it.hasNext()) {
                        Object next = it.next();
                        Class<? extends XBaseModel> clsNestedClassType2 = xBridgeParamField2.nestedClassType();
                        Intrinsics.checkNotNull(next, "null cannot be cast to non-null type com.lynx.react.bridge.ReadableMap");
                        HashMap<String, Object> hashMap2 = ((ReadableMap) next).toHashMap();
                        Intrinsics.checkNotNullExpressionValue(hashMap2, "it as ReadableMap).toHashMap()");
                        arrayList.add(getMapWithDefault(clsNestedClassType2, hashMap2));
                    }
                } else {
                    arrayList = map.get(xBridgeParamField2.keyPath());
                }
                map2.put(strKeyPath, arrayList);
            }
        }
        return map2;
    }

    @Override // com.bytedance.ies.xbridge.api.IPlatformDataProcessor
    public Map<String, Object> transformPlatformDataToMap(Object params, Class<? extends IDLXBridgeMethod> clazz) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        if (!(params instanceof ReadableMap)) {
            return null;
        }
        C1506140pBh c1506140pBh = C1507890pEW.LIZIZ.get(clazz);
        if (c1506140pBh != null) {
            HashMap<String, Object> hashMap = ((ReadableMap) params).toHashMap();
            Intrinsics.checkNotNullExpressionValue(hashMap, "params.toHashMap()");
            C1507860pET c1507860pETLJ = C1507880pEV.LJ(c1506140pBh.LIZJ, hashMap);
            if (c1507860pETLJ == null) {
                return null;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(hashMap.size()));
            Iterator<T> it = hashMap.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                linkedHashMap.put(entry.getKey(), C1507880pEV.LIZ(entry.getValue(), c1507860pETLJ.LIZIZ.get(entry.getKey()), c1506140pBh));
            }
            return linkedHashMap;
        }
        System.out.println((Object) "idl ReadableMap->Map. no cache");
        Class<? extends XBaseParamModel> clsLIZ = C1228140hxJ.LIZ(clazz);
        if (clsLIZ == null) {
            return null;
        }
        HashMap<String, Object> hashMap2 = ((ReadableMap) params).toHashMap();
        Intrinsics.checkNotNullExpressionValue(hashMap2, "params.toHashMap()");
        return getJavaOnlyMapParams(hashMap2, clsLIZ);
    }

    /* JADX WARN: Removed duplicated region for block: B:128:0x0008 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0161 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void checkValue(java.util.HashMap<java.lang.String, kotlin.Pair<java.lang.reflect.Method, com.bytedance.ies.xbridge.annotation.XBridgeParamField>> r10, java.util.HashMap<java.lang.String, java.lang.Object> r11) throws com.bytedance.ies.xbridge.exception.IllegalInputParamException {
        /*
            Method dump skipped, instructions count: 700
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.xbridge.platform.lynx.LynxPlatformDataProcessor.checkValue(java.util.HashMap, java.util.HashMap):void");
    }
}
