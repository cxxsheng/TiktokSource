package com.bytedance.sdk.xbridge.cn.platform.web;

import X.C1228130hxI;
import X.C1505900pBJ;
import X.C1506130pBg;
import X.C1507870pEU;
import X.C1507960pEd;
import X.C1508270pF8;
import X.C405801bB;
import X.C785320UkZ;
import X.InterfaceC1508160pEx;
import com.GlobalProxyLancet;
import com.bytedance.sdk.xbridge.cn.protocol.entity.BaseBridgeCall;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.DefaultType;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.exception.IllegalInputParamException;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.utils.ConvertUtils;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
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
public final class WebPlatformDataProcessor implements InterfaceC1508160pEx<JSONObject, JSONObject> {
    @Override // X.InterfaceC1508160pEx
    public final Map LIZ(JSONObject jSONObject) {
        JSONObject params = jSONObject;
        Intrinsics.checkNotNullParameter(params, "params");
        return ConvertUtils.INSTANCE.jsonToMap(params);
    }

    public final int LJ(Object obj) throws IllegalInputParamException {
        if (obj instanceof Number) {
            return ((Number) obj).intValue();
        }
        if (obj == null) {
            throw new IllegalInputParamException("the key is null");
        }
        throw new IllegalInputParamException("the key is not a number");
    }

    public final Object LJIIIZ(final Class<? extends XBaseModel> cls, final JSONObject jSONObject) {
        if (cls == null || LJIIIIZZ(cls, jSONObject) == null) {
            return null;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new InvocationHandler() { // from class: X.0pEk
            @Override // java.lang.reflect.InvocationHandler
            public final Object invoke(Object obj, Method method, Object[] objArr) {
                if (Intrinsics.areEqual(method.getName(), "toJSON")) {
                    return this.a.LJFF(cls, jSONObject);
                }
                XBridgeParamField xBridgeParamField = (XBridgeParamField) method.getAnnotation(XBridgeParamField.class);
                return this.a.LIZLLL(jSONObject.opt(xBridgeParamField.keyPath()), xBridgeParamField);
            }
        });
    }

