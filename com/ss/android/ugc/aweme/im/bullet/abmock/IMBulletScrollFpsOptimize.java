package com.ss.android.ugc.aweme.im.bullet.abmock;

import X.C1746000vQZ;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;

@ABKey("im_bullet_card_scroll_fps_optimize")
/* loaded from: classes29.dex */
public final class IMBulletScrollFpsOptimize {
    public static final IMBulletScrollFpsOptimize LIZ = new IMBulletScrollFpsOptimize();

    @Group(isDefault = true, value = "线上对照")
    public static final C1746000vQZ LIZIZ = new C1746000vQZ(0, 0, 0, 0, 0);
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(290));

    public static boolean LIZ() {
        Lazy lazy = LIZJ;
        if (((C1746000vQZ) lazy.getValue()).LIZ() != 1 || ((C1746000vQZ) lazy.getValue()).LIZJ() != 1) {
            return false;
        }
        return true;
    }
}
