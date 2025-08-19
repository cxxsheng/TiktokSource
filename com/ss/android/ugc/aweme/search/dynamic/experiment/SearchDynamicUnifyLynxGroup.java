package com.ss.android.ugc.aweme.search.dynamic.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

@ABKey("enable_search_dynamic_group_unify")
/* loaded from: classes13.dex */
public final class SearchDynamicUnifyLynxGroup {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(865));

    public static boolean LIZ(String str) {
        boolean zContains;
        if (!((Boolean) LIZ.getValue()).booleanValue()) {
            return false;
        }
        List<String> list = SearchDynamicUnifyLynxGroupSceneWhiteList.LIZ;
        if (str == null) {
            return false;
        }
        ConcurrentHashMap<String, Boolean> concurrentHashMap = SearchDynamicUnifyLynxGroupSceneWhiteList.LIZJ;
        Boolean bool = concurrentHashMap.get(str);
        if (bool != null) {
            zContains = bool.booleanValue();
        } else {
            Lazy lazy = SearchDynamicUnifyLynxGroupSceneWhiteList.LIZIZ;
            if (((List) lazy.getValue()).contains("all")) {
                zContains = true;
            } else {
                zContains = ((List) lazy.getValue()).contains(str);
            }
            concurrentHashMap.put(str, Boolean.valueOf(zContains));
        }
        if (!zContains) {
            return false;
        }
        return true;
    }
}
