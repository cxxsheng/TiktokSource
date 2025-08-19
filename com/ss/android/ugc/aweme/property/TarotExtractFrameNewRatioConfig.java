package com.ss.android.ugc.aweme.property;

import X.C1294660jgb;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;

@ABKey("tarot_extract_frame_use_new_ratio")
/* loaded from: classes32.dex */
public final class TarotExtractFrameNewRatioConfig {

    @Group(isDefault = true, value = "默认，360x640")
    public static final C1294660jgb LIZ = new C1294660jgb(360, 640);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(621));

    public static final C1294660jgb LIZ() {
        return (C1294660jgb) LIZIZ.getValue();
    }
}
