package com.ss.android.ugc.aweme.search.visualsearch.experiment;

import X.C1190470gyY;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;

@ABKey("v_search_circle_search_result_bg_guide")
/* loaded from: classes20.dex */
public final class VSearchResultBgGuide {

    @Group(isDefault = true, value = "默认配置")
    public static final C1190470gyY LIZ = new C1190470gyY(3, 5.0f, "点按图片任意位置可进行搜索", "画圈或划线进行搜索", "画圈或点按任意位置进行搜索");
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(921));

    public static C1190470gyY LIZ() {
        return (C1190470gyY) LIZIZ.getValue();
    }
}
