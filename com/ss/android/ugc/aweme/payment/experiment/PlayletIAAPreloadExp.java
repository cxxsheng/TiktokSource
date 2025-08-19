package com.ss.android.ugc.aweme.payment.experiment;

import X.C1693000u35;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;

@ABKey("playlet_iaa_preload_config")
/* loaded from: classes28.dex */
public final class PlayletIAAPreloadExp {

    @Group(isDefault = true, value = "对照组")
    public static final C1693000u35 LIZ = new C1693000u35();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(643));

    public static C1693000u35 LIZ() {
        return (C1693000u35) LIZIZ.getValue();
    }
}
