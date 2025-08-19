package com.ss.android.ugc.aweme.im.service.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;

@ABKey("im_reduce_recommend_global_text")
/* loaded from: classes54.dex */
public final class IMReduceRecommendGlobalTextExp {

    @Group(isDefault = true, value = "减少推荐")
    public static final Map<String, String> LIZ = MapsKt__MapsKt.mapOf(TuplesKt.to("recommend_title", "恢复推荐"), TuplesKt.to("reduce_recommend_title", "减少推荐"));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(242));

    @JvmStatic
    public static final String LIZ() {
        String str = (String) ((Map) LIZIZ.getValue()).get("reduce_recommend_title");
        if (str == null) {
            return "减少推荐";
        }
        return str;
    }
}
