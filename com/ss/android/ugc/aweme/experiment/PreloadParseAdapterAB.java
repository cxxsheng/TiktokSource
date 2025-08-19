package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

@ABKey("preload_feed_parse_adapter")
/* loaded from: classes21.dex */
public final class PreloadParseAdapterAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(771));
    public static volatile boolean LIZIZ;

    public static void LIZ(Object obj) {
        if (obj instanceof Aweme) {
            LIZIZ = true;
        }
    }

    @JvmStatic
    public static final boolean LIZIZ(int i) {
        if ((((Number) LIZ.getValue()).intValue() & i) == i) {
            return true;
        }
        return false;
    }
}
