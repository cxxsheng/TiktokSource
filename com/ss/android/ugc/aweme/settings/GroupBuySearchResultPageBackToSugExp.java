package com.ss.android.ugc.aweme.settings;

import X.C1163020gGH;
import X.C1168140gOX;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;

@ABKey("group_buy_search_result_back_to_sug_config")
/* loaded from: classes20.dex */
public final class GroupBuySearchResultPageBackToSugExp {

    @Group(isDefault = true, value = "默认值关闭")
    public static final C1163020gGH LIZ = new C1163020gGH();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(976));

    public static boolean LIZ(SearchEnterParam searchEnterParam) {
        C1163020gGH c1163020gGH = (C1163020gGH) LIZIZ.getValue();
        if ((c1163020gGH == null || c1163020gGH.LIZ() != 0) && C1168140gOX.LJIILJJIL(searchEnterParam)) {
            return true;
        }
        return false;
    }
}
