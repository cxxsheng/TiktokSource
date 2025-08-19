package com.ss.android.ugc.aweme.feed.experiments;

import X.C926060a65;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;

@ABKey("live_preview_widget_preload")
/* loaded from: classes16.dex */
public final class LivePreviewWidgetPreloadExp {

    @Group(isDefault = true, value = "线上")
    public static final C926060a65 LIZ = new C926060a65(false, true, 2000, null, false, 500, 1000, 3);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(802));

    public static C926060a65 LIZ() {
        return (C926060a65) LIZIZ.getValue();
    }
}
