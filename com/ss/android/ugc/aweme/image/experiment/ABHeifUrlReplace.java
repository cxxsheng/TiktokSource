package com.ss.android.ugc.aweme.image.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;

@ABKey("fresco_heif_url_replace")
/* loaded from: classes32.dex */
public final class ABHeifUrlReplace {

    @Group(isDefault = true, value = "")
    public static final HeifUrlReplaceConfig LIZ = new HeifUrlReplaceConfig();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(547));

    public static HeifUrlReplaceConfig LIZ() {
        return (HeifUrlReplaceConfig) LIZIZ.getValue();
    }
}
