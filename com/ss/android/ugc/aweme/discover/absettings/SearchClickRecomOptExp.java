package com.ss.android.ugc.aweme.discover.absettings;

import X.C885940YiT;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;

@ABKey("search_click_recom_opt")
/* loaded from: classes15.dex */
public final class SearchClickRecomOptExp {

    @Group(isDefault = true, value = "线上")
    public static final C885940YiT LIZ = new C885940YiT();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(113));

    public static C885940YiT LIZ() {
        return (C885940YiT) LIZIZ.getValue();
    }
}
