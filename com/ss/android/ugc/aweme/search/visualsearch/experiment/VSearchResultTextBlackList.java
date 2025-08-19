package com.ss.android.ugc.aweme.search.visualsearch.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;

@ABKey("v_search_result_text_blacklist")
/* loaded from: classes20.dex */
public final class VSearchResultTextBlackList {

    @Group(isDefault = true, value = "默认配置:无黑名单")
    public static final String[] LIZ = new String[0];
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(926));

    public static boolean LIZ(String str) {
        if (str == null) {
            return true;
        }
        return !ArraysKt___ArraysKt.contains((String[]) LIZIZ.getValue(), str);
    }
}
