package com.bytedance.ies.xbridge.platform.web;

import X.C1506140pBh;
import X.C1507860pET;
import X.C1507910pEY;
import X.C1508040pEl;
import X.C600502Fs;
import X.C601002Fx;
import X.C785310UkY;
import com.GlobalProxyLancet;
import com.bytedance.ies.xbridge.annotation.DefaultType;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import com.bytedance.ies.xbridge.platform.web.WebProcessorForMap;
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

    public static Object LIZLLL(Class cls, C1507910pEY c1507910pEY) {
        if (Intrinsics.areEqual(cls, Number.class)) {
            int i = C1508040pEl.LIZ[c1507910pEY.LJI.LIZ.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        return Integer.valueOf(c1507910pEY.LJI.LIZLLL);
                    }
                    return Integer.valueOf(c1507910pEY.LJI.LIZLLL);
                }
                return Long.valueOf(c1507910pEY.LJI.LJFF);
            }
            return Double.valueOf(c1507910pEY.LJI.LIZIZ);
        }
        if (!Intrinsics.areEqual(cls, Boolean.TYPE) && !Intrinsics.areEqual(cls, Boolean.class)) {
            return c1507910pEY.LJI.LIZJ;
        }
        return Boolean.valueOf(c1507910pEY.LJI.LJ);
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x01d0 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0079 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C1507860pET LJ(X.C1507860pET r7, org.json.JSONObject r8) {
        /*
            Method dump skipped, instructions count: 684
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.xbridge.platform.web.WebProcessorForMap.LJ(X.0pET, org.json.JSONObject):X.0pET");
    }

    public static Object LJFF(final Class cls, final JSONObject jSONObject, final C1506140pBh c1506140pBh) {
        final C1507860pET c1507860pETLJ;
        if (cls == null || (c1507860pETLJ = LJ(c1506140pBh.LJ.get(cls), jSONObject)) == null) {
            return null;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new InvocationHandler() { // from class: X.0pEL
            @Override // java.lang.reflect.InvocationHandler
            public final Object invoke(Object obj, Method method, Object[] objArr) {
                String str;
                if (Intrinsics.areEqual(method.getName(), "toJSON")) {
                    return WebProcessorForMap.LIZIZ(jSONObject, c1506140pBh.LJ.get(cls), c1506140pBh);
                }
                C1507910pEY c1507910pEY = c1507860pETLJ.LIZ.get(method);
                JSONObject jSONObject2 = jSONObject;
                if (c1507910pEY != null) {
                    str = c1507910pEY.LIZIZ;
                } else {
                    str = null;
                }
                return WebProcessorForMap.LIZ(jSONObject2.opt(str), c1507910pEY, c1506140pBh);
            }
        });
    }

    public static Object LIZ(Object obj, C1507910pEY c1507910pEY, C1506140pBh c1506140pBh) {
        KClass<? extends XBaseModel> kClass;
        KClass<? extends XBaseModel> kClass2;
        boolean z = obj instanceof JSONObject;
        KClass<? extends XBaseModel> kClass3 = null;
        javaClass = null;
        Class javaClass = null;
        if (z) {
            if (c1507910pEY != null) {
                kClass = c1507910pEY.LIZJ;
            } else {
                kClass = null;
            }
            if (!Intrinsics.areEqual(kClass, Reflection.getOrCreateKotlinClass(C601002Fx.class))) {
                if (c1507910pEY != null && (kClass2 = c1507910pEY.LIZJ) != null) {
                    javaClass = JvmClassMappingKt.getJavaClass((KClass) kClass2);
                }
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type org.json.JSONObject");
                return LJFF(javaClass, (JSONObject) obj, c1506140pBh);
            }
        }
        if (obj instanceof JSONArray) {
            if (c1507910pEY != null) {
                kClass3 = c1507910pEY.LIZJ;
            }
            if (!Intrinsics.areEqual(kClass3, Reflection.getOrCreateKotlinClass(C601002Fx.class))) {
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type org.json.JSONArray");
                return C785310UkY.LIZ((JSONArray) obj, new ALambdaS504S0200000_31(c1507910pEY, c1506140pBh, 50));
            }
            return C600502Fs.LIZ((JSONArray) obj);
        }
        if (z) {
            return C600502Fs.LIZIZ((JSONObject) obj);
        }
        if (Intrinsics.areEqual(obj, JSONObject.NULL)) {
            return null;
        }
        return obj;
    }

    public static JSONObject LIZIZ(JSONObject jSONObject, C1507860pET c1507860pET, C1506140pBh c1506140pBh) throws JSONException {
        Object objOpt;
        if (c1507860pET == null) {
            return null;
        }
        HashMap<String, C1507910pEY> map = c1507860pET.LIZIZ;
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map.size()));
        Iterator<T> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Object key = entry.getKey();
            Object objOpt2 = jSONObject.opt(((C1507910pEY) entry.getValue()).LIZIZ);
            if (objOpt2 == null && ((C1507910pEY) entry.getValue()).LJI.LIZ != DefaultType.NONE) {
                jSONObject.put(((C1507910pEY) entry.getValue()).LIZIZ, LIZLLL(((C1507910pEY) entry.getValue()).LJII, (C1507910pEY) entry.getValue()));
            }
            if (!Intrinsics.areEqual(((C1507910pEY) entry.getValue()).LIZJ, Reflection.getOrCreateKotlinClass(C601002Fx.class)) && (objOpt2 instanceof JSONObject)) {
                C1507860pET c1507860pET2 = c1506140pBh.LJ.get(JvmClassMappingKt.getJavaClass((KClass) ((C1507910pEY) entry.getValue()).LIZJ));
                Intrinsics.checkNotNull(c1507860pET2);
                objOpt = LIZIZ((JSONObject) objOpt2, c1507860pET2, c1506140pBh);
            } else if (!Intrinsics.areEqual(((C1507910pEY) entry.getValue()).LIZJ, Reflection.getOrCreateKotlinClass(C601002Fx.class)) && (objOpt2 instanceof JSONArray)) {
                objOpt = C785310UkY.LIZ((JSONArray) objOpt2, new ALambdaS504S0200000_31(c1506140pBh, (C1506140pBh) entry, (Map.Entry<String, C1507910pEY>) 52));
            } else {
                objOpt = jSONObject.opt(((C1507910pEY) entry.getValue()).LIZIZ);
            }
            linkedHashMap.put(key, objOpt);
        }
        return new JSONObject(linkedHashMap);
    }
}
