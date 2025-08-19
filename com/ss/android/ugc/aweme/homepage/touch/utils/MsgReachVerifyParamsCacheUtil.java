package com.ss.android.ugc.aweme.homepage.touch.utils;

import X.AbstractC1021500ca1;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class MsgReachVerifyParamsCacheUtil {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(633));
    public static final Map<String, Set<String>> LIZIZ = new ConcurrentHashMap();

    public static Set LIZ(AbstractC1021500ca1 trigger) {
        List listFilterNotNull;
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        Map<String, Set<String>> map = LIZIZ;
        String strLIZ = trigger.LIZ();
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) map;
        Object objEmptySet = concurrentHashMap.get(strLIZ);
        if (objEmptySet == null) {
            Keva keva = (Keva) LIZ.getValue();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("key_trigger_to_scenes_");
            sb.append(trigger.LIZ());
            Set<String> stringSet = keva.getStringSet(StringBuilderCache.release(sb), SetsKt__SetsKt.emptySet());
            if (stringSet == null || (listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(stringSet)) == null || (objEmptySet = CollectionsKt___CollectionsKt.toSet(listFilterNotNull)) == null) {
                objEmptySet = SetsKt__SetsKt.emptySet();
            }
            concurrentHashMap.put(strLIZ, objEmptySet);
        }
        return (Set) objEmptySet;
    }
}
