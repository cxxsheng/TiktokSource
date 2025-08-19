package com.ss.android.ugc.aweme.discover.mob;

import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.search.abtest.settings.SearchMaskMobConfig;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class SearchMaskVmParams {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(267));

    public final LinkedHashMap<String, Map<String, Set<String>>> LIZIZ() {
        return (LinkedHashMap) this.LIZ.getValue();
    }

    public final void LIZ(String str, Map<String, Set<String>> params) {
        Map.Entry entryLIZJ;
        Intrinsics.checkNotNullParameter(params, "params");
        if (str != null) {
            Map map = LIZIZ().get(str);
            if (map != null && !map.isEmpty()) {
                LinkedHashMap linkedHashMap = (LinkedHashMap) params;
                for (Object obj : linkedHashMap.keySet()) {
                    Set set = (Set) linkedHashMap.get(obj);
                    if (set != null) {
                        if (map.get(obj) == null) {
                            map.put(obj, set);
                        } else {
                            Set set2 = (Set) map.get(obj);
                            if (set2 != null) {
                                set2.addAll(set);
                            }
                        }
                    }
                }
            } else {
                LIZIZ().put(str, params);
            }
        }
        if (LIZIZ().size() > SearchMaskMobConfig.LJFF().LJ() && (entryLIZJ = IMExtKt.LIZJ(LIZIZ())) != null) {
            LIZIZ().remove(entryLIZJ.getKey());
        }
    }

    public final String LIZJ(String str, String maskType) {
        boolean z;
        Set<String> set;
        Intrinsics.checkNotNullParameter(maskType, "maskType");
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return "";
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Map.Entry<String, Map<String, Set<String>>> entry : LIZIZ().entrySet()) {
            String key = entry.getKey();
            Map<String, Set<String>> value = entry.getValue();
            if (!Intrinsics.areEqual(key, str) && (set = value.get(maskType)) != null) {
                linkedHashSet.addAll(set);
            }
        }
        if (linkedHashSet.isEmpty()) {
            return "";
        }
        return FormatExtensionKtKt.toJSONString(linkedHashSet);
    }
}
