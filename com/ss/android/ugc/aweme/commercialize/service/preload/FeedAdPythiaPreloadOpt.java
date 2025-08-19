package com.ss.android.ugc.aweme.commercialize.service.preload;

import X.C12E5;
import X.C12E6;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;

@ABKey("feed_ad_pythia_preload_opt")
/* loaded from: classes35.dex */
public final class FeedAdPythiaPreloadOpt {

    @Group(isDefault = true, value = "线上")
    public static final C12E6 LIZ = new C12E6(0, 2, null, null);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(436));

    @JvmStatic
    public static final C12E5 LIZ() {
        C12E5 c12e5LIZIZ = ((C12E6) LIZIZ.getValue()).LIZIZ();
        if (c12e5LIZIZ == null) {
            return new C12E5(0.0f, 100.0f, false, 2000L, 0);
        }
        return c12e5LIZIZ;
    }
}
