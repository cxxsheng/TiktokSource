package com.ss.android.ugc.aweme.publish;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;

@ABKey("edit_skip_extract_cover_switch_2")
/* loaded from: classes10.dex */
public final class SkipExtractCoverTaskSwitch {

    @Group(isDefault = true)
    public static final SkipExtractCoverConfig LIZ = new SkipExtractCoverConfig(false, false, false, false, false, false);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(103));

    public static SkipExtractCoverConfig LIZ() {
        return (SkipExtractCoverConfig) LIZIZ.getValue();
    }
}
