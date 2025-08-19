package com.ss.android.ugc.aweme.search;

import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SearchMaskMobParams {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(459));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(461));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(460));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(458));

    public static Map LIZ() {
        return (Map) LIZ.getValue();
    }

    public static Map LIZIZ() {
        return (Map) LIZJ.getValue();
    }

    @JvmStatic
    public static final boolean LJFF(String str) {
        return Intrinsics.areEqual(str, "new");
    }

    @JvmStatic
    public static final void LJII(String str, String str2) {
        if (str == null || str2 == null) {
            return;
        }
        ((Map) LIZLLL.getValue()).put(str, str2);
    }

    @JvmStatic
    public static final String LIZJ(String str, String maskType) {
        Map map;
        Object obj;
        String jSONString;
        Intrinsics.checkNotNullParameter(maskType, "maskType");
        if (str == null || str.length() == 0 || (map = (Map) LIZ().get(str)) == null || (obj = map.get(maskType)) == null || (jSONString = FormatExtensionKtKt.toJSONString(obj)) == null) {
            return "";
        }
        return jSONString;
    }

    @JvmStatic
    public static final String LIZLLL(String str, String maskType) {
        Map map;
        Object obj;
        String jSONString;
        Intrinsics.checkNotNullParameter(maskType, "maskType");
        if (str == null || str.length() == 0 || (map = (Map) LIZIZ().get(str)) == null || (obj = map.get(maskType)) == null || (jSONString = FormatExtensionKtKt.toJSONString(obj)) == null) {
            return "";
        }
        return jSONString;
    }

    @JvmStatic
    public static final Set<String> LJ(String str, String maskType) {
        Map map;
        Intrinsics.checkNotNullParameter(maskType, "maskType");
        if (str != null && str.length() != 0 && (map = (Map) LIZ().get(str)) != null) {
            return (Set) map.get(maskType);
        }
        return null;
    }

    @JvmStatic
    public static final void LJI(String str, String maskType) {
        Intrinsics.checkNotNullParameter(maskType, "maskType");
        if (str == null) {
            return;
        }
        Map map = (Map) LIZ().get(str);
        if (map != null) {
            map.remove(maskType);
        }
        Map allParams = LIZ();
        Intrinsics.checkNotNullParameter(allParams, "allParams");
    }

    @JvmStatic
    public static final void LJIIJ(Pair params, String str) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (Intrinsics.areEqual("masked_related_search", "masked_related_search")) {
            Map allParams = (Map) LIZIZ.getValue();
            if (str != null) {
                List list = (List) allParams.get(str);
                if (list == null) {
                    allParams.put(str, new ArrayList());
                    List list2 = (List) allParams.get(str);
                    if (list2 != null) {
                        list2.add(params);
                    }
                } else {
                    int size = list.size();
                    int i = 0;
                    while (true) {
                        if (i < size) {
                            if (Intrinsics.areEqual(((Pair) list.get(i)).getFirst(), params.getFirst())) {
                                list.set(i, params);
                                break;
                            }
                            i++;
                        } else {
                            list.add(params);
                            if (list.size() > 2) {
                                CollectionsKt__MutableCollectionsKt.removeFirst(list);
                            }
                        }
                    }
                }
            }
            Intrinsics.checkNotNullParameter(allParams, "allParams");
        }
    }

    @JvmStatic
    public static final void LJIIIIZZ(String str, Map<String, Set<String>> params, boolean z) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (str != null) {
            Map map = (Map) LIZ().get(str);
            if (map != null && !map.isEmpty()) {
                for (Object obj : params.keySet()) {
                    Set<String> set = params.get(obj);
                    if (set != null) {
                        if (map.get(obj) != null && !z) {
                            Set set2 = (Set) map.get(obj);
                            if (set2 != null) {
                                set2.addAll(set);
                            }
                        } else {
                            map.put(obj, set);
                        }
                    }
                }
            } else {
                LIZ().put(str, params);
            }
        }
        Map allParams = LIZ();
        Intrinsics.checkNotNullParameter(allParams, "allParams");
    }

    @JvmStatic
    public static final void LJIIIZ(String str, Map<String, Set<String>> params, boolean z) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (str != null) {
            Map map = (Map) LIZIZ().get(str);
            if (map != null && !map.isEmpty()) {
                LinkedHashMap linkedHashMap = (LinkedHashMap) params;
                for (Object obj : linkedHashMap.keySet()) {
                    Set set = (Set) linkedHashMap.get(obj);
                    if (set != null) {
                        if (map.get(obj) != null && !z) {
                            Set set2 = (Set) map.get(obj);
                            if (set2 != null) {
                                set2.addAll(set);
                            }
                        } else {
                            map.put(obj, set);
                        }
                    }
                }
                return;
            }
            LIZIZ().put(str, params);
        }
    }
}