    public static Map LJI(JSONObject jSONObject, Function1 function1) {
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

    public final Object LIZLLL(Object obj, XBridgeParamField xBridgeParamField) {
        KClass orCreateKotlinClass;
        boolean z = obj instanceof JSONObject;
        KClass orCreateKotlinClass2 = null;
        Class<? extends XBaseModel> clsNestedClassType = null;
        if (z) {
            if (xBridgeParamField != null) {
                orCreateKotlinClass = Reflection.getOrCreateKotlinClass(xBridgeParamField.nestedClassType());
            } else {
                orCreateKotlinClass = null;
            }
            if (!Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(C405801bB.class))) {
                if (xBridgeParamField != null) {
                    clsNestedClassType = xBridgeParamField.nestedClassType();
                }
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type org.json.JSONObject");
                return LJIIIZ(clsNestedClassType, (JSONObject) obj);
            }
        }
        if (obj instanceof JSONArray) {
            if (xBridgeParamField != null) {
                orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(xBridgeParamField.nestedClassType());
            }
            if (!Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(C405801bB.class))) {
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type org.json.JSONArray");
                return C785320UkZ.LIZ((JSONArray) obj, new ALambdaS504S0200000_31(this, xBridgeParamField, 54));
            }
            ConvertUtils.INSTANCE.getClass();
            return ConvertUtils.LIZ((JSONArray) obj);
        }
        if (z) {
            return ConvertUtils.INSTANCE.jsonToMap((JSONObject) obj);
        }
        if (Intrinsics.areEqual(obj, JSONObject.NULL)) {
            return null;
        }
        return obj;
    }

    public final Object LJII(Method method, XBridgeParamField xBridgeParamField) {
        Class<?> returnType = method.getReturnType();
        if (Intrinsics.areEqual(returnType, Number.class)) {
            int i = C1508270pF8.LIZ[xBridgeParamField.defaultValue().type().ordinal()];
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

    @Override // X.InterfaceC1508160pEx
    /* renamed from: LJIIJ, reason: merged with bridge method [inline-methods] */
    public final Map transformPlatformDataToMap(Class clazz, JSONObject params) {
        HashMap<String, Pair<Method, XBridgeParamField>> mapLJIIIIZZ;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        C1506130pBg c1506130pBg = C1507960pEd.LIZ.get(clazz);
        if (c1506130pBg != null) {
            C1507870pEU c1507870pEULJ = WebProcessorForMap.LJ(c1506130pBg.LIZJ, params);
            if (c1507870pEULJ == null) {
                return null;
            }
            return WebProcessorForMap.LIZJ(params, new ALambdaS504S0200000_31(c1507870pEULJ, c1506130pBg, 58));
        }
        Class<? extends XBaseModel> clsLIZ = C1228130hxI.LIZ(clazz);
        if ((clsLIZ == null && (clsLIZ = C1505900pBJ.LIZJ(clazz)) == null) || (mapLJIIIIZZ = LJIIIIZZ(clsLIZ, params)) == null) {
            return null;
        }
        return LJI(params, new ALambdaS504S0200000_31((HashMap) mapLJIIIIZZ, (HashMap<String, Pair<Method, XBridgeParamField>>) this, (WebPlatformDataProcessor) 55));
    }

    public final JSONObject LJFF(Class<? extends XBaseModel> cls, JSONObject jSONObject) throws JSONException {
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
                    jSONObject.put(xBridgeParamField2.keyPath(), LJII(method2, xBridgeParamField2));
                }
                KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(xBridgeParamField2.nestedClassType());
                String strKeyPath = xBridgeParamField2.keyPath();
                if (!Intrinsics.areEqual(Reflection.getOrCreateKotlinClass(xBridgeParamField2.nestedClassType()), Reflection.getOrCreateKotlinClass(C405801bB.class)) && (objOpt2 instanceof JSONObject)) {
                    objOpt = LJFF(JvmClassMappingKt.getJavaClass(orCreateKotlinClass), (JSONObject) objOpt2);
                } else if (!Intrinsics.areEqual(Reflection.getOrCreateKotlinClass(xBridgeParamField2.nestedClassType()), Reflection.getOrCreateKotlinClass(C405801bB.class)) && (objOpt2 instanceof JSONArray)) {
                    objOpt = C785320UkZ.LIZ((JSONArray) objOpt2, new ALambdaS504S0200000_31(this, (WebPlatformDataProcessor) orCreateKotlinClass, (KClass<? extends XBaseModel>) 56));
                } else {
                    objOpt = jSONObject.opt(xBridgeParamField2.keyPath());
                }
                jSONObject2.put(strKeyPath, objOpt);
            }
            return jSONObject2;
        }
        return new JSONObject();
    }

    /* JADX WARN: Removed duplicated region for block: B:127:0x0227 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:155:0x00b8 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.HashMap<java.lang.String, kotlin.Pair<java.lang.reflect.Method, com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField>> LJIIIIZZ(java.lang.Class<? extends com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel> r13, org.json.JSONObject r14) throws org.json.JSONException, com.bytedance.sdk.xbridge.cn.registry.core.exception.IllegalInputParamException {
        /*
            Method dump skipped, instructions count: 792
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.xbridge.cn.platform.web.WebPlatformDataProcessor.LJIIIIZZ(java.lang.Class, org.json.JSONObject):java.util.HashMap");
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Object, org.json.JSONObject] */
    @Override // X.InterfaceC1508160pEx
    public final JSONObject LIZJ(Map params, Class clazz, BaseBridgeCall<JSONObject> baseBridgeCall) {
        int i;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        ?? r0 = params.get("__jsb2__data__");
        if (r0 == 0) {
            if (baseBridgeCall != null) {
                i = baseBridgeCall.LJJIIZ;
            } else {
                i = 0;
            }
            ConvertUtils.INSTANCE.getClass();
            return ConvertUtils.LIZJ(i, params);
        }
        return r0;
    }

    @Override // X.InterfaceC1508160pEx
    public final Map LIZIZ(Class clazz, Object obj, String nameSpace) throws JSONException {
        Object objOpt;
        JSONObject params = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(nameSpace, "nameSpace");
        if (Intrinsics.areEqual(nameSpace, "webcast")) {
            Iterator<String> itKeys = params.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "params.keys()");
            JSONObject jSONObject = new JSONObject();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (params.opt(next) != null && !Intrinsics.areEqual(params.opt(next).toString(), "null") && (objOpt = params.opt(next)) != null) {
                    jSONObject.put(next, objOpt);
                }
            }
            return transformPlatformDataToMap(clazz, jSONObject);
        }
        return transformPlatformDataToMap(clazz, params);
    }
}
