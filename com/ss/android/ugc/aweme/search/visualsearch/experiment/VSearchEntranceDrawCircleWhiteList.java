package com.ss.android.ugc.aweme.search.visualsearch.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;

@ABKey("v_search_entrance_draw_circle_whitelist")
/* loaded from: classes20.dex */
public final class VSearchEntranceDrawCircleWhiteList {

    @Group(isDefault = true, value = "默认配置:全场景生效")
    public static final String[] LIZ = {"vision_all_scene"};
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(917));

    public static boolean LIZ(String str) {
        if (str != null) {
            Lazy lazy = LIZIZ;
            if (!ArraysKt___ArraysKt.contains((String[]) lazy.getValue(), "vision_all_scene") && !ArraysKt___ArraysKt.contains((String[]) lazy.getValue(), str)) {
                return false;
            }
            return true;
        }
        return true;
    }
}
