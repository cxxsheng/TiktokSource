package com.bytedance.ies.xbridge.platform.web;

import X.C1228140hxJ;
import X.C1506140pBh;
import X.C1507420pDl;
import X.C1507860pET;
import X.C1507890pEW;
import X.C1508060pEn;
import X.C600502Fs;
import X.C601002Fx;
import X.C785310UkY;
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
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS504S0200000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class WebPlatformDataProcessor implements IPlatformDataProcessor {
    @Override // com.bytedance.ies.xbridge.api.IPlatformDataProcessor
    public void registerPlatformTypeConverter() {
        AObjectS747S0100000_31 aObjectS747S0100000_31 = new AObjectS747S0100000_31(this, 2);
        AObjectS747S0100000_31 aObjectS747S0100000_312 = new AObjectS747S0100000_31(this, 3);
        BridgeDataConverterHolder.LIZ("WEB", ConverterDir.INPUT, aObjectS747S0100000_31);
        BridgeDataConverterHolder.LIZ("WEB", ConverterDir.OUTPUT, aObjectS747S0100000_312);
        BridgeDataConverterHolder.LIZIZ(JSONObject.class, Map.class, aObjectS747S0100000_31);
        BridgeDataConverterHolder.LIZIZ(Map.class, JSONObject.class, aObjectS747S0100000_312);
    }

    @Override // com.bytedance.ies.xbridge.api.IPlatformDataProcessor
    public boolean matchPlatformType(XBridgePlatformType platformType) {
        Intrinsics.checkNotNullParameter(platformType, "platformType");
        if (platformType == XBridgePlatformType.WEB) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.ies.xbridge.api.IPlatformDataProcessor
    public XReadableMap transformJSONObjectToXReadableMap(JSONObject params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return new C1507420pDl(params);
    }

    public final int getInt(Object obj) throws IllegalInputParamException {
        if (obj instanceof Number) {
            return ((Number) obj).intValue();
        }
        if (obj == null) {
            throw new IllegalInputParamException("the key is null");
        }
        throw new IllegalInputParamException("the key is not a number");
    }

    private final Map<String, Object> getJsonObjectParams(JSONObject jSONObject, Class<? extends XBaseParamModel> cls) throws JSONException, IllegalInputParamException {
        HashMap<String, Pair<Method, XBridgeParamField>> mapPreCheck = preCheck(cls, jSONObject);
        if (mapPreCheck == null) {
            return null;
        }
        return mapValues(jSONObject, new ALambdaS504S0200000_31((HashMap) mapPreCheck, (HashMap<String, Pair<Method, XBridgeParamField>>) this, (WebPlatformDataProcessor) 48));
    }

    private final boolean isNestClass(Object obj, XBridgeParamField xBridgeParamField) {
        KClass orCreateKotlinClass;
        if (obj instanceof JSONObject) {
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
        if (obj instanceof JSONArray) {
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

    public final Object proxyValue(final Class<? extends XBaseModel> cls, final JSONObject jSONObject) {
        if (cls == null || preCheck(cls, jSONObject) == null) {
            return null;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new InvocationHandler() { // from class: X.0pES
            @Override // java.lang.reflect.InvocationHandler
            public final Object invoke(Object obj, Method method, Object[] objArr) {
                if (Intrinsics.areEqual(method.getName(), "toJSON")) {
                    return this.a.getMapWithDefault(cls, jSONObject);
                }
                XBridgeParamField xBridgeParamField = (XBridgeParamField) method.getAnnotation(XBridgeParamField.class);
                return this.a.convertValueWithAnnotation(jSONObject.opt(xBridgeParamField.keyPath()), xBridgeParamField);
            }
        });
    }

    @Override // com.bytedance.ies.xbridge.api.IPlatformDataProcessor
    public Object transformMapToPlatformData(Map<String, ? extends Object> params, Class<? extends IDLXBridgeMethod> clazz) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Utils.INSTANCE.getClass();
        return Utils.LIZLLL(params);
    }

    private final <R> Map<String, R> mapValues(JSONObject jSONObject, Function1<? super Pair<String, ? extends Object>, ? extends R> function1) {
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "this.keys()");
        while (itKeys.hasNext()) {
            String it = itKeys.next();
            Intrinsics.checkNotNullExpressionValue(it, "it");
            map.put(it, function1.invoke(new Pair(it, jSONObject.opt(it))));
        }
        return map;
    }

    private final void initDefaultValue(Map<String, Object> map, List<Method> list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((XBridgeParamField) ((Method) obj).getAnnotation(XBridgeParamField.class)).defaultValue().type() != DefaultType.NONE) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Method method = (Method) it.next();
            XBridgeParamField xBridgeParamField = (XBridgeParamField) method.getAnnotation(XBridgeParamField.class);
            map.put(xBridgeParamField.keyPath(), parseStringByReturnType(method, xBridgeParamField));
        }
    }

    private final Object parseStringByReturnType(Method method, XBridgeParamField xBridgeParamField) {
        Class<?> returnType = method.getReturnType();
        if (Intrinsics.areEqual(returnType, Number.class)) {
            int i = C1508060pEn.LIZ[xBridgeParamField.defaultValue().type().ordinal()];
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
        Class<? extends XBaseModel> clsNestedClassType = null;
        if (isNestClass(obj, xBridgeParamField)) {
            if (xBridgeParamField != null) {
                clsNestedClassType = xBridgeParamField.nestedClassType();
            }
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type org.json.JSONObject");
            return proxyValue(clsNestedClassType, (JSONObject) obj);
        }
        if (isNestListClass(obj, xBridgeParamField)) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type org.json.JSONArray");
            return C785310UkY.LIZ((JSONArray) obj, new ALambdaS504S0200000_31(this, xBridgeParamField, 47));
        }
        if (obj instanceof JSONArray) {
            return C600502Fs.LIZ((JSONArray) obj);
        }
        if (obj instanceof JSONObject) {
            return C600502Fs.LIZIZ((JSONObject) obj);
        }
        if (Intrinsics.areEqual(obj, JSONObject.NULL)) {
            return null;
        }
        return obj;
    }

    @Override // com.bytedance.ies.xbridge.api.IPlatformDataProcessor
    public Map<String, Object> transformPlatformDataToMap(Object params, Class<? extends IDLXBridgeMethod> clazz) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        if (!(params instanceof JSONObject)) {
            return null;
        }
        C1506140pBh c1506140pBh = C1507890pEW.LIZIZ.get(clazz);
        if (c1506140pBh != null) {
            JSONObject params2 = (JSONObject) params;
            Intrinsics.checkNotNullParameter(params2, "params");
            C1507860pET c1507860pETLJ = WebProcessorForMap.LJ(c1506140pBh.LIZJ, params2);
            if (c1507860pETLJ == null) {
                return null;
            }
            return WebProcessorForMap.LIZJ(params2, new ALambdaS504S0200000_31(c1507860pETLJ, c1506140pBh, 51));
        }
        Class<? extends XBaseParamModel> clsLIZ = C1228140hxJ.LIZ(clazz);
        if (clsLIZ == null) {
            return null;
        }
        return getJsonObjectParams((JSONObject) params, clsLIZ);
    }

    private final JSONObject getJsonWithDefault(Class<? extends XBaseModel> cls, JSONObject jSONObject) throws JSONException {
        Method[] declaredMethods;
        Object objOpt;
        JSONObject jSONObject2 = null;
        if (cls != null && (declaredMethods = cls.getDeclaredMethods()) != null) {
            ArrayList<Method> arrayList = new ArrayList();
            for (Method method : declaredMethods) {
                XBridgeParamField xBridgeParamField = (XBridgeParamField) method.getAnnotation(XBridgeParamField.class);
                if (xBridgeParamField != null && xBridgeParamField.isGetter()) {
                    arrayList.add(method);
                }
            }
            jSONObject2 = new JSONObject();
            for (Method method2 : arrayList) {
                XBridgeParamField xBridgeParamField2 = (XBridgeParamField) method2.getAnnotation(XBridgeParamField.class);
                Object objOpt2 = jSONObject.opt(xBridgeParamField2.keyPath());
                if (objOpt2 == null && xBridgeParamField2.defaultValue().type() != DefaultType.NONE) {
                    jSONObject.put(xBridgeParamField2.keyPath(), parseStringByReturnType(method2, xBridgeParamField2));
                }
                String strKeyPath = xBridgeParamField2.keyPath();
                if (!Intrinsics.areEqual(Reflection.getOrCreateKotlinClass(xBridgeParamField2.nestedClassType()), Reflection.getOrCreateKotlinClass(C601002Fx.class)) && objOpt2 != null) {
                    objOpt = getJsonWithDefault(xBridgeParamField2.nestedClassType(), (JSONObject) objOpt2);
                } else {
                    objOpt = jSONObject.opt(xBridgeParamField2.keyPath());
                }
                jSONObject2.put(strKeyPath, objOpt);
            }
        }
        return jSONObject2;
    }

    private final HashMap<String, Pair<Method, XBridgeParamField>> preCheck(Class<? extends XBaseModel> cls, JSONObject jSONObject) throws JSONException, IllegalInputParamException {
        Method[] declaredMethods;
        if (cls != null && (declaredMethods = cls.getDeclaredMethods()) != null) {
            HashMap<String, Pair<Method, XBridgeParamField>> map = new HashMap<>();
            for (Method method : declaredMethods) {
                XBridgeParamField xBridgeParamField = (XBridgeParamField) method.getAnnotation(XBridgeParamField.class);
                if (xBridgeParamField != null) {
                    map.put(xBridgeParamField.keyPath(), new Pair<>(method, xBridgeParamField));
                }
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, Pair<Method, XBridgeParamField>> entry : map.entrySet()) {
                if (!jSONObject.has(entry.getKey()) && entry.getValue().getSecond().defaultValue().type() != DefaultType.NONE) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                jSONObject.put((String) entry2.getKey(), parseStringByReturnType((Method) ((Pair) entry2.getValue()).getFirst(), (XBridgeParamField) ((Pair) entry2.getValue()).getSecond()));
            }
            checkValue(map, jSONObject);
            return map;
        }
        return null;
    }

    public final JSONObject getMapWithDefault(Class<? extends XBaseModel> cls, JSONObject jSONObject) throws JSONException {
        Method[] declaredMethods;
        Object objOpt;
        if (cls != null && (declaredMethods = cls.getDeclaredMethods()) != null) {
            ArrayList<Method> arrayList = new ArrayList();
            for (Method method : declaredMethods) {
                XBridgeParamField xBridgeParamField = (XBridgeParamField) method.getAnnotation(XBridgeParamField.class);
                if (xBridgeParamField != null && xBridgeParamField.isGetter()) {
                    arrayList.add(method);
                }
            }
            JSONObject jSONObject2 = new JSONObject();
            for (Method method2 : arrayList) {
                XBridgeParamField xBridgeParamField2 = (XBridgeParamField) method2.getAnnotation(XBridgeParamField.class);
                Object objOpt2 = jSONObject.opt(xBridgeParamField2.keyPath());
                if (objOpt2 == null && xBridgeParamField2.defaultValue().type() != DefaultType.NONE) {
                    jSONObject.put(xBridgeParamField2.keyPath(), parseStringByReturnType(method2, xBridgeParamField2));
                }
                KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(xBridgeParamField2.nestedClassType());
                String strKeyPath = xBridgeParamField2.keyPath();
                if (!Intrinsics.areEqual(Reflection.getOrCreateKotlinClass(xBridgeParamField2.nestedClassType()), Reflection.getOrCreateKotlinClass(C601002Fx.class)) && (objOpt2 instanceof JSONObject)) {
                    objOpt = getMapWithDefault(JvmClassMappingKt.getJavaClass(orCreateKotlinClass), (JSONObject) objOpt2);
                } else if (!Intrinsics.areEqual(Reflection.getOrCreateKotlinClass(xBridgeParamField2.nestedClassType()), Reflection.getOrCreateKotlinClass(C601002Fx.class)) && (objOpt2 instanceof JSONArray)) {
                    objOpt = C785310UkY.LIZ((JSONArray) objOpt2, new ALambdaS504S0200000_31(this, (WebPlatformDataProcessor) orCreateKotlinClass, (KClass<? extends XBaseModel>) 49));
                } else {
                    objOpt = jSONObject.opt(xBridgeParamField2.keyPath());
                }
                jSONObject2.put(strKeyPath, objOpt);
            }
            return jSONObject2;
        }
        return new JSONObject();
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x0008 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0177 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void checkValue(java.util.HashMap<java.lang.String, kotlin.Pair<java.lang.reflect.Method, com.bytedance.ies.xbridge.annotation.XBridgeParamField>> r13, org.json.JSONObject r14) throws com.bytedance.ies.xbridge.exception.IllegalInputParamException {
        /*
            Method dump skipped, instructions count: 615
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.xbridge.platform.web.WebPlatformDataProcessor.checkValue(java.util.HashMap, org.json.JSONObject):void");
    }
}
