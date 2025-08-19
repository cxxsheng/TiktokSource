package com.bytedance.ies.xbridge;

import X.C1506160pBj;
import Y.AObjectS124S0000000_31;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class BridgeDataConverterHolder {
    public static final Map<Class<?>, Map<Class<?>, Function2<Object, Class<?>, Object>>> LIZ;
    public static final Map<String, Map<ConverterDir, Function2<Object, Class<?>, Object>>> LIZIZ;
    public static final Map<String, Function1<Object, JSONObject>> LIZJ;

    public enum Strategy {
        REPLACE,
        IGNORE
    }

    static {
        new BridgeDataConverterHolder();
        LIZ = new LinkedHashMap();
        LIZIZ = new LinkedHashMap();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("WEB", new AObjectS124S0000000_31(1));
        LIZJ = linkedHashMap;
    }

    @JvmStatic
    public static final Function2<Object, Class<?>, Object> provideTypeConverter(Class<?> inputClass, Class<?> outputClass) {
        Intrinsics.checkNotNullParameter(inputClass, "inputClass");
        Intrinsics.checkNotNullParameter(outputClass, "outputClass");
        Map map = (Map) ((LinkedHashMap) LIZ).get(inputClass);
        if (map != null) {
            return (Function2) map.get(outputClass);
        }
        return null;
    }

    @JvmStatic
    public static final void LIZ(String platform, ConverterDir dir, Function2<Object, ? super Class<?>, ? extends Object> typeConverter) {
        Intrinsics.checkNotNullParameter(platform, "platform");
        Intrinsics.checkNotNullParameter(dir, "dir");
        Intrinsics.checkNotNullParameter(typeConverter, "typeConverter");
        Map<String, Map<ConverterDir, Function2<Object, Class<?>, Object>>> map = LIZIZ;
        Map<ConverterDir, Function2<Object, Class<?>, Object>> linkedHashMap = (Map) ((LinkedHashMap) map).get(platform);
        if (linkedHashMap == null) {
            linkedHashMap = new LinkedHashMap<>();
            map.put(platform, linkedHashMap);
        }
        linkedHashMap.put(dir, typeConverter);
    }

    public static void LIZIZ(Class inputClass, Class outputClass, Function2 typeConverter) {
        Map map;
        Strategy strategy = Strategy.IGNORE;
        Intrinsics.checkNotNullParameter(inputClass, "inputClass");
        Intrinsics.checkNotNullParameter(outputClass, "outputClass");
        Intrinsics.checkNotNullParameter(typeConverter, "typeConverter");
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        Map<Class<?>, Map<Class<?>, Function2<Object, Class<?>, Object>>> map2 = LIZ;
        LinkedHashMap linkedHashMap = (LinkedHashMap) map2;
        if (linkedHashMap.get(inputClass) == null) {
            map2.put(inputClass, new LinkedHashMap());
        }
        int i = C1506160pBj.LIZ[strategy.ordinal()];
        if (i != 1) {
            if (i == 2) {
                Map map3 = (Map) linkedHashMap.get(inputClass);
                if ((map3 != null && map3.containsKey(outputClass)) || (map = (Map) linkedHashMap.get(inputClass)) == null) {
                    return;
                }
                map.put(outputClass, typeConverter);
                return;
            }
            return;
        }
        Map map4 = (Map) linkedHashMap.get(inputClass);
        if (map4 == null) {
            return;
        }
        map4.put(outputClass, typeConverter);
    }
}
