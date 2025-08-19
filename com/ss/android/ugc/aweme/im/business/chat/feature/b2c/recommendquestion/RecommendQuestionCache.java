package com.ss.android.ugc.aweme.im.business.chat.feature.b2c.recommendquestion;

import X.InterfaceC1854590yFi;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.im.business.chat.feature.b2c.recommendquestion.RecommendQuestionCache;
import com.ss.android.ugc.aweme.im.service.model.RecommendQuestion;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS85S1000000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class RecommendQuestionCache {
    public static final ConcurrentHashMap<String, String> LIZ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, Boolean> LIZIZ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, ArrayList<Function1<String, Unit>>> LIZJ = new ConcurrentHashMap<>();

    public static String LIZIZ(RecommendQuestion recommendQuestion) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(recommendQuestion.getProductId());
        sb.append('_');
        sb.append(recommendQuestion.getType());
        return StringBuilderCache.release(sb);
    }

    public static void LIZ(String str, Function1 function1) {
        if (function1 != null) {
            ConcurrentHashMap<String, ArrayList<Function1<String, Unit>>> concurrentHashMap = LIZJ;
            ArrayList<Function1<String, Unit>> arrayList = concurrentHashMap.get(str);
            if (arrayList == null || arrayList.isEmpty()) {
                concurrentHashMap.put(str, new ArrayList<>());
            }
            ArrayList<Function1<String, Unit>> arrayList2 = concurrentHashMap.get(str);
            if (arrayList2 != null) {
                arrayList2.add(function1);
            }
        }
    }

    public static void LIZJ(String str, String str2) {
        ArrayList<Function1<String, Unit>> arrayList = LIZJ.get(str);
        if (arrayList != null) {
            Iterator<Function1<String, Unit>> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().invoke(str2);
            }
        }
        ArrayList<Function1<String, Unit>> arrayList2 = LIZJ.get(str);
        if (arrayList2 != null) {
            arrayList2.clear();
        }
    }

    public static void LIZLLL(RecommendQuestion recommendQuestion, Function1 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (recommendQuestion == null) {
            callback.invoke(null);
            return;
        }
        final String strLIZIZ = LIZIZ(recommendQuestion);
        ConcurrentHashMap<String, String> concurrentHashMap = LIZ;
        if (concurrentHashMap.containsKey(strLIZIZ)) {
            callback.invoke(concurrentHashMap.get(strLIZIZ));
        } else {
            LJ(recommendQuestion, callback);
            ThreadUtils.LIZJ(1000L, new Runnable() { // from class: X.0ufe
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    RecommendQuestionCache.LIZJ(strLIZIZ, "");
                }
            });
        }
    }

    public static void LJ(RecommendQuestion recommendQuestion, Function1 function1) {
        int iIntValue;
        if (recommendQuestion == null) {
            return;
        }
        String strLIZIZ = LIZIZ(recommendQuestion);
        ConcurrentHashMap<String, Boolean> concurrentHashMap = LIZIZ;
        Boolean bool = concurrentHashMap.get(strLIZIZ);
        Boolean bool2 = Boolean.TRUE;
        if (Intrinsics.areEqual(bool, bool2)) {
            LIZ(strLIZIZ, function1);
            return;
        }
        concurrentHashMap.put(strLIZIZ, bool2);
        LIZ(strLIZIZ, function1);
        InterfaceC1854590yFi poi = PlatformAbility.LIZIZ.getPoi();
        Integer type = recommendQuestion.getType();
        if (type != null) {
            iIntValue = type.intValue();
        } else {
            iIntValue = 0;
        }
        poi.LJIIIIZZ(iIntValue, recommendQuestion.getProductId(), new ALambdaS85S1000000_34(strLIZIZ, 1));
    }
}
