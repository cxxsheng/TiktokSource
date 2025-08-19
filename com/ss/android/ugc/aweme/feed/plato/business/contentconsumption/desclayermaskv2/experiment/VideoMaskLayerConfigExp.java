package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.experiment;

import X.C1230870i1i;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;

@ABKey("video_mask_layer_config")
/* loaded from: classes20.dex */
public final class VideoMaskLayerConfigExp {

    @Group(isDefault = true, value = "default")
    public static final C1230870i1i LIZ = new C1230870i1i();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(341));

    @JvmStatic
    public static final boolean LIZ() {
        Lazy lazy = LIZIZ;
        Integer numLIZLLL = ((C1230870i1i) lazy.getValue()).LIZLLL();
        if (numLIZLLL != null && numLIZLLL.intValue() == 1 && Intrinsics.areEqual(((C1230870i1i) lazy.getValue()).LIZ(), Boolean.TRUE)) {
            return true;
        }
        return false;
    }
}
