package com.ss.android.ugc.aweme.feed.model;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@ABKey("multiple_raw_ad_data")
/* loaded from: classes17.dex */
public final class MultipleAwemeRawAdExp {

    @Group(isDefault = true, value = "不开启")
    public static final int DISABLE = 0;

    @Group("rit不同不更新")
    public static final int NOT_UPDATE_RIT_MISMATCH = 1;
    public static final MultipleAwemeRawAdExp INSTANCE = new MultipleAwemeRawAdExp();
    public static final Lazy strategy$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(531));

    public static final int LIZ() {
        return ((Number) strategy$delegate.getValue()).intValue();
    }
}
