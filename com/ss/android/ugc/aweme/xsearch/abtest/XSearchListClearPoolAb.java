package com.ss.android.ugc.aweme.xsearch.abtest;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;

@ABKey("enable_search_horizontal_list_clear_pool")
/* loaded from: classes15.dex */
public final class XSearchListClearPoolAb {
    public static final boolean LIZ = ABManager.getInstance().getBooleanValue(true, "enable_search_horizontal_list_clear_pool", 31744, true);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(610));
}
