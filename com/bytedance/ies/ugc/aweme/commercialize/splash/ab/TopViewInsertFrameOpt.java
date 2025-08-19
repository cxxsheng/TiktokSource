package com.bytedance.ies.ugc.aweme.commercialize.splash.ab;

import X.C1279860jIj;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

@ABKey("topview_insert_frame_opt")
/* loaded from: classes21.dex */
public final class TopViewInsertFrameOpt {

    @Group(isDefault = true, value = "不拆帧")
    public static final C1279860jIj LIZ = new C1279860jIj(false, false, false, 30);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(94));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(93));

    public static Keva LIZ() {
        return (Keva) LIZIZ.getValue();
    }

    @JvmStatic
    public static final void LIZIZ() {
        boolean zLIZIZ;
        boolean zLIZJ;
        long jLJ;
        Keva kevaLIZ = LIZ();
        Lazy lazy = LIZJ;
        C1279860jIj c1279860jIj = (C1279860jIj) lazy.getValue();
        boolean zLIZ = false;
        if (c1279860jIj != null) {
            zLIZIZ = c1279860jIj.LIZIZ();
        } else {
            zLIZIZ = false;
        }
        kevaLIZ.storeBoolean("key_topview_insert_frame_enable_on_cold", zLIZIZ);
        Keva kevaLIZ2 = LIZ();
        C1279860jIj c1279860jIj2 = (C1279860jIj) lazy.getValue();
        if (c1279860jIj2 != null) {
            zLIZJ = c1279860jIj2.LIZJ();
        } else {
            zLIZJ = false;
        }
        kevaLIZ2.storeBoolean("key_topview_insert_frame_enable_on_non_cold", zLIZJ);
        Keva kevaLIZ3 = LIZ();
        C1279860jIj c1279860jIj3 = (C1279860jIj) lazy.getValue();
        if (c1279860jIj3 != null) {
            zLIZ = c1279860jIj3.LIZ();
        }
        kevaLIZ3.storeBoolean("key_topview_insert_frame_at_front", zLIZ);
        Keva kevaLIZ4 = LIZ();
        C1279860jIj c1279860jIj4 = (C1279860jIj) lazy.getValue();
        if (c1279860jIj4 != null) {
            jLJ = c1279860jIj4.LJ();
        } else {
            jLJ = 30;
        }
        kevaLIZ4.storeLong("key_topview_insert_frame_timeout", jLJ);
    }
}
