package com.bytedance.sdk.xbridge.cn.platform.web;

import X.C1506130pBg;
import X.C1507870pEU;
import X.C1507970pEe;
import X.C1508280pF9;
import X.C405801bB;
import X.C785320UkZ;
import com.GlobalProxyLancet;
import com.bytedance.sdk.xbridge.cn.platform.web.WebProcessorForMap;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.DefaultType;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.utils.ConvertUtils;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.MapsKt__MapsJVMKt;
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
public final class WebProcessorForMap {
    public static final /* synthetic */ int LIZ = 0;

    public static Map LIZJ(JSONObject jSONObject, Function1 function1) {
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

    public static Object LIZLLL(Class cls, C1507970pEe c1507970pEe) {
        if (Intrinsics.areEqual(cls, Number.class)) {
            int i = C1508280pF9.LIZ[c1507970pEe.LJI.LIZ.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        return Integer.valueOf(c1507970pEe.LJI.LIZLLL);
                    }
                    return Integer.valueOf(c1507970pEe.LJI.LIZLLL);
                }
                return Long.valueOf(c1507970pEe.LJI.LJFF);
            }
            return Double.valueOf(c1507970pEe.LJI.LIZIZ);
        }
        if (!Intrinsics.areEqual(cls, Boolean.TYPE) && !Intrinsics.areEqual(cls, Boolean.class)) {
            return c1507970pEe.LJI.LIZJ;
        }
        return Boolean.valueOf(c1507970pEe.LJI.LJ);
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x01d0 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0079 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C1507870pEU LJ(X.C1507870pEU r7, org.json.JSONObject r8) {
        /*
            Method dump skipped, instructions count: 684
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.xbridge.cn.platform.web.WebProcessorForMap.LJ(X.0pEU, org.json.JSONObject):X.0pEU");
    }

    public static Object LJFF(final Class cls, final JSONObject jSONObject, final C1506130pBg c1506130pBg) {
        final C1507870pEU c1507870pEULJ;
        if (cls == null || (c1507870pEULJ = LJ(c1506130pBg.LJ.get(cls), jSONObject)) == null) {
            return null;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new InvocationHandler() { // from class: X.0pEO
            @Override // java.lang.reflect.InvocationHandler
            public final Object invoke(Object obj, Method method, Object[] objArr) {
                String str;
                if (Intrinsics.areEqual(method.getName(), "toJSON")) {
                    return WebProcessorForMap.LIZIZ(jSONObject, c1506130pBg.LJ.get(cls), c1506130pBg);
                }
                C1507970pEe c1507970pEe = c1507870pEULJ.LIZ.get(method);
                JSONObject jSONObject2 = jSONObject;
                if (c1507970pEe != null) {
                    str = c1507970pEe.LIZIZ;
                } else {
                    str = null;
                }
                return WebProcessorForMap.LIZ(jSONObject2.opt(str), c1507970pEe, c1506130pBg);
            }
        });
    }

    public static Object LIZ(Object obj, C1507970pEe c1507970pEe, C1506130pBg c1506130pBg) {
        KClass<? extends XBaseModel> kClass;
        KClass<? extends XBaseModel> kClass2;
        boolean z = obj instanceof JSONObject;
        KClass<? extends XBaseModel> kClass3 = null;
        javaClass = null;
        Class javaClass = null;
        if (z) {
            if (c1507970pEe != null) {
                kClass = c1507970pEe.LIZJ;
            } else {
                kClass = null;
            }
            if (!Intrinsics.areEqual(kClass, Reflection.getOrCreateKotlinClass(C405801bB.class))) {
                if (c1507970pEe != null && (kClass2 = c1507970pEe.LIZJ) != null) {
                    javaClass = JvmClassMappingKt.getJavaClass((KClass) kClass2);
                }
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type org.json.JSONObject");
                return LJFF(javaClass, (JSONObject) obj, c1506130pBg);
            }
        }
        if (obj instanceof JSONArray) {
            if (c1507970pEe != null) {
                kClass3 = c1507970pEe.LIZJ;
            }
            if (!Intrinsics.areEqual(kClass3, Reflection.getOrCreateKotlinClass(C405801bB.class))) {
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type org.json.JSONArray");
                return C785320UkZ.LIZ((JSONArray) obj, new ALambdaS504S0200000_31(c1507970pEe, c1506130pBg, 57));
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

    public static JSONObject LIZIZ(JSONObject jSONObject, C1507870pEU c1507870pEU, C1506130pBg c1506130pBg) throws JSONException {
        Object objOpt;
        if (c1507870pEU == null) {
            return null;
        }
        HashMap<String, C1507970pEe> map = c1507870pEU.LIZIZ;
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map.size()));
        Iterator<T> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Object key = entry.getKey();
            Object objOpt2 = jSONObject.opt(((C1507970pEe) entry.getValue()).LIZIZ);
            if (objOpt2 == null && ((C1507970pEe) entry.getValue()).LJI.LIZ != DefaultType.NONE) {
                jSONObject.put(((C1507970pEe) entry.getValue()).LIZIZ, LIZLLL(((C1507970pEe) entry.getValue()).LJII, (C1507970pEe) entry.getValue()));
            }
            if (!Intrinsics.areEqual(((C1507970pEe) entry.getValue()).LIZJ, Reflection.getOrCreateKotlinClass(C405801bB.class)) && (objOpt2 instanceof JSONObject)) {
                C1507870pEU c1507870pEU2 = c1506130pBg.LJ.get(JvmClassMappingKt.getJavaClass((KClass) ((C1507970pEe) entry.getValue()).LIZJ));
                Intrinsics.checkNotNull(c1507870pEU2);
                objOpt = LIZIZ((JSONObject) objOpt2, c1507870pEU2, c1506130pBg);
            } else if (!Intrinsics.areEqual(((C1507970pEe) entry.getValue()).LIZJ, Reflection.getOrCreateKotlinClass(C405801bB.class)) && (objOpt2 instanceof JSONArray)) {
                objOpt = C785320UkZ.LIZ((JSONArray) objOpt2, new ALambdaS504S0200000_31(c1506130pBg, (C1506130pBg) entry, (Map.Entry<String, C1507970pEe>) 59));
            } else {
                objOpt = jSONObject.opt(((C1507970pEe) entry.getValue()).LIZIZ);
            }
            linkedHashMap.put(key, objOpt);
        }
        return new JSONObject(linkedHashMap);
    }
}
