package com.ss.android.ugc.aweme.feed.plato.business.experience.sequence.utils;

import X.C03T1;
import X.C03T6;
import X.C03TP;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.experience.ab.NameMobActionMask;
import com.ss.android.ugc.aweme.feed.plato.business.experience.ab.SequenceMobProviderConfig;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ItemFilterHelper {
    public static final Map<String, Function1<Aweme, Integer>> LIZ = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("aweme_type", AFLambdaS353S0000000_1.get$arr$(254)));

    public static boolean LIZ(C03TP sequenceItem, String tab, Aweme aweme, Map filters, Map map) {
        int iIntValue;
        int iLIZLLL;
        C03T6 c03t6;
        int iIntValue2;
        int iLIZLLL2;
        C03T6 c03t62;
        Set set;
        Intrinsics.checkNotNullParameter(sequenceItem, "sequenceItem");
        Intrinsics.checkNotNullParameter(tab, "tab");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(filters, "filters");
        if (map == null) {
            map = MapsKt__MapsKt.emptyMap();
        }
        for (Map.Entry entry : filters.entrySet()) {
            Object key = entry.getKey();
            String[] strArr = (String[]) entry.getValue();
            if (Intrinsics.areEqual(key, "tab")) {
                if (!ArraysKt___ArraysKt.contains(strArr, tab)) {
                    return false;
                }
            } else if (Intrinsics.areEqual(key, "act")) {
                SequenceStatisticsCenter sequenceStatisticsCenter = SequenceStatisticsCenter.a;
                C03T1 c03t1 = (C03T1) SequenceStatisticsCenter.c.getValue();
                if (c03t1 != null && (c03t6 = c03t1.LIZIZ.get("action_for_item_filter")) != null) {
                    iIntValue = c03t6.LIZIZ(aweme.getAid()).intValue();
                } else {
                    iIntValue = 0;
                }
                for (String str : strArr) {
                    SequenceMobProviderConfig.LIZ.getClass();
                    NameMobActionMask nameMobActionMask = (NameMobActionMask) ((Map) SequenceMobProviderConfig.LIZLLL.getValue()).get(str);
                    if (nameMobActionMask != null) {
                        iLIZLLL = nameMobActionMask.LIZLLL();
                    } else {
                        iLIZLLL = 0;
                    }
                    if ((iLIZLLL & iIntValue) <= 0) {
                        return false;
                    }
                }
            } else if (Intrinsics.areEqual(key, "no_act")) {
                SequenceStatisticsCenter sequenceStatisticsCenter2 = SequenceStatisticsCenter.a;
                C03T1 c03t12 = (C03T1) SequenceStatisticsCenter.c.getValue();
                if (c03t12 != null && (c03t62 = c03t12.LIZIZ.get("action_for_item_filter")) != null) {
                    iIntValue2 = c03t62.LIZIZ(aweme.getAid()).intValue();
                } else {
                    iIntValue2 = 0;
                }
                for (String str2 : strArr) {
                    SequenceMobProviderConfig.LIZ.getClass();
                    NameMobActionMask nameMobActionMask2 = (NameMobActionMask) ((Map) SequenceMobProviderConfig.LIZLLL.getValue()).get(str2);
                    if (nameMobActionMask2 != null) {
                        iLIZLLL2 = nameMobActionMask2.LIZLLL();
                    } else {
                        iLIZLLL2 = 0;
                    }
                    if ((iLIZLLL2 & iIntValue2) > 0) {
                        return false;
                    }
                }
            } else {
                Map<String, Function1<Aweme, Integer>> map2 = LIZ;
                if (map2.keySet().contains(key)) {
                    Function1<Aweme, Integer> function1 = map2.get(key);
                    Intrinsics.checkNotNull(function1);
                    if (!ArraysKt___ArraysKt.contains(strArr, String.valueOf(function1.invoke(aweme).intValue()))) {
                        return false;
                    }
                } else if (map.keySet().contains(key) && Intrinsics.areEqual(key, "enter")) {
                    Object obj = map.get("enter");
                    if ((obj instanceof Set) && (set = (Set) obj) != null && !set.contains(aweme.getAid())) {
                        return false;
                    }
                }
            }
        }
        return true;
    }
}
