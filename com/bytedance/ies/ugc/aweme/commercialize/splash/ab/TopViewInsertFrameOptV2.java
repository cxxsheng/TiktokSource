package com.bytedance.ies.ugc.aweme.commercialize.splash.ab;

import X.C1279860jIj;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

@ABKey(preciseExperiment = true, value = "topview_insert_frame_opt_v2")
/* loaded from: classes21.dex */
public final class TopViewInsertFrameOptV2 {

    @Group(isDefault = true, value = "不拆帧")
    public static final C1279860jIj LIZ = new C1279860jIj(false, false, false, 30);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(96));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(95));

    public static Keva LIZIZ() {
        return (Keva) LIZIZ.getValue();
    }

    @JvmStatic
    public static final boolean LIZ() {
        return LIZIZ().getBoolean("key_topview_insert_frame_enable_on_cold_v2", LIZ.LIZIZ());
    }

    @JvmStatic
    public static final void LIZJ() {
        boolean zLIZIZ;
        boolean zLIZJ;
        long jLJ;
        Keva kevaLIZIZ = LIZIZ();
        Lazy lazy = LIZJ;
        C1279860jIj c1279860jIj = (C1279860jIj) lazy.getValue();
        boolean zLIZ = false;
        if (c1279860jIj != null) {
            zLIZIZ = c1279860jIj.LIZIZ();
        } else {
            zLIZIZ = false;
        }
        kevaLIZIZ.storeBoolean("key_topview_insert_frame_enable_on_cold_v2", zLIZIZ);
        Keva kevaLIZIZ2 = LIZIZ();
        C1279860jIj c1279860jIj2 = (C1279860jIj) lazy.getValue();
        if (c1279860jIj2 != null) {
            zLIZJ = c1279860jIj2.LIZJ();
        } else {
            zLIZJ = false;
        }
        kevaLIZIZ2.storeBoolean("key_topview_insert_frame_enable_on_non_cold_v2", zLIZJ);
        Keva kevaLIZIZ3 = LIZIZ();
        C1279860jIj c1279860jIj3 = (C1279860jIj) lazy.getValue();
        if (c1279860jIj3 != null) {
            zLIZ = c1279860jIj3.LIZ();
        }
        kevaLIZIZ3.storeBoolean("key_topview_insert_frame_at_front_v2", zLIZ);
        Keva kevaLIZIZ4 = LIZIZ();
        C1279860jIj c1279860jIj4 = (C1279860jIj) lazy.getValue();
        if (c1279860jIj4 != null) {
            jLJ = c1279860jIj4.LJ();
        } else {
            jLJ = 30;
        }
        kevaLIZIZ4.storeLong("key_topview_insert_frame_timeout_v2", jLJ);
    }
}
