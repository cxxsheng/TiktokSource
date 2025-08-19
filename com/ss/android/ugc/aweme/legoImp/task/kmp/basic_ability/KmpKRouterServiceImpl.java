package com.ss.android.ugc.aweme.legoImp.task.kmp.basic_ability;

import android.content.Intent;
import android.os.Bundle;
import com.bytedance.kmp.krouter.ffi.IKRouterService;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class KmpKRouterServiceImpl implements IKRouterService {
    public static volatile KmpKRouterServiceImpl LIZ;

    public static KmpKRouterServiceImpl LJJLIIJ() {
        if (LIZ == null) {
            synchronized (KmpKRouterServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new KmpKRouterServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.kmp.krouter.ffi.IKRouterService
    public final void back() {
        ActivityStack.getTopActivity().finish();
    }

    @Override // com.bytedance.kmp.krouter.ffi.IKRouterService
    public final Map<String, Long> LJJII() {
        Bundle extras;
        Set<String> setKeySet;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Intent intent = ActivityStack.getTopActivity().getIntent();
        if (intent != null && (extras = intent.getExtras()) != null && (setKeySet = extras.keySet()) != null) {
            for (String str : setKeySet) {
                Object obj = extras.get(str);
                if (obj != null) {
                    if (obj instanceof Integer) {
                        linkedHashMap.put(str, Long.valueOf(((Number) obj).intValue()));
                    }
                    if (obj instanceof Short) {
                        linkedHashMap.put(str, Long.valueOf(((Number) obj).shortValue()));
                    }
                    if (obj instanceof Long) {
                        linkedHashMap.put(str, obj);
                    }
                }
            }
        }
        return linkedHashMap;
    }

    @Override // com.bytedance.kmp.krouter.ffi.IKRouterService
    public final Map<String, String> LJJJJZ() {
        Bundle extras;
        Set<String> setKeySet;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Intent intent = ActivityStack.getTopActivity().getIntent();
        if (intent != null && (extras = intent.getExtras()) != null && (setKeySet = extras.keySet()) != null) {
            for (String str : setKeySet) {
                Object obj = extras.get(str);
                if (obj != null) {
                    if (obj instanceof String) {
                        linkedHashMap.put(str, obj);
                    }
                    if (obj instanceof Character) {
                        linkedHashMap.put(str, String.valueOf(((Character) obj).charValue()));
                    }
                }
            }
        }
        return linkedHashMap;
    }

    @Override // com.bytedance.kmp.krouter.ffi.IKRouterService
    public final void LJJJLZIJ(String url, Map<String, Long> param1, Map<String, Double> param2, Map<String, String> param3, Map<String, Boolean> param4) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(param1, "param1");
        Intrinsics.checkNotNullParameter(param2, "param2");
        Intrinsics.checkNotNullParameter(param3, "param3");
        Intrinsics.checkNotNullParameter(param4, "param4");
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(ActivityStack.getTopActivity(), url);
        for (Map.Entry<String, Long> entry : param1.entrySet()) {
            smartRouteBuildRoute.withParam(entry.getKey(), entry.getValue().longValue());
        }
        for (Map.Entry<String, Double> entry2 : param2.entrySet()) {
            smartRouteBuildRoute.withParam(entry2.getKey(), entry2.getValue().doubleValue());
        }
        for (Map.Entry<String, String> entry3 : param3.entrySet()) {
            smartRouteBuildRoute.withParam(entry3.getKey(), entry3.getValue());
        }
        for (Map.Entry<String, Boolean> entry4 : param4.entrySet()) {
            smartRouteBuildRoute.withParam(entry4.getKey(), entry4.getValue().booleanValue());
        }
        smartRouteBuildRoute.open();
    }
}
