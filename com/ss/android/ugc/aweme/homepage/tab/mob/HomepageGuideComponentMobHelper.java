package com.ss.android.ugc.aweme.homepage.tab.mob;

import X.AbstractC1022410cbU;
import X.C2399271IpO;
import X.InterfaceC2306861FBh;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class HomepageGuideComponentMobHelper {
    public static final InterfaceC2306861FBh LIZ = C2399271IpO.LIZIZ.LJIIIZ();

    public static String LIZ(AbstractC1022410cbU abstractC1022410cbU) {
        return LIZ.LJII(abstractC1022410cbU);
    }

    public static void LJIIIIZZ(int i, String str, String str2, String str3) {
        LIZ.LIZLLL(i, str, str2, str3);
    }

    public static void LIZIZ(long j, String tabId, String bizId, String bubbleType, String componentId, String actionType) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(bizId, "bizId");
        Intrinsics.checkNotNullParameter(bubbleType, "bubbleType");
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        LIZ.LJFF(j, tabId, bizId, bubbleType, componentId, actionType);
    }

    public static void LIZJ(String tabId, String bizId, String bubbleType, String componentId, Map map, Function0 function0, Map map2) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(bizId, "bizId");
        Intrinsics.checkNotNullParameter(bubbleType, "bubbleType");
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        LIZ.LIZIZ(tabId, bizId, bubbleType, componentId, map, function0, map2);
    }

    public static void LIZLLL(String tabId, String bizId, String foreignizationType, String componentId, String str, String str2, Map map) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(bizId, "bizId");
        Intrinsics.checkNotNullParameter(foreignizationType, "foreignizationType");
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        LIZ.LJIIIZ(tabId, bizId, foreignizationType, componentId, str, str2, map);
    }

    public static void LJII(long j, String enterFrom, String tabId, String bizId, String clickType, String componentId, String str) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(bizId, "bizId");
        Intrinsics.checkNotNullParameter(clickType, "clickType");
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        LIZ.LIZ(j, enterFrom, tabId, bizId, clickType, componentId, str);
    }

    public static void LJFF(String tabId, String bizId, String dotType, String componentId, String dotText, String str, Map map, Map map2, int i, boolean z) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(bizId, "bizId");
        Intrinsics.checkNotNullParameter(dotType, "dotType");
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(dotText, "dotText");
        LIZ.LJIIJ(tabId, bizId, dotType, componentId, dotText, str, map, map2, i, z);
    }
}
