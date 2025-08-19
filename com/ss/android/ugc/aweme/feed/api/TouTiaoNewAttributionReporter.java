package com.ss.android.ugc.aweme.feed.api;

import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class TouTiaoNewAttributionReporter {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(525));

    public static Observable LIZ(String zLink) {
        Intrinsics.checkNotNullParameter(zLink, "zLink");
        Object value = LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return ((TouTiaoNewAttributionApi) value).doTouTiaoNewAttribution(zLink);
    }
}
