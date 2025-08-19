package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.Intrinsics;

@ABKey("detail_comment_input_panel_delay_opt")
/* loaded from: classes12.dex */
public final class DetailCommentInputPanelDelayOpt {

    @Group(isDefault = true, value = "线上对照")
    public static final HashMap<String, Integer> LIZ = new HashMap<>();
    public static final Lazy LIZIZ;

    static {
        MapsKt__MapsKt.hashMapOf(TuplesKt.to("others_homepage", 30100), TuplesKt.to("personal_homepage", 100), TuplesKt.to("chat", 100), TuplesKt.to("message", 100), TuplesKt.to("general_search", 100), TuplesKt.to("search_result", 100), TuplesKt.to("compilation_play", 100), TuplesKt.to("trending_page", 100), TuplesKt.to("#DEFAULT", -1));
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(222));
    }

    public static int LIZ(String str) {
        if (str == null) {
            return -1;
        }
        Lazy lazy = LIZIZ;
        if (!((HashMap) lazy.getValue()).containsKey(str)) {
            return -1;
        }
        Object obj = ((HashMap) lazy.getValue()).get(str);
        Intrinsics.checkNotNull(obj);
        return ((Number) obj).intValue();
    }
}
