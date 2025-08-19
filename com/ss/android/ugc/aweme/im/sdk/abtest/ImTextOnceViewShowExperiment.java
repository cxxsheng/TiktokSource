package com.ss.android.ugc.aweme.im.sdk.abtest;

import X.C1858640yMF;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;

@ABKey("im_text_once_view_exp")
/* loaded from: classes29.dex */
public final class ImTextOnceViewShowExperiment {
    public static final Lazy LIZ;
    public static final boolean LIZIZ;
    public static final boolean LIZJ;

    static {
        boolean z;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(590));
        LIZ = lazy;
        boolean z2 = true;
        if (((Number) lazy.getValue()).intValue() > 0) {
            z = true;
        } else {
            z = false;
        }
        LIZIZ = z;
        if ((((Number) lazy.getValue()).intValue() & 4) <= 0) {
            z2 = false;
        }
        LIZJ = z2;
    }

    public static boolean LIZ(boolean z) {
        if ((((Number) LIZ.getValue()).intValue() & 1) > 0 && IMInternalProxy.get().getExperimentService().canShootOnlySeeOnceMedia(z)) {
            PlatformAbility.LIZIZ.getHostEnv().LJIIZILJ().getClass();
            if (C1858640yMF.LJIILLIIL) {
                return true;
            }
            return false;
        }
        return false;
    }
}
