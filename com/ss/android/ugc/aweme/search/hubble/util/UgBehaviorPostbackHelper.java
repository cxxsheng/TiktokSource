package com.ss.android.ugc.aweme.search.hubble.util;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.utils.DateUtils;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class UgBehaviorPostbackHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(528));

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v21, types: [T, java.lang.Boolean] */
    public static Map LIZ(String str) {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        if (!((Boolean) callScope.getCallResult().value).booleanValue()) {
            return MapsKt__MapsKt.emptyMap();
        }
        Lazy lazy = LIZ;
        if (!((Keva) lazy.getValue()).contains("key_active_date")) {
            return MapsKt__MapsKt.emptyMap();
        }
        if (!DateUtils.LJI(System.currentTimeMillis(), ((Keva) lazy.getValue()).getLong("key_active_date", 0L))) {
            return MapsKt__MapsKt.emptyMap();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("count_");
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        int i = ((Keva) lazy.getValue()).getInt(strRelease, 0) + 1;
        ((Keva) lazy.getValue()).storeInt(strRelease, i);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("report_count", String.valueOf(i));
        linkedHashMap.put("growth_deepevent", ProfileManager.VERSION);
        return linkedHashMap;
    }

    public static Map LIZIZ(ItemMobParam itemMobParam, String str, String scene) {
        String str2;
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (Intrinsics.areEqual(str, "general_search")) {
            if (itemMobParam != null) {
                str2 = itemMobParam.LJJJLL;
            } else {
                str2 = null;
            }
            if (Intrinsics.areEqual(str2, "dual")) {
                return LIZ(scene);
            }
        }
        return MapsKt__MapsKt.emptyMap();
    }

    public static Map LIZJ(String str, String str2, ItemMobParam itemMobParam, String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (Intrinsics.areEqual(str, "general_search") && Intrinsics.areEqual(itemMobParam.LJJJLL, "dual") && Intrinsics.areEqual(str2, "aweme_image")) {
            return LIZ(scene);
        }
        return MapsKt__MapsKt.emptyMap();
    }
}
