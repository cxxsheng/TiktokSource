package com.ss.android.ugc.aweme.search.abtest.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;

@ABKey("search_vision_multi_qrcode_enable")
/* loaded from: classes9.dex */
public final class SearchMultiQRCodeExp {
    public static final SearchMultiQRCodeExp INSTANCE = new SearchMultiQRCodeExp();
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(429));

    public final boolean isOpen() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }
}
