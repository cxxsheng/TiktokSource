package com.bytedance.sdk.xbridge.cn.registry.core.utils;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeIntEnum;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeStringEnum;
import com.bytedance.sdk.xbridge.cn.registry.core.exception.IllegalOutputParamException;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationHandler;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public final class XBridgeResultModelArguments {
    public static final XBridgeResultModelArguments INSTANCE = new XBridgeResultModelArguments();

    public final <T extends XBaseModel> T createModel(final Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Object objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(clazz.getClassLoader(), new Class[]{clazz}, new InvocationHandler() { // from class: X.0pEc
            public final Map<String, Object> a = new LinkedHashMap();

            /* JADX WARN: Removed duplicated region for block: B:106:0x0240  */
            /* JADX WARN: Removed duplicated region for block: B:234:0x053a  */
            @Override // java.lang.reflect.InvocationHandler
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invoke(java.lang.Object r16, java.lang.reflect.Method r17, java.lang.Object[] r18) throws com.bytedance.sdk.xbridge.cn.registry.core.exception.IllegalOperationException, com.bytedance.sdk.xbridge.cn.registry.core.exception.IllegalOutputParamException, java.lang.SecurityException, com.bytedance.sdk.xbridge.cn.registry.core.exception.IllegalInputParamException {
                /*
                    Method dump skipped, instructions count: 1455
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1507950pEc.invoke(java.lang.Object, java.lang.reflect.Method, java.lang.Object[]):java.lang.Object");
            }
        });
        Intrinsics.checkNotNull(objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance, "null cannot be cast to non-null type T of com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeResultModelArguments.createModel");
        return (T) objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance;
    }

    public static boolean LIZIZ(Annotation annotation, Object obj) {
        if (annotation instanceof XBridgeStringEnum) {
            if (!ArraysKt___ArraysKt.contains(((XBridgeStringEnum) annotation).option(), obj)) {
                return true;
            }
            return false;
        }
        if (!(annotation instanceof XBridgeIntEnum)) {
            return true;
        }
        int[] iArrOption = ((XBridgeIntEnum) annotation).option();
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
        if (!ArraysKt___ArraysKt.contains(iArrOption, ((Integer) obj).intValue())) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.HashMap, java.util.LinkedHashMap] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.ArrayList] */
    public static Object LIZJ(Class cls, Class cls2, Object obj) {
        Object linkedHashMap;
        if (Intrinsics.areEqual(cls2, Object.class) && (obj instanceof IXAssignDir)) {
            return ((IXAssignDir) obj).getValue();
        }
        if ((obj instanceof Integer) || (obj instanceof String) || (obj instanceof Number) || (obj instanceof Boolean) || obj == null) {
            return obj;
        }
        if (obj instanceof List) {
            Iterable iterable = (Iterable) obj;
            linkedHashMap = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10));
            for (Object obj2 : iterable) {
                INSTANCE.getClass();
                linkedHashMap.add(LIZJ(cls, cls2, obj2));
            }
        } else if (obj instanceof Map) {
            Map map = (Map) obj;
            linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map.size()));
            for (Map.Entry entry : map.entrySet()) {
                Object key = entry.getKey();
                XBridgeResultModelArguments xBridgeResultModelArguments = INSTANCE;
                Object value = entry.getValue();
                xBridgeResultModelArguments.getClass();
                linkedHashMap.put(key, LIZJ(cls, cls2, value));
            }
        } else {
            if ((obj instanceof JSONObject) || (obj instanceof JSONArray)) {
                return obj;
            }
            XBaseModel xBaseModel = (XBaseModel) cls.cast(obj);
            if (xBaseModel != null) {
                return xBaseModel.convert();
            }
            return null;
        }
        return linkedHashMap;
    }

    public static void LIZ(boolean z, Annotation annotation, Object obj, String str) throws IllegalOutputParamException {
        if (z) {
            if (obj instanceof Collection) {
                Iterable iterable = (Iterable) obj;
                if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
                    return;
                }
                for (Object obj2 : iterable) {
                    INSTANCE.getClass();
                    if (LIZIZ(annotation, obj2)) {
                    }
                }
                return;
            }
            if (!LIZIZ(annotation, obj)) {
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(" is not valid");
            throw new IllegalOutputParamException(StringBuilderCache.release(sb));
        }
    }
}
